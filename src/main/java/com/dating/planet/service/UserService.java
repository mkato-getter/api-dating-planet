package com.dating.planet.service;

import com.dating.planet.entity.User;
import com.dating.planet.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;
import java.util.List;

@Service
@ConditionalOnProperty(name = "spring.datasource.url", havingValue = "jdbc:h2:mem:testdb")
public class UserService {

	@Autowired
	private UserMapper userMapper;

	@PostConstruct
	public void initMockData() {
		// モックデータの初期化
		if (userMapper.findAll().isEmpty()) {
			User user1 = new User();
			user1.setName("デートマスター");
			user1.setEmail("datemaster@example.com");
			user1.setAvatar("https://example.com/avatar1.jpg");
			userMapper.insert(user1);

			User user2 = new User();
			user2.setName("デート初心者");
			user2.setEmail("datebeginner@example.com");
			user2.setAvatar("https://example.com/avatar2.jpg");
			userMapper.insert(user2);

			User user3 = new User();
			user3.setName("東京探索家");
			user3.setEmail("tokyoexplorer@example.com");
			user3.setAvatar("https://example.com/avatar3.jpg");
			userMapper.insert(user3);
		}
	}

	public List<User> getAllUsers() {
		return userMapper.findAll();
	}

	public User getUserById(Long id) {
		return userMapper.findById(id);
	}

	public User createUser(User user) {
		userMapper.insert(user);
		return user;
	}

	public void updateUser(User user) {
		userMapper.update(user);
	}

	public void deleteUser(Long id) {
		userMapper.delete(id);
	}
}