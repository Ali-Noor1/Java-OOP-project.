public class Main {
    public static void main(String[] args) {
//   Item Coke = new Item("drink" , 1.5 , "coke");
//   Coke.printItem();
//   Coke.setSize("LARGE");
//   Coke.printItem();
//
//   Item Avocado = new Item("Topping" , 1.5 , "Avocado");
//   Avocado.printItem();

//        Burger burger = new Burger(4.00, "regular" );
//        burger.addToppings("Bacon" , "Cheese"  , "Mayo");
//        burger.printItem();

//        MealOrder reqularMeal  = new MealOrder();
//        reqularMeal.addBurgerToppings("BACON" , "CHEESE" , "MAYO");
//        reqularMeal.setDrinkSize("LARGE");
//        reqularMeal.printItemizesList();


//        MealOrder reqularMeal2 = new MealOrder("turky" , "7-up" , "chili");
//        reqularMeal2.addBurgerToppings("LETTUE" , "CHEESE" , "MAYO");
//        reqularMeal2.setDrinkSize("SMALL");
//        reqularMeal2.printItemizesList();

        MealOrder deluxe = new MealOrder("deluxe" , "7-up" , "chili");
        deluxe.addBurgerToppings("AVOCADO" , "BACON" , "LETTUCE" , "CHEESE" , "MAYO");
        deluxe.setDrinkSize("SMALL");
        deluxe.printItemizesList();

    }
}


