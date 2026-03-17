import React from 'react';
import PaymentDeleteButton from './PaymentDeleteButton';

function PaymentRow({
  user,
  isParticipant,
  onParticipantChange,
  amount,
  onAmountChange,
  editing,
  onEditClick,
  onBlur,
  onKeyDown,
  onDeleteAmount,
  payments
}) {
  return (
    <tr key={user.id}>
      <td style={{ textAlign: 'center' }}>
        <input
          type="checkbox"
          checked={!!isParticipant}
          onChange={onParticipantChange}
          style={{ transform: 'scale(1.2)' }}
          title="Participa en el gasto"
        />
      </td>
      <td>{user.name || user.id}</td>
      <td style={{ display: 'flex', alignItems: 'center', gap: 8 }}>
        {editing ? (
          <input
            type="number"
            min="0"
            value={amount || ''}
            onChange={e => {
              const val = e.target.value;
              if (val === '' || Number(val) >= 0) onAmountChange(val);
            }}
            onBlur={onBlur}
            onKeyDown={onKeyDown}
            autoFocus
            style={{ width: 100, MozAppearance: 'textfield' }}
            className="no-spinner"
            placeholder="$0"
          />
        ) : (
          <>
            <span
              style={{ cursor: 'pointer', color: '#222', background: '#f5f5f5', padding: '2px 8px', borderRadius: 4, display: 'inline-block' }}
              onClick={onEditClick}
              title="Click para editar"
            >
              ${amount || 0}
            </span>
            {amount > 0 && (
              <PaymentDeleteButton onClick={onDeleteAmount} />
            )}
          </>
        )}
      </td>
    </tr>
  );
}

export default PaymentRow;
