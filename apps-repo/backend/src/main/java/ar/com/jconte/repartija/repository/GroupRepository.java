package ar.com.jconte.repartija.repository;

import ar.com.jconte.repartija.model.manager.group.Group;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GroupRepository extends JpaRepository<Group, Integer> {
}
