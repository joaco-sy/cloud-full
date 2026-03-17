package ar.com.jconte.repartija.service;

import ar.com.jconte.repartija.dto.transfer.TransferResponse;
import ar.com.jconte.repartija.model.manager.Transfer.Transfer;
import ar.com.jconte.repartija.model.manager.User;
import ar.com.jconte.repartija.model.manager.group.Group;
import ar.com.jconte.repartija.repository.TransferRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
public class TransferService {
    @Autowired
    private TransferRepository transferRepository;

    public TransferResponse toDto(Transfer t) {
        return new TransferResponse(
            t.getId(),
            t.getSender() != null ? t.getSender().getId() : null,
            t.getReceiver() != null ? t.getReceiver().getId() : null,
            t.getAmount(),
            t.getCompleted() != null ? t.getCompleted() : false
        );
    }

    public Transfer createTransfer(Group group, User sender, User receiver, Double amount) {
        Transfer transfer = new Transfer(sender, receiver, amount, group);
        return transferRepository.save(transfer);
    }

    @Transactional
    public void deleteTransferByIds(Integer groupId, Integer senderId, Integer receiverId) {
        transferRepository.deleteByGroupIdAndSenderIdAndReceiverId(groupId, senderId, receiverId);
    }

}
