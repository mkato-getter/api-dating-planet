package com.dating.planet.controller;

import com.dating.planet.dto.*;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/images")
@CrossOrigin(origins = "http://localhost:3000")
@ConditionalOnProperty(name = "spring.datasource.url", havingValue = "jdbc:h2:mem:testdb")
public class ImageController {

	// S3署名付きURL取得API
	@PostMapping("/presigned-url")
	public ResponseEntity<PresignedUrlResponseDto> getPresignedUrl(@RequestBody PresignedUrlRequestDto requestDto) {
		try {
			// モック実装：実際にはAWS SDKを使用して署名付きURLを生成
			String mockPresignedUrl = "https://my-bucket.s3.ap-northeast-1.amazonaws.com/" + requestDto.getImageType().toLowerCase() + "/" + UUID.randomUUID().toString() + "_" + requestDto.getFileName();
			String s3Key = "images/" + requestDto.getImageType().toLowerCase() + "/" + UUID.randomUUID().toString() + "_" + requestDto.getFileName();

			// モックアップロードフィールド
			Map<String, String> uploadFields = new HashMap<>();
			uploadFields.put("key", s3Key);
			uploadFields.put("policy", "eyJleHBpcmF0aW9uIjoiMjAyNC0wMS0wMVQxMjowMDowMFoiLCJjb25kaXRpb25zIjpbeyJidWNrZXQiOiJteS1idWNrZXQifV19");
			uploadFields.put("x-amz-algorithm", "AWS4-HMAC-SHA256");
			uploadFields.put("x-amz-credential", "AKIAIOSFODNN7EXAMPLE/20240101/ap-northeast-1/s3/aws4_request");
			uploadFields.put("x-amz-date", LocalDateTime.now().toString() + "Z");
			uploadFields.put("x-amz-signature", "1234567890abcdef1234567890abcdef12345678");

			PresignedUrlResponseDto response = new PresignedUrlResponseDto(mockPresignedUrl, s3Key, uploadFields);

			return ResponseEntity.ok(response);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}
	}

	// アップロード完了通知API
	@PostMapping("/complete")
	public ResponseEntity<ImageUploadResponseDto> completeUpload(@RequestBody ImageUploadCompleteDto requestDto) {
		try {
			// モック実装：実際にはDBに画像情報を保存
			Long mockImageId = System.currentTimeMillis();
			String imageUrl = "https://my-bucket.s3.ap-northeast-1.amazonaws.com/" + requestDto.getS3Key();

			ImageUploadResponseDto response = new ImageUploadResponseDto(
				mockImageId,
				imageUrl,
				requestDto.getS3Key(),
				requestDto.getImageType(),
				requestDto.getComment(),
				LocalDateTime.now(),
				LocalDateTime.now()
			);

			return ResponseEntity.ok(response);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}
	}
}






