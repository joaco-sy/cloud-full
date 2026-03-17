import React from 'react';
import './GroupBalances.css';

function getInitials(name) {
  return name.split(' ').map(n => n[0]).join('');
}

export default function GroupBalances({ balances }) {
  return (
    <section className="balances-section">
      <div className="balances-header">
        <h3>Group Balances</h3>
        <a href="#" className="see-all-link">See all</a>
      </div>
      <div className="balances-list">
        {balances.map((b, i) => (
          <div key={i} className="balance-item">
            <div className="balance-avatar" style={{ background: b.color }}>
              {getInitials(b.name)}
            </div>
            <div className="balance-info">
              <p className="balance-name">{b.name}</p>
              <p className="balance-group">{b.subtitle}</p>
            </div>
            <p className={`balance-amount ${b.amount > 0 ? 'positive' : b.amount < 0 ? 'negative' : 'neutral'}`}>
              {b.amount === 0 ? 'Settled' : b.amount > 0 ? `+$${b.amount.toFixed(2)}` : `-$${Math.abs(b.amount).toFixed(2)}`}
            </p>
          </div>
        ))}
      </div>
    </section>
  );
}
