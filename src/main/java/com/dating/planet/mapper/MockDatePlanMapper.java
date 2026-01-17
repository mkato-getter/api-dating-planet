package com.dating.planet.mapper;

import com.dating.planet.entity.DatePlan;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@Component
@Primary
@ConditionalOnProperty(name = "spring.datasource.url", havingValue = "jdbc:h2:mem:testdb")
public class MockDatePlanMapper implements DatePlanMapper {

	private final List<DatePlan> mockDatePlans = new ArrayList<>();
	private final AtomicLong idGenerator = new AtomicLong(1);

	@Override
	public List<DatePlan> findAll() {
		return new ArrayList<>(mockDatePlans);
	}

	@Override
	public DatePlan findById(Long id) {
		return mockDatePlans.stream()
				.filter(plan -> plan.getId().equals(id))
				.findFirst()
				.orElse(null);
	}

	@Override
	public void insert(DatePlan datePlan) {
		if (datePlan.getId() == null) {
			datePlan.setId(idGenerator.getAndIncrement());
		}
		datePlan.setCreatedAt(LocalDateTime.now());
		mockDatePlans.add(datePlan);
	}

	@Override
	public void update(DatePlan datePlan) {
		for (int i = 0; i < mockDatePlans.size(); i++) {
			if (mockDatePlans.get(i).getId().equals(datePlan.getId())) {
				datePlan.setCreatedAt(mockDatePlans.get(i).getCreatedAt());
				mockDatePlans.set(i, datePlan);
				break;
			}
		}
	}

	@Override
	public void delete(Long id) {
		mockDatePlans.removeIf(plan -> plan.getId().equals(id));
	}

	@Override
	public List<DatePlan> findByUserId(Long userId) {
		return mockDatePlans.stream()
				.filter(plan -> userId.equals(plan.getUserId()))
				.collect(ArrayList::new, (list, item) -> list.add(item), (list1, list2) -> list1.addAll(list2));
	}

	@Override
	public List<Map<String, Object>> findUsersWithDatePlans() {
		// 簡単な統計情報として、すべてのデートプランを返却
		List<Map<String, Object>> result = new ArrayList<>();
		for (DatePlan plan : mockDatePlans) {
			Map<String, Object> stat = new HashMap<>();
			stat.put("id", plan.getId());
			stat.put("title", plan.getTitle());
			stat.put("userId", plan.getUserId());
			stat.put("planCount", 1);
			result.add(stat);
		}
		return result;
	}

	@Override
	public List<DatePlan> findUsersWithPaging(Map<String, Object> params) {
		int limit = (Integer) params.get("limit");
		int offset = (Integer) params.get("offset");

		return mockDatePlans.stream()
				.skip(offset)
				.limit(limit)
				.collect(ArrayList::new, (list, item) -> list.add(item), (list1, list2) -> list1.addAll(list2));
	}
}
