import React from 'react';
import './Sidebar.css';

export default function Sidebar() {
  return (
    <aside className="sidebar">
      <div className="sidebar-header">
        <div className="sidebar-logo">Vortex</div>
        <p className="sidebar-subtitle">Pro Account</p>
      </div>
      <nav className="sidebar-menu">
        <a href="#" className="sidebar-item active">
          📊 Dashboard
        </a>
        <a href="#" className="sidebar-item">
          👥 Grupos
        </a>
        <a href="#" className="sidebar-item">
          👤 Amigos
        </a>
        <a href="#" className="sidebar-item">
          🔔 Actividad
        </a>
        <a href="#" className="sidebar-item">
          ⚙️ Configuración
        </a>
      </nav>
      {/* Almacenamiento eliminado */}
    </aside>
  );
}
