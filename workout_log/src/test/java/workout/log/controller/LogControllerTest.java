package workout.log.controller;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.context.jdbc.SqlConfig;

import workout.log.WorkoutLogApplication;
import workout.log.controller.model.UserData;

@SpringBootTest(webEnvironment = WebEnvironment.NONE, classes = WorkoutLogApplication.class)

@ActiveProfiles("test")
@Sql(scripts = {"classpath:schema.sql", "classpath:data.sql"})
@SqlConfig(encoding = "utf-8")
class LogControllerTest extends LogServiceTestSupport {


	@Test
	void testInsertUser() {
		// Given: A user request
		UserData request = buildInsertUser(1);
		UserData expected = buildInsertUser(1);
		
		// When: the user is added to the user table
		UserData actual = (request);
		
		// Then: the user is returned is what is expected
		assertThat(actual).isEqualTo(expected);
		
		// And: there is one row in the user table.
		assertThat(rowsInUserTable()).isOne();
		

}

	
}
