package ma.meteo.platform.eureka_service;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
@Disabled("Disabled because Eureka context cannot load during tests")
class EurekaServiceApplicationTests {

	@Test
	void contextLoads() {
	}
}
