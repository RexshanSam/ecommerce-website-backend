package e_com.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import e_com.demo.Entity.User;

public interface UserRepository extends JpaRepository<User, Long>{
    User findByEmail(String email);
}
