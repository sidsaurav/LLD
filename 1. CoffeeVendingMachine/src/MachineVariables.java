import enums.CoffeeType;
import enums.ToppingType;
import interfaces.MachineState;

public class MachineVariables {

    CoffeeType coffeeTypeSelected = null;
    ToppingType toppingTypeSelected = null;
    Integer moneyInserted = 0;

    private MachineVariables() { }

    private static MachineVariables INSTANCE;

    public static MachineVariables getInstance() {
        if(INSTANCE == null) {
            INSTANCE = new MachineVariables();
        }
        return INSTANCE;
    }

    public CoffeeType getCoffeeTypeSelected() {
        return coffeeTypeSelected;
    }

    public void setCoffeeTypeSelected(CoffeeType coffeeTypeSelected) {
        this.coffeeTypeSelected = coffeeTypeSelected;
    }

    public ToppingType getToppingTypeSelected() {
        return toppingTypeSelected;
    }

    public void setToppingTypeSelected(ToppingType toppingTypeSelected) {
        this.toppingTypeSelected = toppingTypeSelected;
    }

    public Integer getMoneyInserted() {
        return moneyInserted;
    }

    public void setMoneyInserted(Integer moneyInserted) {
        this.moneyInserted = moneyInserted;
    }
}
