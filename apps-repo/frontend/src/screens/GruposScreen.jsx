import React, { useEffect, useState } from 'react';
import Button from '../components/buttons/Button';
import '../screens/GroupsScreen.css';
import { fetchGroups, deleteGroup } from '../api/groups.js';
import GroupList from '../components/lists/GroupList.jsx';

import { useNavigate } from 'react-router-dom';
import AddGroupModal from '../components/modals/AddGroupModal';
import { createGroup } from '../api';

function GroupsScreen() {
  const [groups, setGroups] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);
  const [showModal, setShowModal] = useState(false);
  const [addError, setAddError] = useState(null);
  const [adding, setAdding] = useState(false);
  const navigate = useNavigate();
  const [selectedGroupId, setSelectedGroupId] = useState(null);
  const [groupUsers, setGroupUsers] = useState([]);
  const [groupExpenses, setGroupExpenses] = useState([]);

  useEffect(() => {
    fetchGroups()
      .then((data) => {
        setGroups(data);
        setLoading(false);
      })
      .catch((err) => {
        setError(err.message);
        setLoading(false);
      });
  }, []);

  return (
    <div className="groups-container">
      <div style={{ display: 'flex', justifyContent: 'flex-end', gap: '8px' }}>
        <Button className="back-button" onClick={() => navigate(-1)}>&larr; Volver</Button>
        <Button className="add-group-button" onClick={() => setShowModal(true)}>+ Agregar Grupo</Button>
      </div>

      <AddGroupModal
        show={showModal}
        onClose={() => { setShowModal(false); setAddError(null); }}
        loading={adding}
        error={addError}
        onAdd={async (name, userIds, clearInput) => {
          setAdding(true);
          setAddError(null);
          try {
            const newGroup = await createGroup(name, userIds);
            setGroups(prev => [...prev, newGroup]);
            setShowModal(false);
            clearInput && clearInput();
          } catch (err) {
            setAddError(err.message || 'Error al crear grupo');
          } finally {
            setAdding(false);
          }
        }}
      />
      <h2>Lista de Grupos</h2>
      {loading && <p>Cargando grupos...</p>}
      {error && <p className="error-message">{error}</p>}

      <div className="groups-page">
          <GroupList
            groups={groups}
            onGroupClick={group => navigate(`/groups/${group.id}/expenses`)}
            onDeleteGroup={async group => {
              await deleteGroup(group.id);
              setGroups(prev => prev.filter(g => g.id !== group.id));
              if (selectedGroupId === group.id) {
                setSelectedGroupId(null);
                setGroupUsers([]);
                setGroupExpenses([]);
              }
            }}
          />
      </div>
    </div>
  );
}

  export default GroupsScreen;
