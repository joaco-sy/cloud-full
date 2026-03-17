import React from 'react';
import './GroupExpensesList.css';

export default function GroupExpensesList({ expenses }) {
  let lastDate = null;

  return (
    <section className="expenses-section">
      <div className="expenses-tabs">
        <button className="tab active">All Expenses</button>
        <button className="tab">Recent</button>
        <button className="tab">Pending</button>
        <button className="tab">Settled</button>
      </div>

      <div className="expenses-list">
        {expenses.map((exp) => {
          const showDateHeader = lastDate !== exp.date;
          lastDate = exp.date;

          return (
            <div key={exp.id}>
              {showDateHeader && <h4 className="expense-date-header">{exp.date}</h4>}
              
              <div className="expense-card">
                <div className="expense-icon">{exp.icon}</div>
                <div className="expense-info">
                  <h4 className="expense-title">{exp.title}</h4>
                  <p className="expense-meta">{exp.category} • {exp.location}</p>
                </div>
                <div className="expense-amount">
                  <p className="amount-total">Total: ${exp.total.toFixed(2)}</p>
                  <p className={`amount-status ${exp.statusType}`}>{exp.status}</p>
                </div>
                <div className="expense-avatars">
                  {exp.participants.map((url, idx) => (
                    <img key={idx} src={url} alt="participant" className="avatar-img" />
                  ))}
                  {exp.participants.length > 2 && <div className="avatar-more">+{exp.participants.length - 2}</div>}
                </div>
                <button className="expense-menu">⋮</button>
              </div>
            </div>
          );
        })}
      </div>
    </section>
  );
}
