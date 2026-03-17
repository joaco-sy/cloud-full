import GroupsScreen from './screens/GruposScreen'
import ExpensesScreen from './screens/ExpensesScreen';
import PaymentsScreen from './screens/PaymentsScreen';
import GroupDashboard from './screens/GroupDashboard';
import './App.css'
import { BrowserRouter as Router, Routes, Route, useParams } from 'react-router-dom';

function App() {
  return (
    <Router>
      <Routes>
        <Route path="/" element={<GroupsScreen />} />
        <Route path="/groups/:groupId/expenses" element={<ExpensesScreenWrapper />} />
        <Route path="/expenses/:expenseId/payments" element={<PaymentsScreen />} />
        <Route path="/grupo-demo" element={<GroupDashboard />} />
      </Routes>
    </Router>
  );
}

function ExpensesScreenWrapper() {
  const { groupId } = useParams();
  return <ExpensesScreen groupId={groupId} />;
}

export default App
