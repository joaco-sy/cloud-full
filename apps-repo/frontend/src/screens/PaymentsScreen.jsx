import React, { useEffect, useState } from 'react';
import Button from '../components/buttons/Button';
import { useParams, useNavigate, useLocation } from 'react-router-dom';
import { fetchExpensePayments, createPayment, deletePayment, updatePayment } from '../api/payments.js';
import { addDebtorToExpense, removeDebtorFromExpense, getDebtorsForExpense } from '../api/debtors.js';
import PaymentsTable from '../components/PaymentsTable';

function PaymentsScreen() {
  const { expenseId } = useParams();
  const navigate = useNavigate();
  const location = useLocation();
  const usersFromState = location.state?.users || [];
  const [payments, setPayments] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);
  const [users, setUsers] = useState(usersFromState);
  const [userAmounts, setUserAmounts] = useState({});
  const [editingUserId, setEditingUserId] = useState(null);
  const [participants, setParticipants] = useState({});

  useEffect(() => {
    setLoading(true);
    setError(null);
    Promise.all([
      fetchExpensePayments(expenseId),
      getDebtorsForExpense(expenseId)
    ])
      .then(([data, debtors]) => {
        setPayments(data);
        const pagosPorUsuario = {};
        data.forEach(p => {
          if (p.creditorId) {
            pagosPorUsuario[p.creditorId] = (pagosPorUsuario[p.creditorId] || 0) + (p.amount || 0);
          }
        });
        setUserAmounts(pagosPorUsuario);
        let debtorIds = [];
        if (Array.isArray(debtors) && debtors.length > 0 && typeof debtors[0] === 'object' && debtors[0] !== null) {
          debtorIds = debtors.map(d => String(d.id));
        } else {
          debtorIds = (debtors || []).map(d => String(d));
        }
        const partObj = {};
        usersFromState.forEach(u => { partObj[u.id] = debtorIds.includes(String(u.id)); });
        setParticipants(partObj);
      })
      .catch((err) => {
        setError(err.message);
      })
      .finally(() => setLoading(false));
  }, [expenseId, usersFromState]);

  const handleAmountChange = (userId, value) => {
    setUserAmounts(prev => ({ ...prev, [userId]: value }));
  };

  const handleEditClick = (userId) => {
    setEditingUserId(userId);
  };

  const handleBlur = async () => {
    if (editingUserId !== null) {
      const userId = editingUserId;
      const prevPayment = payments.find(p => String(p.creditorId) === String(userId));
      const prevAmount = prevPayment ? prevPayment.amount : 0;
      const newAmount = Number(userAmounts[userId]) || 0;
      try {
        if (prevAmount === 0 && newAmount !== 0) {
          await createPayment(expenseId, newAmount, userId);
        } else if (prevAmount !== 0 && newAmount === 0 && prevPayment) {
          await deletePayment(expenseId, prevPayment.id);
        } else if (prevAmount !== 0 && newAmount !== 0 && prevPayment) {
          await updatePayment(expenseId, prevPayment.id, newAmount, userId);
        }
        const updated = await fetchExpensePayments(expenseId);
        setPayments(updated);
        const pagosPorUsuario = {};
        updated.forEach(p => {
          if (p.creditorId) {
            pagosPorUsuario[p.creditorId] = (pagosPorUsuario[p.creditorId] || 0) + (p.amount || 0);
          }
        });
        setUserAmounts(pagosPorUsuario);
      } catch (err) {
        setError(err.message);
      }
    }
    setEditingUserId(null);
  };

  const handleInputKeyDown = (e) => {
    if (e.key === 'Enter') {
      handleBlur();
    }
  };

  const handleParticipantChange = async (user, checked) => {
    setParticipants(prev => ({ ...prev, [user.id]: checked }));
    try {
      if (checked) {
        await addDebtorToExpense(expenseId, user.id);
      } else {
        await removeDebtorFromExpense(expenseId, user.id);
      }
    } catch (err) {
      setError(err.message);
    }
  };

  const handleDeleteAmount = async (user) => {
    const prevPayment = payments.find(p => String(p.creditorId) === String(user.id));
    if (prevPayment) {
      try {
        await deletePayment(expenseId, prevPayment.id);
        const updated = await fetchExpensePayments(expenseId);
        setPayments(updated);
        const pagosPorUsuario = {};
        updated.forEach(p => {
          if (p.creditorId) {
            pagosPorUsuario[p.creditorId] = (pagosPorUsuario[p.creditorId] || 0) + (p.amount || 0);
          }
        });
        setUserAmounts(pagosPorUsuario);
      } catch (err) {
        setError(err.message);
      }
    } else {
      setUserAmounts(prev => ({ ...prev, [user.id]: 0 }));
    }
  };

  return (
    <div className="groups-container">
      <div style={{ display: 'flex', justifyContent: 'flex-end', gap: '8px' }}>
        <Button className="back-button" onClick={() => navigate(-1)}>&larr; Volver</Button>
      </div>
      <h2>Gastos por usuario</h2>
      {loading && <p>Cargando...</p>}
      {error && <p className="error-message">{error}</p>}

      <div className="groups-list">
        <PaymentsTable
          users={users}
          participants={participants}
          onParticipantChange={handleParticipantChange}
          userAmounts={userAmounts}
          onAmountChange={handleAmountChange}
          editingUserId={editingUserId}
          onEditClick={handleEditClick}
          onBlur={handleBlur}
          onKeyDown={handleInputKeyDown}
          onDeleteAmount={handleDeleteAmount}
          payments={payments}
        />
      </div>
    </div>
  );
}

export default PaymentsScreen;
