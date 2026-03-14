package workout.log.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import workout.log.entity.Exercise;

public interface ExerciseDao extends JpaRepository<Exercise, Long> {

}
