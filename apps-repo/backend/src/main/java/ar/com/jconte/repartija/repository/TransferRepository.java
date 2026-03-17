package ar.com.jconte.repartija.repository;

import ar.com.jconte.repartija.model.manager.Transfer.Transfer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TransferRepository extends JpaRepository<Transfer, Integer> {
    void deleteByGroupIdAndSenderIdAndReceiverId(Integer groupId, Integer senderId, Integer receiverId);
    List<Transfer> findByGroupId(Integer groupId);
}
