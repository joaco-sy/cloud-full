import React, { useState } from 'react';
import Modal from './modals/Modal';
import { completeTransfer, uncompleteTransfer } from '../api/transfers';

function TransfersModal({ show, onClose, transfers, loading, error, groupUsers, groupId, onTransferStatusChange }) {
  if (!show) return null;
  const safeTransfers = Array.isArray(transfers) ? transfers : [];
  const [localTransfers, setLocalTransfers] = useState(safeTransfers);
  const [loadingTransfer, setLoadingTransfer] = useState(null);

  React.useEffect(() => {
    setLocalTransfers(safeTransfers);
  }, [transfers]);

  const displayTransfers = localTransfers;

  async function handleToggle(idx, t) {
    if (loadingTransfer !== null) return;
    setLoadingTransfer(idx);
    setLocalTransfers(prev => prev.map((tr, i) => {
      if (i === idx) {
        return { ...tr, completed: !tr.completed };
      }
      return tr;
    }));
    try {
      if (!t.completed) {
        const response = await completeTransfer(groupId, t.senderId ?? t.sender, t.receiverId ?? t.receiver, t.amount);
        if (response && response.id) {
          setLocalTransfers(prev => prev.map((tr, i) => {
            if (i === idx) {
              return { ...tr, ...response };
            }
            return tr;
          }));
        }
      } else {
        if (!t.id && t.id !== 0) return;
        await uncompleteTransfer(groupId, t.id);
      }
      if (onTransferStatusChange) onTransferStatusChange();
    } catch (e) {
      setLocalTransfers(prev => prev.map((tr, i) => {
        if (i === idx) {
          return { ...tr, completed: t.completed };
        }
        return tr;
      }));
    } finally {
      setLoadingTransfer(null);
    }
  }

  return (
    <Modal show={show} onClose={onClose} title="Transferencias necesarias">
      {loading && <p>Cargando transferencias...</p>}
      {error && <p className="error-message">{error}</p>}
      {!loading && !error && (
        (safeTransfers.length === 0)
          ? <p>No hay transferencias pendientes.</p>
          : <ul style={{ textAlign: 'left' }}>
              {displayTransfers.map((t, idx) => {
                const fromUser = groupUsers.find(u => String(u.id) === String(t.sender));
                const toUser = groupUsers.find(u => String(u.id) === String(t.receiver));
                const isDone = t.completed;
                return (
                  <li
                    key={`transfer-${idx}`}
                    onClick={() => handleToggle(idx, t)}
                    style={{
                      cursor: loadingTransfer === idx ? 'wait' : 'pointer',
                      textDecoration: isDone ? 'line-through' : 'none',
                      opacity: isDone ? 0.6 : 1,
                      pointerEvents: loadingTransfer !== null && loadingTransfer !== idx ? 'none' : 'auto',
                    }}
                  >
                    <b>{fromUser?.name || fromUser?.username || t.sender}</b> debe transferir <b>${t.amount?.toFixed(2) ?? t.amount}</b> a <b>{toUser?.name || toUser?.username || t.receiver}</b>
                    {loadingTransfer === idx && <span style={{ marginLeft: 8 }}>...</span>}
                  </li>
                );
              })}
            </ul>
      )}
    </Modal>
  );
}

export default TransfersModal;
