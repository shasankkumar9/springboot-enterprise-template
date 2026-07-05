package dev.shasank.template;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(
	webEnvironment = SpringBootTest.WebEnvironment.MOCK,
	properties = {
		"spring.autoconfigure.exclude=org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration,org.springframework.boot.hibernate.autoconfigure.HibernateJpaAutoConfiguration",
		"spring.main.lazy-initialization=true",
		"security.auth.username=test-user",
		"security.auth.password=test-password",
		"security.jwt.secret=abcdefghijklmnopqrstuvwxyz123456",
		"security.jwt.expiration-ms=3600000"
	}
)
class SpringbootEnterpriseTemplateApplicationTests {

	@Test
	void contextLoads() {
	}

}
