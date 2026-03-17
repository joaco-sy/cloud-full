import React, { useState } from 'react';
import Modal from './Modal';

function AddPaymentModal({ show, onClose, onAdd, loading, error }) {
  const [amount, setAmount] = useState("");

  const handleAdd = async () => {
    if (!amount) return;
    await onAdd(parseFloat(amount), () => { setAmount(""); });
  };

  React.useEffect(() => {
    if (!show) { setAmount(""); }
  }, [show]);

  if (!show) return null;

  return (
    <Modal title="Agregar Pago" onClose={onClose}>
      <input
        type="number"
        placeholder="Monto"
        value={amount}
        onChange={e => setAmount(e.target.value)}
        className="modal-input no-spinner"
        autoFocus
      />
      <div className="modal-actions">
        <button onClick={onClose}>Cancelar</button>
        <button
          onClick={handleAdd}
          disabled={!amount || loading}
        >{loading ? 'Agregando...' : 'Agregar'}</button>
      </div>
      {error && <div className="error-message" style={{marginTop:8}}>{error}</div>}
    </Modal>
  );
}

export default AddPaymentModal;
