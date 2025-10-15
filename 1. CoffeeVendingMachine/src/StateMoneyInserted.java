import enums.CoffeeType;
import enums.ToppingType;
import interfaces.MachineState;

public class StateMoneyInserted implements MachineState {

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
        // throw error
    }

    @Override
    public void dispense() {
        System.out.println("Dispensing coffee");
    }
}
