import React from 'react';
import './UserSidebar.css';

function getInitials(name) {
  return name.split(' ').map(n => n[0]).join('').substring(0, 2);
}

function getColorForUser(index) {
  const colors = ['#10b981', '#6366f1', '#f59e0b', '#f43f5e', '#8b5cf6', '#06b6d4', '#ec4899', '#14b8a6'];
  return colors[index % colors.length];
}

function UserSidebar({ users, userBalances, loading, error }) {
  return (
    <section className="balances-section">
      <div className="balances-header">
        <h3>Group Balances</h3>
        <a href="#" className="see-all-link">See all</a>
      </div>
      {loading && <p>Loading members...</p>}
      {error && <p className="error-message">{error}</p>}
      {!loading && !error && (
        <div className="balances-list">
          {users.length === 0 && <p style={{ color: '#8a9baa' }}>No members in this group.</p>}
          {users.map((user, index) => {
            const balanceObj = userBalances.find(b => String(b.userId) === String(user.id));
            const amount = balanceObj?.amount ?? 0;
            return (
              <div key={user.id} className="balance-item">
                <div className="balance-avatar" style={{ background: getColorForUser(index) }}>
                  {getInitials(user.name || user.username || `User ${user.id}`)}
                </div>
                <div className="balance-info">
                  <p className="balance-name">{user.name || user.username || `Usuario ${user.id}`}</p>
                  {user.email && <p className="balance-group">{user.email}</p>}
                </div>
                <p className={`balance-amount ${amount > 0 ? 'positive' : amount < 0 ? 'negative' : 'neutral'}`}>
                  {amount === 0 ? 'Settled' : amount > 0 ? `+$${amount.toFixed(2)}` : `-$${Math.abs(amount).toFixed(2)}`}
                </p>
              </div>
            );
          })}
        </div>
      )}
    </section>
  );
}

export default UserSidebar;
