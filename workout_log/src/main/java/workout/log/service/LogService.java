package workout.log.service;

import java.util.NoSuchElementException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import workout.log.controller.model.UserData;
import workout.log.controller.model.UserData.WorkoutData;
import workout.log.controller.model.UserData.WorkoutData.ExerciseData;
import workout.log.dao.ExerciseDao;
import workout.log.dao.UserDao;
import workout.log.dao.WorkoutDao;
import workout.log.entity.Exercise;
import workout.log.entity.User;
import workout.log.entity.Workout;

@Service
public class LogService {

	@Autowired
	private UserDao userDao;

	@Autowired
	private WorkoutDao workoutDao;

	@Autowired
	private ExerciseDao exerciseDao;

	@Transactional(readOnly = false)
	public UserData saveUser(UserData userData) {
		User user = userData.toUser();
		User dbUser = userDao.save(user);

		return new UserData(dbUser);
	}

	@Transactional(readOnly = true)
	public UserData retrieveUserById(Long userId) {
		User user = findUserById(userId);
		return new UserData(user);

	}

	private User findUserById(Long userId) {
		return userDao.findById(userId)
				.orElseThrow(() -> new NoSuchElementException("User with ID=" + userId + " was not found."));
	}

	@Transactional(readOnly = false)
	public void deleteUser(Long userId) {
		User user = findUserById(userId);
		userDao.delete(user);
	}

	@Transactional(readOnly = true)
	public WorkoutData retrieveWorkoutById(Long workoutId) {
		Workout workout = findWorkoutById(workoutId);
		return new WorkoutData(workout);

	}

	private Workout findWorkoutById(Long workoutId) {
		return workoutDao.findById(workoutId)
				.orElseThrow(() -> new NoSuchElementException("Workout with ID=" + workoutId + " was not found."));
	}

	@Transactional(readOnly = true)
	public ExerciseData retrieveExerciseById(Long exerciseId) {
		Exercise exercise = findExerciseById(exerciseId);
		return new ExerciseData(exercise);
	}

	private Exercise findExerciseById(Long exerciseId) {
		return exerciseDao.findById(exerciseId)
				.orElseThrow(() -> new NoSuchElementException("Exercise with ID=" + exerciseId + " was not found."));
	}

}
