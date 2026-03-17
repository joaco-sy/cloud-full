import React from 'react';
import './Card.css';

function Card({ children, onClick, tabIndex = 0, role = 'button', onKeyPress }) {
  return (
    <div
      className="card-component"
      tabIndex={tabIndex}
      role={role}
      onClick={onClick}
      onKeyPress={onKeyPress}
    >
      {children}
    </div>
  );
}

export default Card;
