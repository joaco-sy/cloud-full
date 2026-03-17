import React from 'react';
import './Buttons.css';

export default function EditUsersButton({ onClick }) {
  return (
    <button className="add-group-button" onClick={onClick}>
      ✏️ Editar Usuarios
    </button>
  );
}
