import React, { useState, useEffect } from 'react';
import Modal from './Modal';

function EditUsersModal({ show, onClose, onEdit, loading, error, users = [], onAddUser, onRemoveUser }) {
  const [newUserId, setNewUserId] = useState('');

  useEffect(() => {
    if (!show) setNewUserId('');
  }, [show]);

  if (!show) return null;

  return (
    <Modal title="Editar Usuarios" onClose={onClose}>
      <div>
        <div style={{marginBottom:8}}>
          <input
            type="text"
            placeholder="ID de usuario a agregar"
            value={newUserId}
            onChange={e => setNewUserId(e.target.value)}
            className="modal-input"
          />
              <button
                className="btn btn-primary"
                onClick={() => { if(newUserId.trim()) { onAddUser(newUserId.trim()); setNewUserId(''); } }}
                disabled={loading}
              >
                {loading ? 'Agregando...' : 'Agregar Usuario'}
              </button>
        </div>
        <ul style={{marginBottom:8}}>
          {users.map(u => (
            <li key={u.id} style={{display:'flex',alignItems:'center',gap:8}}>
              <span>{u.name || u.id}</span>
                <button
                  className="btn btn-danger"
                  onClick={() => onRemoveUser(u.id)}
                  disabled={loading}
                >
                  Eliminar
                </button>
            </li>
          ))}
        </ul>
      </div>
      <div className="modal-actions">
          <button className="btn" onClick={onClose}>Cerrar</button>
      </div>
      {error && <div className="error-message" style={{marginTop:8}}>{error}</div>}
    </Modal>
  );
}

export default EditUsersModal;
