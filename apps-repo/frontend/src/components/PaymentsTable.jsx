import React from 'react';
import PaymentRow from './PaymentRow';

function PaymentsTable({
  users,
  participants,
  onParticipantChange,
  userAmounts,
  onAmountChange,
  editingUserId,
  onEditClick,
  onBlur,
  onKeyDown,
  onDeleteAmount,
  payments
}) {
  if (users.length === 0) return <p>No hay usuarios asociados.</p>;
  return (
    <table style={{ width: '100%', marginBottom: 16 }}>
      <thead>
        <tr>
          <th></th>
          <th>Usuario</th>
          <th>Monto gastado</th>
        </tr>
      </thead>
      <tbody>
        {users.map(u => (
          <PaymentRow
            key={u.id}
            user={u}
            isParticipant={participants[u.id]}
            onParticipantChange={e => onParticipantChange(u, e.target.checked)}
            amount={userAmounts[u.id]}
            onAmountChange={val => onAmountChange(u.id, val)}
            editing={editingUserId === u.id}
            onEditClick={() => onEditClick(u.id)}
            onBlur={onBlur}
            onKeyDown={onKeyDown}
            onDeleteAmount={() => onDeleteAmount(u)}
            payments={payments}
          />
        ))}
      </tbody>
    </table>
  );
}

export default PaymentsTable;
