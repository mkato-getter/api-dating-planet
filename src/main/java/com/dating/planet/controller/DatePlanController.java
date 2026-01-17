package com.dating.planet.controller;

import com.dating.planet.dto.*;
import com.dating.planet.entity.DatePlan;
import com.dating.planet.entity.User;
import com.dating.planet.service.DatePlanService;
import com.dating.planet.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
//@RequestMapping("/api/date-plans")
@RequestMapping("/date-plans")
@ConditionalOnProperty(name = "spring.datasource.url", havingValue = "jdbc:h2:mem:testdb")
public class DatePlanController {

	@Autowired
	private DatePlanService datePlanService;

	@Autowired
	private UserService userService;

	// デートプラン一覧を取得（フィルタリング・ページネーション対応）
	@GetMapping
	public ResponseEntity<PagedDatePlanResponseDto> getDatePlans(
			@RequestParam(required = false) String category,
			@RequestParam(required = false) String location,
			@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "10") int size) {
		try {
			// モックデータで総件数を取得
			long totalElements = 100L; // 実際のDBではカウントクエリを実行
			int totalPages = (int) Math.ceil((double) totalElements / size);

			// モックデータを取得
			List<DatePlan> datePlans = datePlanService.getAllDatePlans();

			// フィルタリング（モック実装）
			if (category != null && !category.trim().isEmpty()) {
				datePlans = datePlans.stream()
					.filter(plan -> category.equals(plan.getCategory()))
					.collect(Collectors.toList());
			}
			if (location != null && !location.trim().isEmpty()) {
				datePlans = datePlans.stream()
					.filter(plan -> plan.getLocation() != null && plan.getLocation().contains(location))
					.collect(Collectors.toList());
			}

			// ページネーション（モック実装）
			int start = page * size;
			int end = Math.min(start + size, datePlans.size());
			if (start < datePlans.size()) {
				datePlans = datePlans.subList(start, end);
			} else {
				datePlans = List.of();
			}

			// DatePlanResponseDtoに変換
			List<DatePlanResponseDto> responseDtos = datePlans.stream().map(this::convertToResponseDto).collect(Collectors.toList());

			PagedDatePlanResponseDto response = new PagedDatePlanResponseDto(
				responseDtos, totalElements, totalPages, size, page);

			return ResponseEntity.ok(response);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}
	}

	// DatePlanエンティティをDatePlanResponseDtoに変換
	private DatePlanResponseDto convertToResponseDto(DatePlan datePlan) {
		// モックでユーザー情報を取得（実際のDBではJOINや別クエリで取得）
		User author = userService.getUserById(datePlan.getUserId());

		AuthorDto authorDto = new AuthorDto(
			author.getId(),
			author.getName(),
			author.getAvatar() != null ? author.getAvatar() : "https://example.com/avatar.jpg"
		);

		return new DatePlanResponseDto(
			datePlan.getId(),
			datePlan.getTitle(),
			datePlan.getDescription(),
			datePlan.getLocation(),
			datePlan.getPlanDate() != null ? datePlan.getPlanDate().toLocalDate().toString() : null,
			datePlan.getTime(),
			datePlan.getCategory() != null ? datePlan.getCategory() : "その他",
			datePlan.getImageUrl(),
			authorDto,
			datePlan.getLikes() != null ? datePlan.getLikes() : 0,
			datePlan.getComments() != null ? datePlan.getComments() : 0,
			datePlan.getCreatedAt(),
			datePlan.getUpdatedAt()
		);
	}

	// IDでデートプランを取得
	@GetMapping("/{id}")
	public ResponseEntity<DatePlanResponseDto> getDatePlanById(@PathVariable Long id) {
		try {
			DatePlan datePlan = datePlanService.getDatePlanById(id);
			if (datePlan != null) {
				DatePlanResponseDto responseDto = convertToResponseDto(datePlan);
				return ResponseEntity.ok(responseDto);
			} else {
				return ResponseEntity.notFound().build();
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}
	}

	// デートプランを作成
	@PostMapping
	public ResponseEntity<DatePlanResponseDto> createDatePlan(@RequestBody DatePlanCreateDto requestDto) {
		try {
			// DatePlanCreateDtoからDatePlanエンティティに変換
			DatePlan datePlan = new DatePlan();
			datePlan.setTitle(requestDto.getTitle());
			datePlan.setDescription(requestDto.getDescription());
			datePlan.setLocation(requestDto.getLocation());

			// 日付文字列をLocalDateTimeに変換（モック実装）
			if (requestDto.getDate() != null && requestDto.getTime() != null) {
				String dateTimeStr = requestDto.getDate() + "T" + requestDto.getTime() + ":00";
				datePlan.setPlanDate(LocalDateTime.parse(dateTimeStr));
			} else if (requestDto.getDate() != null) {
				String dateStr = requestDto.getDate() + "T00:00:00";
				datePlan.setPlanDate(LocalDateTime.parse(dateStr));
			}

			datePlan.setTime(requestDto.getTime());
			datePlan.setCategory(requestDto.getCategory() != null ? requestDto.getCategory() : "その他");
			datePlan.setImageUrl(requestDto.getImageUrl());
			datePlan.setUserId(1L); // モックで固定のユーザーID

			DatePlan createdDatePlan = datePlanService.createDatePlan(datePlan);

			// レスポンス用にDatePlanResponseDtoに変換
			DatePlanResponseDto responseDto = convertToResponseDto(createdDatePlan);

			return ResponseEntity.status(HttpStatus.CREATED).body(responseDto);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}
	}

	// デートプランを更新
	@PutMapping("/{id}")
	public ResponseEntity<DatePlanResponseDto> updateDatePlan(@PathVariable Long id, @RequestBody DatePlanCreateDto requestDto) {
		try {
			// 既存のデータを取得
			DatePlan existingDatePlan = datePlanService.getDatePlanById(id);
			if (existingDatePlan == null) {
				return ResponseEntity.notFound().build();
			}

			// 更新データを設定
			existingDatePlan.setTitle(requestDto.getTitle());
			existingDatePlan.setDescription(requestDto.getDescription());
			existingDatePlan.setLocation(requestDto.getLocation());

			// 日付文字列をLocalDateTimeに変換（モック実装）
			if (requestDto.getDate() != null && requestDto.getTime() != null) {
				String dateTimeStr = requestDto.getDate() + "T" + requestDto.getTime() + ":00";
				existingDatePlan.setPlanDate(LocalDateTime.parse(dateTimeStr));
			} else if (requestDto.getDate() != null) {
				String dateStr = requestDto.getDate() + "T00:00:00";
				existingDatePlan.setPlanDate(LocalDateTime.parse(dateStr));
			}

			existingDatePlan.setTime(requestDto.getTime());
			existingDatePlan.setCategory(requestDto.getCategory() != null ? requestDto.getCategory() : "その他");
			existingDatePlan.setImageUrl(requestDto.getImageUrl());
			existingDatePlan.setUpdatedAt(LocalDateTime.now());

			datePlanService.updateDatePlan(existingDatePlan);

			// レスポンス用にDatePlanResponseDtoに変換
			DatePlanResponseDto responseDto = convertToResponseDto(existingDatePlan);

			return ResponseEntity.ok(responseDto);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}
	}

	// デートプランを削除
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteDatePlan(@PathVariable Long id) {
		try {
			datePlanService.deleteDatePlan(id);
			return ResponseEntity.noContent().build();
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}
	}

	// ユーザーIDでデートプランを取得
	@GetMapping("/user/{userId}")
	public ResponseEntity<List<DatePlan>> getDatePlansByUserId(@PathVariable Long userId) {
		try {
			List<DatePlan> datePlans = datePlanService.getDatePlansByUserId(userId);
			return ResponseEntity.ok(datePlans);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}
	}

	// ユーザー統計情報を取得
	@GetMapping("/stats")
	public ResponseEntity<List<Map<String, Object>>> getDatePlanStats() {
		try {
			List<Map<String, Object>> stats = datePlanService.getUsersWithDatePlanStats();
			return ResponseEntity.ok(stats);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}
	}

	// ページネーション付きでデートプランを取得
	@GetMapping("/paged")
	public ResponseEntity<List<DatePlan>> getDatePlansWithPaging(
			@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "10") int size) {
		try {
			List<DatePlan> datePlans = datePlanService.getDatePlansWithPaging(page, size);
			return ResponseEntity.ok(datePlans);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}
	}

	// デートプランにいいねを追加
	@PostMapping("/{id}/like")
	public ResponseEntity<java.util.Map<String, Object>> likeDatePlan(@PathVariable Long id) {
		try {
			DatePlan datePlan = datePlanService.getDatePlanById(id);
			if (datePlan == null) {
				return ResponseEntity.notFound().build();
			}

			// いいね数をインクリメント（モック実装）
			Integer currentLikes = datePlan.getLikes() != null ? datePlan.getLikes() : 0;
			datePlan.setLikes(currentLikes + 1);
			datePlanService.updateDatePlan(datePlan);

			java.util.Map<String, Object> response = new java.util.HashMap<>();
			response.put("likes", datePlan.getLikes());
			response.put("message", "いいねを追加しました");

			return ResponseEntity.ok(response);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}
	}

	// コメント一覧を取得
	@GetMapping("/{id}/comments")
	public ResponseEntity<List<CommentDto>> getComments(@PathVariable Long id) {
		try {
			// モックコメントデータを作成
			List<CommentDto> comments = createMockComments(id);
			return ResponseEntity.ok(comments);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}
	}

	// コメントを追加
	@PostMapping("/{id}/comments")
	public ResponseEntity<CommentDto> addComment(@PathVariable Long id, @RequestBody CommentCreateDto requestDto) {
		try {
			DatePlan datePlan = datePlanService.getDatePlanById(id);
			if (datePlan == null) {
				return ResponseEntity.notFound().build();
			}

			// コメント数をインクリメント（モック実装）
			Integer currentComments = datePlan.getComments() != null ? datePlan.getComments() : 0;
			datePlan.setComments(currentComments + 1);
			datePlanService.updateDatePlan(datePlan);

			// モックコメントデータを作成
			CommentDto comment = createMockComment(id, requestDto.getContent());

			return ResponseEntity.status(HttpStatus.CREATED).body(comment);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}
	}

	// モックコメントデータを作成
	private List<CommentDto> createMockComments(Long datePlanId) {
		List<CommentDto> comments = new java.util.ArrayList<>();

		// モックユーザー
		AuthorDto author1 = new AuthorDto(2L, "デート初心者", "https://example.com/avatar2.jpg");
		AuthorDto author2 = new AuthorDto(3L, "デートマスター", "https://example.com/avatar3.jpg");

		// モックコメント
		CommentDto comment1 = new CommentDto(1L, "素敵なプランですね！参考にします。", author1, LocalDateTime.now().minusHours(2));
		CommentDto comment2 = new CommentDto(2L, "この場所、行ったことありますよ！おすすめです。", author2, LocalDateTime.now().minusHours(1));

		comments.add(comment1);
		comments.add(comment2);

		return comments;
	}

	// モックコメントを作成
	private CommentDto createMockComment(Long datePlanId, String content) {
		AuthorDto author = new AuthorDto(1L, "現在のユーザー", "https://example.com/avatar1.jpg");
		return new CommentDto(
			System.currentTimeMillis(), // モックID
			content,
			author,
			LocalDateTime.now()
		);
	}
}