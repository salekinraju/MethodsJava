public class HappyBirthday {
    public static void main(String[] args) {
        // method = a block of reusable code that is executed when called ()
        String birthdayGirl = "Simat";
        int yearsInEarth = 23;
        happyBirthday(birthdayGirl, yearsInEarth); //arguments



    }
    static void happyBirthday(String name, int age){
        System.out.printf("Happy Birthday to %s!\n", name);
        System.out.println("Happy birthday to you!");
        System.out.println("Happy Birthday, Happy Birthday");
        System.out.println("Happy Birthday to you!");
        System.out.printf("You are %d years old!\n", age);
        System.out.println("Happy Birthday to you!");
    }
}
