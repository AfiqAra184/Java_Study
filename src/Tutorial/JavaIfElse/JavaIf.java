package Tutorial.JavaIfElse;

public class JavaIf {
    public static void main(String[] args){
        boolean isRaining = true;
        if (isRaining){
            System.out.println("Bring an umbrella");
            System.out.println("Inside if statement");
        }

        if (20 > 18)
            System.out.println("20 is greater than 18");
        System.out.println("This stupid line just run (not part of if statement)");
    }
}
