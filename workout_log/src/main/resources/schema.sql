


DROP TABLE IF EXISTS workout_exercise;
DROP TABLE IF EXISTS exercise;
DROP TABLE IF EXISTS workout;
DROP TABLE IF EXISTS user;



CREATE TABLE user (
  user_id INT NOT NULL AUTO_INCREMENT,
  first_name VARCHAR(128) NOT NULL,
  last_name VARCHAR(128) NOT NULL,
  email VARCHAR(128) NOT NULL,
  phone VARCHAR(30),
  PRIMARY KEY (user_id)
);

CREATE TABLE workout (
  workout_id INT NOT NULL AUTO_INCREMENT,
  user_id INT NOT NULL,
  workout_name VARCHAR(60) NOT NULL,
  date VARCHAR(20) NOT NULL,
  workout_duration VARCHAR(20),
  PRIMARY KEY(workout_id),
  FOREIGN KEY (user_id) 	REFERENCES user (user_id) ON DELETE CASCADE
); 

CREATE TABLE exercise (
  exercise_id INT NOT NULL AUTO_INCREMENT,
  exercise_name VARCHAR(60) NOT NULL,
  exercise_duration VARCHAR(30) NOT NULL,
  PRIMARY KEY(exercise_id)
);

CREATE TABLE workout_exercise (
workout_id INT NOT NULL,
exercise_id INT NOT NULL,
FOREIGN KEY (workout_id) REFERENCES workout (workout_id) ON DELETE CASCADE,
FOREIGN KEY (exercise_id) REFERENCES exercise (exercise_id) ON DELETE CASCADE
);