package workout.log.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import workout.log.entity.User;

public interface UserDao extends JpaRepository<User, Long> {

}
