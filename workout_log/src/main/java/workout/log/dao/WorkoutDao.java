package workout.log.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import workout.log.entity.Workout;

public interface WorkoutDao extends JpaRepository<Workout, Long> {

}
