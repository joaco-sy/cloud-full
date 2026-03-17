
import React, { useState } from 'react';
import trashIcon from '../../assets/trash.svg';
import styles from './DeleteButton.module.css';

export default function DeleteButton({
  onConfirm,
  title = 'Borrar',
  confirmTitle = '¿Borrar?',
  confirmLabel = 'Sí',
  cancelLabel = 'No',
  icon = trashIcon,
  iconWidth = 28,
  stopPropagation = true,
}) {
  const [showConfirm, setShowConfirm] = useState(false);
  const [loading, setLoading] = useState(false);

  const open = (e) => {
    if (stopPropagation && e && e.stopPropagation) e.stopPropagation();
    setShowConfirm(true);
  };

  const handleConfirm = async (e) => {
    if (e && e.stopPropagation) e.stopPropagation();
    setLoading(true);
    try {
      await onConfirm();
    } finally {
      setLoading(false);
      setShowConfirm(false);
    }
  };

  const handleCancel = (e) => {
    if (e && e.stopPropagation) e.stopPropagation();
    setShowConfirm(false);
  };

  return (
    <>
      {showConfirm ? (
        <div className={styles.confirmPopup} onClick={e => e.stopPropagation()}>
          <div className={styles.confirmTitle}>{confirmTitle}</div>
          <div className={styles.confirmActions}>
            <button
              className={`${styles.confirmBtn} ${styles.confirm}`}
              onClick={handleConfirm}
              disabled={loading}
            >
              {confirmLabel}
            </button>
            <button
              className={`${styles.confirmBtn} ${styles.cancel}`}
              onClick={handleCancel}
              disabled={loading}
            >
              {cancelLabel}
            </button>
          </div>
        </div>
      ) : (
        <button
          title={title}
          className={styles.deleteBtn}
          onClick={open}
        >
          <img src={icon} alt={title} width={iconWidth} height={iconWidth} className={styles.deleteBtnImg} />
        </button>
      )}
    </>
  );
}
