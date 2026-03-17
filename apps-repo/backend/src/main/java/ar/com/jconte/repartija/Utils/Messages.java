package ar.com.jconte.repartija.utils;

public class Messages {
    public static final String DUPLICATE_CREDITOR_PAYMENT = "Ya existe un pago para este creditor";
    public static final String USER_NOT_FOUND = "El usuario no existe";
    public static final String EXPENSE_NOT_FOUND = "El gasto no existe";
    public static final String GROUP_NOT_FOUND = "El grupo no existe";
    public static final String PAYMENT_NOT_FOUND = "El pago no existe";
    public static final String EMAIL_ALREADY_EXISTS = "El email ya está registrado";

    // --- Endpoint documentation ---
    // --- GroupController ---
    public static final String GROUP_GET_ALL_SUMMARY = "Listar grupos";
    public static final String GROUP_GET_ALL = "Devuelve todos los grupos registrados.";
    public static final String GROUP_GET_BY_ID_SUMMARY = "Obtener grupo por ID";
    public static final String GROUP_GET_BY_ID = "Devuelve la información de un grupo específico por su ID.";
    public static final String GROUP_CREATE_SUMMARY = "Crear grupo";
    public static final String GROUP_CREATE = "Crea un nuevo grupo con los datos enviados.";
    public static final String GROUP_GET_EXPENSES_SUMMARY = "Listar gastos de grupo";
    public static final String GROUP_GET_EXPENSES = "Devuelve todos los gastos asociados a un grupo.";
    public static final String GROUP_CREATE_EXPENSE_SUMMARY = "Crear gasto en grupo";
    public static final String GROUP_CREATE_EXPENSE = "Crea un nuevo gasto dentro de un grupo.";
    public static final String GROUP_GET_USERS_SUMMARY = "Listar usuarios de grupo";
    public static final String GROUP_GET_USERS = "Devuelve todos los usuarios asociados a un grupo.";
    public static final String GROUP_DELETE_EXPENSE_SUMMARY = "Eliminar gasto de grupo";
    public static final String GROUP_DELETE_EXPENSE = "Elimina un gasto específico de un grupo.";
    public static final String GROUP_DELETE_SUMMARY = "Eliminar grupo";
    public static final String GROUP_DELETE = "Elimina un grupo por su ID.";
    public static final String GROUP_ADD_USER_SUMMARY = "Agregar usuario a grupo";
    public static final String GROUP_ADD_USER = "Agrega un usuario existente a un grupo.";
    public static final String GROUP_REMOVE_USER_SUMMARY = "Eliminar usuario de grupo";
    public static final String GROUP_REMOVE_USER = "Elimina un usuario de un grupo.";

    // --- ExpenseController ---
    public static final String EXPENSE_GET_ALL_SUMMARY = "Listar gastos";
    public static final String EXPENSE_GET_ALL = "Devuelve todos los gastos registrados.";
    public static final String EXPENSE_GET_BY_ID_SUMMARY = "Obtener gasto por ID";
    public static final String EXPENSE_GET_BY_ID = "Devuelve la información de un gasto específico por su ID.";
    public static final String EXPENSE_CREATE_PAYMENT_SUMMARY = "Crear pago en gasto";
    public static final String EXPENSE_CREATE_PAYMENT = "Crea un nuevo pago asociado a un gasto.";
    public static final String EXPENSE_GET_PAYMENTS_SUMMARY = "Listar pagos de gasto";
    public static final String EXPENSE_GET_PAYMENTS = "Devuelve todos los pagos asociados a un gasto.";
    public static final String EXPENSE_DELETE_PAYMENT_SUMMARY = "Eliminar pago de gasto";
    public static final String EXPENSE_DELETE_PAYMENT = "Elimina un pago específico de un gasto.";

    // --- UserController ---
    public static final String USER_GET_ALL_SUMMARY = "Listar usuarios";
    public static final String USER_GET_ALL = "Devuelve todos los usuarios registrados.";
    public static final String USER_CREATE_SUMMARY = "Crear usuario";
    public static final String USER_CREATE = "Crea un nuevo usuario con los datos enviados.";

    // --- PaymentController ---
    public static final String PAYMENT_GET_ALL_SUMMARY = "Listar pagos";
    public static final String PAYMENT_GET_ALL = "Devuelve todos los pagos registrados.";

    // --- PingController ---
    public static final String PING_SUMMARY = "Ping de salud";
    public static final String PING_DESCRIPTION = "Verifica que la API esté activa y responde 'pong'.";
}
