import React, { useState } from 'react';
import './ExpensesList.css';

function ExpensesList({ expenses, expenseBalances, groupUsers, loading, error, onDelete, onCardClick }) {
  const [openMenuId, setOpenMenuId] = useState(null);
  let lastDate = null;

  const formatDate = (dateString) => {
    if (!dateString) return '';
    const date = new Date(dateString);
    const today = new Date();
    const yesterday = new Date(today);
    yesterday.setDate(yesterday.getDate() - 1);
    
    if (date.toDateString() === today.toDateString()) return 'Today';
    if (date.toDateString() === yesterday.toDateString()) return 'Yesterday';
    return date.toLocaleDateString('en-US', { month: 'short', day: 'numeric', year: 'numeric' });
  };

  const getCategoryIcon = (category) => {
    const icons = {
      'Food & Drink': '🍽️',
      'Utilities': '⚡',
      'Entertainment': '🎬',
      'Transport': '🚗',
      'Shopping': '🛍️',
      'Travel': '✈️',
      'default': '💳'
    };
    return icons[category] || icons['default'];
  };

  const handleMenuClick = (e, expenseId) => {
    e.stopPropagation();
    setOpenMenuId(openMenuId === expenseId ? null : expenseId);
  };

  const handleEditDetails = (e, expense) => {
    e.stopPropagation();
    console.log('Edit details:', expense);
    setOpenMenuId(null);
  };

  const handleDeleteExpense = (e, expense) => {
    e.stopPropagation();
    onDelete(expense);
    setOpenMenuId(null);
  };

  return (
    <section className="expenses-section">
      <div className="expenses-tabs">
        <button className="tab active">All Expenses</button>
        <button className="tab">Recent</button>
        <button className="tab">Pending</button>
      </div>

      <div className="expenses-list">
        {loading && <p>Loading expenses...</p>}
        {error && <p className="error-message">{error}</p>}
        {expenses.length === 0 && !loading && <p>No expenses found.</p>}
        
        {expenses.map((expense) => {
          const balance = expenseBalances[expense.id] ?? 0;
          const formattedDate = formatDate(expense.createdAt);
          const showDateHeader = lastDate !== formattedDate;
          lastDate = formattedDate;
          
          const statusType = balance > 0 ? 'positive' : balance < 0 ? 'negative' : 'neutral';
          const statusText = balance > 0 
            ? `You are owed $${Math.abs(balance).toFixed(2)}`
            : balance < 0
            ? `You owe $${Math.abs(balance).toFixed(2)}`
            : 'Settled';

          return (
            <div key={expense.id}>
              {showDateHeader && <h4 className="expense-date-header">{formattedDate}</h4>}
              
              <div className="expense-card" onClick={() => onCardClick(expense)} style={{ cursor: 'pointer' }}>
                <div className="expense-icon">{getCategoryIcon(expense.category)}</div>
                <div className="expense-info">
                  <h4 className="expense-title">{expense.name || expense.description || 'Expense'}</h4>
                  <p className="expense-meta">{expense.category || 'General'}</p>
                </div>
                <div className="expense-amount">
                  <p className="amount-total">Total: ${(expense.amount || 0).toFixed(2)}</p>
                  <p className={`amount-status ${statusType}`}>{statusText}</p>
                </div>
                <div className="expense-menu-container">
                  <button 
                    className="expense-menu" 
                    onClick={(e) => handleMenuClick(e, expense.id)}
                  >
                    ⋮
                  </button>
                  {openMenuId === expense.id && (
                    <div className="expense-context-menu">
                      <button className="menu-item" onClick={(e) => handleEditDetails(e, expense)}>
                        <span className="menu-icon">✏️</span>
                        Edit details
                      </button>
                      <button className="menu-item delete" onClick={(e) => handleDeleteExpense(e, expense)}>
                        <span className="menu-icon">🗑️</span>
                        Delete expense
                      </button>
                    </div>
                  )}
                </div>
              </div>
            </div>
          );
        })}
      </div>
    </section>
  );
}

export default ExpensesList;
