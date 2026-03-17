import React, { useState } from 'react';
import Modal from './Modal';

function AddExpenseModal({ show, onClose, onAdd, loading, error }) {
  const [name, setName] = useState("");

  const handleAdd = async () => {
    if (!name.trim()) return;
    await onAdd(name.trim(), [1, 3], () => setName(""));
  };

  React.useEffect(() => {
    if (!show) setName("");
  }, [show]);

  if (!show) return null;

  return (
    <Modal title="Agregar Gasto" onClose={onClose}>
      <input
        type="text"
        placeholder="Nombre del gasto"
        value={name}
        onChange={e => setName(e.target.value)}
        autoFocus
        className="modal-input"
      />
      <div className="modal-actions">
        <button onClick={onClose}>Cancelar</button>
        <button
          onClick={handleAdd}
          disabled={!name.trim() || loading}
        >{loading ? 'Agregando...' : 'Agregar'}</button>
      </div>
      {error && <div className="error-message" style={{marginTop:8}}>{error}</div>}
    </Modal>
  );
}

export default AddExpenseModal;
