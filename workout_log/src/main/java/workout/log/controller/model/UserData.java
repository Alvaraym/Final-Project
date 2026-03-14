package workout.log.controller.model;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

import lombok.Data;
import lombok.NoArgsConstructor;
import workout.log.entity.Exercise;
import workout.log.entity.User;
import workout.log.entity.Workout;

@Data
@NoArgsConstructor
public class UserData {

	private Long userId;
	private String firstName;
	private String lastName;
	private String email;
	private String phone;

	private Set<WorkoutData> workouts = new HashSet<>();

	public UserData(User user) {
		this.userId = user.getUserId();
		this.firstName = user.getFirstName();
		this.lastName = user.getLastName();
		this.email = user.getEmail();
		this.phone = user.getPhone();
		
		for(Workout workout : user.getWorkouts()) {
			this.workouts.add(new WorkoutData(workout));
		}
	}



	public UserData(Long userId, String firstName, String lastName, String email, String phone) {
		this.userId = userId;
		this.firstName = firstName;
		this.lastName = lastName;
		this.email = email;
		this.phone = phone;
	}
	
	public User toUser() {
		User user = new User();
		
		user.setUserId(userId);
		user.setFirstName(firstName);
		user.setLastName(lastName);
		user.setEmail(email);
		user.setPhone(phone);
		
		for(WorkoutData workoutData : workouts) {
			user.getWorkouts().add(workoutData.toWorkout());
		}
		
		return user;
	}
	

	
	@Data
	@NoArgsConstructor
	public static class WorkoutData {
		
		private Long workoutId;
		
		
		private String workoutName;
		
		
		private LocalDateTime date;
		
		private Integer workoutDuration;
		
		private Set<ExerciseData> exercises = new HashSet<>();
		
		public 	WorkoutData(Workout workout) {
			this.workoutId = workout.getWorkoutId();
			this.workoutName = workout.getWorkoutName();
			this.date = workout.getDate();
			this.workoutDuration = workout.getWorkoutDuration();
			
			for(Exercise exercise : workout.getExercises()) {
				this.exercises.add(new ExerciseData(exercise));
			}
		}
	
	
		public Workout toWorkout() {
			Workout workout = new Workout();
			
			workout.setWorkoutId(workoutId);
			workout.setWorkoutName(workoutName);
			workout.setDate(date);
			workout.setWorkoutDuration(workoutDuration);
			
			for(ExerciseData exerciseData : exercises) {
				workout.getExercises().add(exerciseData.toExercise());
			}
			
			
			return workout;
			
		
	}
	
	
	
		@Data
		@NoArgsConstructor
	 	public static class ExerciseData {
			private Long exerciseId;
			private String exerciseName;
			private String exerciseDuration;
			
			public ExerciseData(Exercise exercise) {
				this.exerciseId = exercise.getExerciseId();
				this.exerciseName = exercise.getExerciseName();
				this.exerciseDuration = exercise.getExerciseDuration();
				
			}
			
			public Exercise toExercise() {
				Exercise exercise = new Exercise();
				
				return exercise;
				
			}
			
		

		
	
}
}
}

	
	

	


	
		
	
	

