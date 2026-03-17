import React from 'react';
import './GroupQuickActions.css';

export default function GroupQuickActions() {
  return (
    <section className="quick-actions-section">
      <h3 className="quick-actions-title">Quick Actions</h3>
      <div className="quick-buttons">
        <button className="quick-btn">
          <span className="quick-icon">📸</span>
          <span>Scan Receipt</span>
        </button>
        <button className="quick-btn">
          <span className="quick-icon">✉️</span>
          <span>Settle Up</span>
        </button>
      </div>
      <div className="invite-card">
        <h4>Invite friends</h4>
        <p>Split expenses even faster by inviting your roommates.</p>
        <a href="#" className="invite-link">Share Link</a>
      </div>
    </section>
  );
}
