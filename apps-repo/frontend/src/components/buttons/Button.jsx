import React from 'react';

function Button({ className = '', onClick, children, type = 'button', ...rest }) {
  return (
    <button
      type={type}
      className={className}
      onClick={onClick}
      {...rest}
    >
      {children}
    </button>
  );
}

export default Button;