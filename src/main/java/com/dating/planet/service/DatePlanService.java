package com.dating.planet.service;

import com.dating.planet.entity.DatePlan;
import com.dating.planet.mapper.DatePlanMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Service
@ConditionalOnProperty(name = "spring.datasource.url", havingValue = "jdbc:h2:mem:testdb")
public class DatePlanService {

	@Autowired
	private DatePlanMapper datePlanMapper;

	@PostConstruct
	public void initMockData() {
		// モックデータの初期化
		if (datePlanMapper.findAll().isEmpty()) {
			DatePlan plan1 = new DatePlan();
			plan1.setTitle("東京タワーで夜景デート");
			plan1.setDescription("東京の象徴、東京タワーから見る夜景は格別です。特別な夜を過ごすのにぴったりなスポットです。");
			plan1.setPlanDate(LocalDateTime.now().plusDays(7));
			plan1.setLocation("東京タワー");
			plan1.setTime("19:00");
			plan1.setCategory("ロマンチック");
			plan1.setImageUrl("https://example.com/images/tokyo-tower-night.jpg");
			plan1.setUserId(1L);
			plan1.setLikes(24);
			plan1.setComments(8);
			datePlanMapper.insert(plan1);

			DatePlan plan2 = new DatePlan();
			plan2.setTitle("浅草で食べ歩きデート");
			plan2.setDescription("浅草の伝統的な街並みを散策しながら、美味しい食べ物を食べ歩き。日本の文化を感じられるデートプランです。");
			plan2.setPlanDate(LocalDateTime.now().plusDays(3));
			plan2.setLocation("浅草");
			plan2.setTime("15:00");
			plan2.setCategory("食べ歩き");
			plan2.setImageUrl("https://example.com/images/asakusa-street.jpg");
			plan2.setUserId(2L);
			plan2.setLikes(15);
			plan2.setComments(5);
			datePlanMapper.insert(plan2);

			DatePlan plan3 = new DatePlan();
			plan3.setTitle("代々木公園でピクニック");
			plan3.setDescription("広大な代々木公園でピクニックデート。自然の中でリラックスした時間を過ごせます。");
			plan3.setPlanDate(LocalDateTime.now().plusDays(5));
			plan3.setLocation("代々木公園");
			plan3.setTime("12:00");
			plan3.setCategory("アウトドア");
			plan3.setImageUrl("https://example.com/images/yoyogi-park.jpg");
			plan3.setUserId(1L);
			plan3.setLikes(12);
			plan3.setComments(3);
			datePlanMapper.insert(plan3);

			DatePlan plan4 = new DatePlan();
			plan4.setTitle("ディナー＆映画デート");
			plan4.setDescription("美味しいディナーの後に最新映画を観る王道デートプラン。銀座のレストランと映画館で特別な夜を。");
			plan4.setPlanDate(LocalDateTime.now().plusDays(2));
			plan4.setLocation("銀座");
			plan4.setTime("18:00");
			plan4.setCategory("ディナー");
			plan4.setImageUrl("https://example.com/images/ginza-dinner.jpg");
			plan4.setUserId(3L);
			plan4.setLikes(8);
			plan4.setComments(2);
			datePlanMapper.insert(plan4);

			DatePlan plan5 = new DatePlan();
			plan5.setTitle("お台場でショッピングデート");
			plan5.setDescription("お台場のショッピングモールでウィンドウショッピング。夜景も楽しめるおすすめスポットです。");
			plan5.setPlanDate(LocalDateTime.now().plusDays(10));
			plan5.setLocation("お台場");
			plan5.setTime("14:00");
			plan5.setCategory("ショッピング");
			plan5.setImageUrl("https://example.com/images/odaiba-shopping.jpg");
			plan5.setUserId(2L);
			plan5.setLikes(6);
			plan5.setComments(1);
			datePlanMapper.insert(plan5);
		}
	}

	// 全てのデートプランを取得
	public List<DatePlan> getAllDatePlans() {
		return datePlanMapper.findAll();
	}

	// IDでデートプランを取得
	public DatePlan getDatePlanById(Long id) {
		return datePlanMapper.findById(id);
	}

	// デートプランを作成
	public DatePlan createDatePlan(DatePlan datePlan) {
		datePlanMapper.insert(datePlan);
		return datePlan;
	}

	// デートプランを更新
	public void updateDatePlan(DatePlan datePlan) {
		datePlanMapper.update(datePlan);
	}

	// デートプランを削除
	public void deleteDatePlan(Long id) {
		datePlanMapper.delete(id);
	}

	// ユーザーIDでデートプランを取得
	public List<DatePlan> getDatePlansByUserId(Long userId) {
		return datePlanMapper.findByUserId(userId);
	}

	// ユーザーとデートプランの統計情報を取得
	public List<Map<String, Object>> getUsersWithDatePlanStats() {
		return datePlanMapper.findUsersWithDatePlans();
	}

	// ページネーション付きでデートプランを取得
	public List<DatePlan> getDatePlansWithPaging(int page, int size) {
		int offset = page * size;
		Map<String, Object> params = Map.of(
				"limit", size,
				"offset", offset
		);
		return datePlanMapper.findUsersWithPaging(params);
	}
}