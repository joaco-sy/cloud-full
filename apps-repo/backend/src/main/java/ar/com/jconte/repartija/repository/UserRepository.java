package ar.com.jconte.repartija.repository;

import ar.com.jconte.repartija.model.manager.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {
    boolean existsByEmail(String email);

    List<User> findByGroupsId(Integer groupId);
}
