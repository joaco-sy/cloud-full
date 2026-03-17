package ar.com.jconte.repartija.model.manager.transfer;

import ar.com.jconte.repartija.model.manager.User;
import ar.com.jconte.repartija.model.manager.balance.Balances;
import ar.com.jconte.repartija.model.manager.Transfer.Transfer;
import ar.com.jconte.repartija.model.transferencesSolver.heuristica.Heuristic;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class TransactionManager {

    private List<User> users;
    private HashMap<Integer, ArrayList<Transfer>> transfers;

    public TransactionManager(List<User> users) {
        this.users = users;
        transfers = new HashMap<>();
    }

    public void calcularConModeloLineal() {
        // new LPOriginalSolver(users, );
    }

    public void calcularConModeloLineal(double rango) {
        // new RangeSolver( rango );
    }

    public List<Transfer> HeuristicSolver(Balances balances) {
        Heuristic heuristic = new Heuristic(balances);
        return heuristic.solve();
    }

    private void initializeTransfers() {
        for (User user : users) {
            transfers.put(user.getId(), new ArrayList<>());
        }
    }
}
