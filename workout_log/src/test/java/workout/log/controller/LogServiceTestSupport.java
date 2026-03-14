package workout.log.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.jdbc.JdbcTestUtils;

import workout.log.controller.model.UserData;
import workout.log.entity.User;

public class LogServiceTestSupport {
	
	private static final String USER_TABLE = "user";

	//@formatter:off
	private UserData insertUser1 = new UserData(
			1L,
			"Randy",
			"Moss",
			"randmoss2@gmail.com",
			"(201)-365-1587"
			);
	
	private UserData insertUser2 = new UserData(
			2L,
			"Tanner",
			"Mills",
			"tannermills@yahoo.com",
			"(410)-145-5632"
			);
	

	
	//@formatter:on
	
	
@Autowired
private JdbcTemplate jdbcTemplate;

@Autowired
private LogController logController;

	
protected UserData buildInsertUser(int which) {
	return which == 1 ? insertUser1 : insertUser2;
}

protected int rowsInUserTable() {
	return JdbcTestUtils.countRowsInTable(jdbcTemplate, USER_TABLE);
}

protected UserData insertUser(UserData userData) {
	User user = userData.toUser();
	UserData clone = new UserData(user);
	
	clone.setUserId(null);
	return logController.createUser(clone);
}

}
