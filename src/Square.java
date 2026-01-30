public class Square {
    public static void main(String[] args) {
        System.out.println("The square of the given number is: " + square(4));
        System.out.println("The cube of the given number is: " + cube(4));

        String fullName = getFullName("Salekin", "Raju");
        System.out.println(fullName);

        int age = 12;
        if (ageCheck(age)) {
            System.out.println("You are allowed to ride a bike!");
        } else {
            System.out.println("You are a kid! Go home.");
        }
    }
    static double square(double number){
        return number * number;
    }
    static double cube(double number){
        return number * number * number;
    }

    static String getFullName(String firstName, String lastName){
        return "Your name is: " + firstName + " " + lastName;
    }

    static boolean ageCheck(int age){
        if(age >= 18){
            return true;
        }
        else {
            return false;
        }
    }
}
