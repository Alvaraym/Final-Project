package workout.log.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import lombok.extern.slf4j.Slf4j;
import workout.log.controller.model.UserData;
import workout.log.controller.model.UserData.WorkoutData;
import workout.log.controller.model.UserData.WorkoutData.ExerciseData;
import workout.log.service.LogService;

@RestController
@RequestMapping("/workout_log")
@Slf4j
public class LogController {
	@Autowired
	private LogService logService;
	
	@PostMapping("/user")
	@ResponseStatus(code = HttpStatus.CREATED)
	public UserData createUser(@RequestBody UserData userData) {
		log.info("Creating user {}", userData);
			return logService.saveUser(userData);
	}
	
	@PutMapping("/user/{userId}")
	public  UserData updateUser(@PathVariable Long userId, @RequestBody UserData userData) {
		userData.setUserId(userId);
		log.info("Updating user {}", userData);
		return logService.saveUser(userData);

	}
	
	@GetMapping("/user/{userId}")
	public UserData retrieveUser(@PathVariable Long userId) {
		log.info("Retrieving user with ID={}", userId);
		return logService.retrieveUserById(userId);
	}
	
	@DeleteMapping("/user/{userId}")
	public Map<String, String> deleteUser(@PathVariable Long userId) {
		log.info("Deleting user with ID=", userId + ".");
		logService.deleteUser(userId);
		
		return Map.of("message", "User with ID=" + userId + " was deleted successfully.");
	}
	
	@GetMapping("/workout/{workoutId}")
	public WorkoutData retrieveWorkout(@PathVariable Long workoutId) {
		log.info("Retrieving workout with ID={}", workoutId);
		return logService.retrieveWorkoutById(workoutId);
	}
	
	@GetMapping("/exercise/{exerciseId}")
	public ExerciseData retrieveExercise(@PathVariable Long exerciseId) {
		log.info("Retrieving exercise with ID={}", exerciseId);
		return logService.retrieveExerciseById(exerciseId);
	}

}

