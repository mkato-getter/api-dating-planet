package com.dating.planet.mapper;

import com.dating.planet.entity.DatePlan;
import org.apache.ibatis.annotations.*;

import java.util.List;
import java.util.Map;

public interface DatePlanMapper {

	List<DatePlan> findAll();

	DatePlan findById(Long id);

	@Insert("INSERT INTO date_plans (title, description, plan_date, location, user_id, created_at) " +
			"VALUES (#{title}, #{description}, #{planDate}, #{location}, #{userId}, #{createdAt})")
	@Options(useGeneratedKeys = true, keyProperty = "id")
	void insert(DatePlan datePlan);

	void update(DatePlan datePlan);

	void delete(Long id);

	// XMLで定義したメソッド
	List<DatePlan> findByUserId(Long userId);

	List<Map<String, Object>> findUsersWithDatePlans();

	List<DatePlan> findUsersWithPaging(Map<String, Object> params);
}