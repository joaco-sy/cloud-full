import React from 'react';
import './GroupSummaryCards.css';

export default function GroupSummaryCards({ group }) {
  return (
    <div className="summary-cards">
      <div className="summary-card">
        <p className="card-label">Balance Total</p>
        <h3 className="card-amount">${group.totalBalance.toFixed(2)}</h3>
        <p className="card-trend">↗️ +12.5% este mes</p>
      </div>

      <div className="summary-card">
        <p className="card-label">Te deben</p>
        <h3 className="card-amount positive">${group.youAreOwed.toFixed(2)}</h3>
        <p className="card-subtitle">De 8 personas</p>
      </div>

      <div className="summary-card">
        <p className="card-label">Debes</p>
        <h3 className="card-amount negative">${group.youOwe.toFixed(2)}</h3>
        <p className="card-subtitle">A 3 personas</p>
      </div>
    </div>
  );
}
