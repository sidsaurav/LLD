import enums.CoffeeType;
import enums.ToppingType;
import interfaces.MachineState;

public class StateToppingSelected implements MachineState {

    @Override
    public void selectCoffee(CoffeeType coffeeType) {
        // throw error
    }

    @Override
    public void selectTopping(ToppingType toppingType) {
        // throw error
    }

    @Override
    public void insertMoney(Integer money) {
        MachineVariables.getInstance().setMoneyInserted(money);
    }

    @Override
    public void dispense() {
        // throw error
    }
}
