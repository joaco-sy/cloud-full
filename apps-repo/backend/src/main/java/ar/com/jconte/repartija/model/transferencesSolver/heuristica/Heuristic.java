package ar.com.jconte.repartija.model.transferencesSolver.heuristica;

import ar.com.jconte.repartija.model.manager.balance.Balances;
import ar.com.jconte.repartija.model.manager.Transfer.Transfer;
import ar.com.jconte.repartija.model.manager.User;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Heuristic {

    private Balances balances;
    private int value;

    public Heuristic(Balances balances) {
        this.balances = balances;
    }

    public List<Transfer> solve() {
        List<Transfer> transfers = new ArrayList<>();

        balances.sort();

        double newValue;
        int counter = 0;
        double minValue = 0;

        while (!(balances.getFirstBalance() == 0 || balances.getLastBalance() == 0)) {
            counter++;

            newValue = balances.getFirstBalance() + balances.getLastBalance();
            minValue = balances.getAbsMin();

            if (newValue < 0) {
                balances.setFirstBalance(newValue);
                balances.setLastBalance(0.0);
            } else {
                balances.setFirstBalance(0.0);
                balances.setLastBalance(newValue);
            }

            User sender = new User();
            sender.setId(balances.getFirstID());
            User receiver = new User();
            receiver.setId(balances.getLastID());
            transfers.add(new Transfer(sender, receiver, minValue));

            balances.sort();
        }

        value = counter;
        return transfers;
    }

}
