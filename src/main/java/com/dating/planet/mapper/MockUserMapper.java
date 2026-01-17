package com.dating.planet.mapper;

import com.dating.planet.entity.User;
import org.apache.ibatis.annotations.*;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Component
@Primary
@ConditionalOnProperty(name = "spring.datasource.url", havingValue = "jdbc:h2:mem:testdb")
public class MockUserMapper implements UserMapper {

	private final List<User> mockUsers = new ArrayList<>();
	private final AtomicLong idGenerator = new AtomicLong(1);

	@Override
	public List<User> findAll() {
		return new ArrayList<>(mockUsers);
	}

	@Override
	public User findById(Long id) {
		return mockUsers.stream()
				.filter(user -> user.getId().equals(id))
				.findFirst()
				.orElse(null);
	}

	@Override
	public User findByEmail(String email) {
		return mockUsers.stream()
				.filter(user -> email.equals(user.getEmail()))
				.findFirst()
				.orElse(null);
	}

	@Override
	public void insert(User user) {
		if (user.getId() == null) {
			user.setId(idGenerator.getAndIncrement());
		}
		user.setCreatedAt(LocalDateTime.now());
		mockUsers.add(user);
	}

	@Override
	public void update(User user) {
		for (int i = 0; i < mockUsers.size(); i++) {
			if (mockUsers.get(i).getId().equals(user.getId())) {
				user.setCreatedAt(mockUsers.get(i).getCreatedAt());
				mockUsers.set(i, user);
				break;
			}
		}
	}

	@Override
	public void delete(Long id) {
		mockUsers.removeIf(user -> user.getId().equals(id));
	}
}
