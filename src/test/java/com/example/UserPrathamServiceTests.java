package com.example;

import com.example.entity.UserPratham;
import com.example.service.UserPrathamService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.assertNotNull;


@SpringBootTest
@ActiveProfiles("test")
public class UserPrathamServiceTests {
	@Autowired
	private UserPrathamService userPrathamService;

	@Test
	public void testAddUserSp() {
		UserPratham userSp = new UserPratham();
		userSp.setName("Test");
		userSp.setEmail("test@example.com");
		assertNotNull(userPrathamService.addUserSp(userSp).getId());
	}
}