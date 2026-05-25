package Tutorial.Variables;

public class PrintVariables {
    public static void main(String[] args){
        String fName = "John ";
        String lName = "Doe";
        System.out.println("Hello " + fName);
        String fullName = fName + lName;
        System.out.println("Full name: " + fullName);
        int x = 5, y = 6;
        System.out.println("The sum of " + x + " + " + y + " is " + (x + y) + " and not " + x + y);

    }
}
