package com.dating.planet.mapper;

import com.dating.planet.entity.User;
import org.apache.ibatis.annotations.*;

import java.util.List;

public interface UserMapper {

	@Select("SELECT id, name, email, avatar, created_at FROM users")
	List<User> findAll();

	@Select("SELECT id, name, email, avatar, created_at FROM users WHERE id = #{id}")
	User findById(Long id);

	@Select("SELECT id, name, email, avatar, created_at FROM users WHERE email = #{email}")
	User findByEmail(String email);

	@Insert("INSERT INTO users (name, email, avatar, created_at) VALUES (#{name}, #{email}, #{avatar}, #{createdAt})")
	@Options(useGeneratedKeys = true, keyProperty = "id")
	void insert(User user);

	@Update("UPDATE users SET name = #{name}, email = #{email}, avatar = #{avatar} WHERE id = #{id}")
	void update(User user);

	@Delete("DELETE FROM users WHERE id = #{id}")
	void delete(Long id);
}