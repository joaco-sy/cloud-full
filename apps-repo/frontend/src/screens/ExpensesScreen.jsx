import React, { useEffect, useState } from 'react';
import TransfersModal from '../components/TransfersModal';
import Button from '../components/buttons/Button';
import AddExpenseModal from '../components/modals/AddExpenseModal';
import EditUsersButton from '../components/buttons/EditUsersButton';
import EditUsersModal from '../components/modals/EditUsersModal';
import { createExpense, fetchGroupExpenses, deleteExpense } from '../api/expenses.js';
import { fetchGroupUserBalances } from '../api/groups.js';
import { fetchGroupTransfers } from '../api/transfers.js';
import { fetchGroupUsers, addUserToGroup, removeUserFromGroup } from '../api';
import { useNavigate, useParams } from 'react-router-dom';
import UserSidebar from '../components/UserSidebar';
import ExpensesList from '../components/lists/ExpensesList.jsx';
import Sidebar from '../components/Sidebar';
import './GroupDashboard.css';

function ExpensesScreen({ groupId }) {
  const [showTransfers, setShowTransfers] = useState(false); // Asegura que el modal esté oculto al inicio
  const [transfers, setTransfers] = useState([]);
  const [transfersLoading, setTransfersLoading] = useState(false);
  const [transfersError, setTransfersError] = useState(null);
    const loadGroupData = async (groupIdToLoad, { setLoadingState = true, setUsersLoadingState = true } = {}) => {
      if (!groupIdToLoad) return;
      if (setLoadingState) setLoading(true);
      setError(null);
      if (setUsersLoadingState) setUsersLoading(true);
      setUsersError(null);
      try {
        const [expensesData, balancesArr, usersData] = await Promise.all([
          fetchGroupExpenses(groupIdToLoad),
          fetchGroupUserBalances(groupIdToLoad),
          fetchGroupUsers(groupIdToLoad)
        ]);
        setExpenses(expensesData);
        let userBalancesArr = [];
        if (Array.isArray(balancesArr)) {
          userBalancesArr = balancesArr.filter(b => b.userId !== undefined && b.amount !== undefined);
        }
        setUserBalances(userBalancesArr);
        const balances = {};
        if (Array.isArray(balancesArr)) {
          balancesArr.forEach(b => {
            if (b.expenseId !== undefined && b.balance !== undefined) {
              balances[b.expenseId] = b.balance;
            }
          });
        }
        setExpenseBalances(balances);
        setGroupUsers(usersData);
      } catch (err) {
        setError(err.message || 'Failed to load group data');
        setUsersError(err.message || 'Failed to load users');
      } finally {
        if (setLoadingState) setLoading(false);
        if (setUsersLoadingState) setUsersLoading(false);
      }
    };
  const params = useParams();
  const effectiveGroupId = groupId || params.groupId;
  const [expenses, setExpenses] = useState([]);
  const [expenseBalances, setExpenseBalances] = useState({});
  const [userBalances, setUserBalances] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);
  const [showModal, setShowModal] = useState(false);
  const [addError, setAddError] = useState(null);
  const [adding, setAdding] = useState(false);
  const navigate = useNavigate();
  const [groupUsers, setGroupUsers] = useState([]);
  const [usersLoading, setUsersLoading] = useState(false);
  const [usersError, setUsersError] = useState(null);
  const [showEditUsers, setShowEditUsers] = useState(false);
  const [editUsersError, setEditUsersError] = useState(null);
  const [editUsersLoading, setEditUsersLoading] = useState(false);

  useEffect(() => {
    loadGroupData(effectiveGroupId);
  }, [effectiveGroupId]);

  useEffect(() => {
    if (!showTransfers) return;
    setTransfersLoading(true);
    setTransfersError(null);
    async function fetchTransfers() {
      try {
        const data = await fetchGroupTransfers(effectiveGroupId);
        setTransfers(data);
      } catch (err) {
        setTransfersError(err.message || 'Error al obtener transferencias');
        setTransfers([]);
      } finally {
        setTransfersLoading(false);
      }
    }
    fetchTransfers();
  }, [showTransfers, effectiveGroupId]);

  return (
    <div className="group-dashboard">
      <Sidebar />
      <main className="group-main">
        <header className="group-header">
          <div className="group-header-left">
            <h2>Expenses</h2>
            <div className="search-container">
              <input className="group-search" placeholder="Search transactions..." />
            </div>
          </div>
          <div className="group-header-right">
            <button className="group-add-btn" onClick={() => setShowModal(true)}>+ Add Expense</button>
            <div className="user-avatar">
              <img src="https://lh3.googleusercontent.com/aida-public/AB6AXuAkRssNDpA5Daie-w6t4c8u-pSK6uCX6lqc9c3YRMe3xLev1F32atw609uRaK3MiVKvJ5Lmxm3Upp9uNkfky5MHYw3VHgEUuXRb0Fo2NMBbdqHPYJBaRzVK8vR0PZ2C-K1T9xBy7gtFHg0qcal9O8IvxzNH49mHcT2QFd5e0MQ2ZSly4pWcxQFkce2t10KercFcs07GJrPbj2ItxQblr6C6jsGpIbCebAXUM6Bym_wN5txl_Xu0R2-GR5w-Qa3YOLsauwA5LE0kjA" alt="User" />
            </div>
          </div>
        </header>
        <div className="group-content">
          <ExpensesList
            expenses={expenses}
            expenseBalances={expenseBalances}
            groupUsers={groupUsers}
            loading={loading}
            error={error}
            onDelete={async (expense) => {
              await deleteExpense(effectiveGroupId, expense.id);
              setExpenses(prev => prev.filter(ex => ex.id !== expense.id));
            }}
            onCardClick={(expense) =>
              navigate(`/expenses/${expense.id}/payments`, { state: { users: groupUsers } })
            }
          />
        </div>
      </main>
      <aside className="group-aside">
        <UserSidebar
          users={groupUsers}
          userBalances={userBalances}
          loading={usersLoading}
          error={usersError}
        />
      </aside>

      <TransfersModal
        show={showTransfers}
        onClose={() => {
          setShowTransfers(false);
          setTransfers([]);
          setTransfersError(null);
        }}
        transfers={transfers}
        loading={transfersLoading}
        error={transfersError}
        groupUsers={groupUsers}
        groupId={effectiveGroupId}
        onTransferStatusChange={async () => {
          try {
            const balancesArr = await fetchGroupUserBalances(effectiveGroupId);
            let userBalancesArr = [];
            if (Array.isArray(balancesArr)) {
              userBalancesArr = balancesArr.filter(b => b.userId !== undefined && b.amount !== undefined);
            }
            setUserBalances(userBalancesArr);
            const balances = {};
            if (Array.isArray(balancesArr)) {
              balancesArr.forEach(b => {
                if (b.expenseId !== undefined && b.balance !== undefined) {
                  balances[b.expenseId] = b.balance;
                }
              });
            }
            setExpenseBalances(balances);
          } catch (err) {
            // Silenciar error
          }
        }}
      />

      <EditUsersModal
        show={showEditUsers}
        onClose={() => { setShowEditUsers(false); setEditUsersError(null); }}
        users={groupUsers}
        loading={editUsersLoading}
        error={editUsersError}
        onAddUser={async (userId) => {
          setEditUsersLoading(true);
          setEditUsersError(null);
          try {
            await addUserToGroup(effectiveGroupId, userId);
            const updatedUsers = await fetchGroupUsers(effectiveGroupId);
            setGroupUsers(updatedUsers);
          } catch (err) {
            setEditUsersError(err.message || 'Error al agregar usuario');
          } finally {
            setEditUsersLoading(false);
          }
        }}
        onRemoveUser={async (userId) => {
          setEditUsersLoading(true);
          setEditUsersError(null);
          try {
            await removeUserFromGroup(effectiveGroupId, userId);
            await loadGroupData(effectiveGroupId, { setLoadingState: false, setUsersLoadingState: false });
          } catch (err) {
            setEditUsersError(err.message || 'Error al eliminar usuario');
          } finally {
            setEditUsersLoading(false);
          }
        }}
      />

      <AddExpenseModal
        show={showModal}
        onClose={() => { setShowModal(false); setAddError(null); }}
        loading={adding}
        error={addError}
        onAdd={async (name, debtorIds, clearInput) => {
          setAdding(true);
          setAddError(null);
          try {
            const newExpense = await createExpense(groupId, name, debtorIds);
            setExpenses(prev => [...prev, newExpense]);
            setShowModal(false);
            clearInput && clearInput();
          } catch (err) {
            setAddError(err.message || 'Error al crear gasto');
          } finally {
            setAdding(false);
          }
        }}
      />
    </div>
  );
}

export default ExpensesScreen;
