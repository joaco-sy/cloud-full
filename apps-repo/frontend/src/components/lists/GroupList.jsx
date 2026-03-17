import React from 'react';
import Card from '../cards/Card';
import DeleteButton from '../buttons/DeleteButton';

function GroupList({ groups, onGroupClick, onDeleteGroup }) {
  return (
    <div className="groups-list">
      {groups.map((group) => (
        <Card
          key={group.id}
          onClick={() => onGroupClick(group)}
          onKeyPress={e => { if (e.key === 'Enter') onGroupClick(group); }}
        >
          <div className="payment-card">
            <div className="payment-info">
              <span className="group-name">{group.name}</span>
            </div>
            <div className="payment-actions">
              <DeleteButton
                onConfirm={() => onDeleteGroup(group)}
                title="Borrar grupo"
                confirmTitle="¿Borrar grupo?"
              />
            </div>
          </div>
        </Card>
      ))}
    </div>
  );
}

export default GroupList;
