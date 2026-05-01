public class DeluxeBurger extends Burger {
    private Item deluxe1;
    private Item deluxe2;


    public DeluxeBurger(double price, String name) {
        super(price, name);
    }


    public void addToppings(String extra1, String extra2, String extra3 , String extra4 , String extra5) {
        super.addToppings(extra1, extra2, extra3);
        deluxe1 = new Item("TOPPING" , 0 , extra4);
        deluxe2 = new Item("TOPPING" , 0 , extra5);
    }

    @Override
    public void printItemizedList() {
        super.printItemizedList();

        if (deluxe1 != null){
            deluxe1.printItem();
        }

        if (deluxe2 != null){
            deluxe2.printItem();
        }
    }

    @Override
    public double getExtraPrice(String toppingName) {
        return 0;

    }
}
