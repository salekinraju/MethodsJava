public class OverloadedMethod {
    public static void main(String[] args) {
        // overloaded methods = methods that share the same name, but different parameters

        String burger = doublePatty("Chicken", "Cheese");
        System.out.println(burger);
        System.out.println(add(1,2, 949594));
    }
    static String doublePatty (String chicken){
        return chicken + " Burger";
    }
    static String doublePatty (String patty, String topping){
        return  patty + " " + topping + " Burger";
    }

    static double add (double a, double b) {
        return a + b;
    }
    static double add (double a, double b, double c) {
        return a + b + c;
    }
    static double add (double a, double b, double c, double d) {
        return a + b + c + d;
    }
}
