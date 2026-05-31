package Tutorial.Operators;

public class LogicalOperators {
    public static void main(String[] args){
        boolean isLoggedIn = true, isAdmin = false;

        System.out.println("Regular user: " + (isLoggedIn && !isAdmin));
        System.out.println("Has access: " + (isLoggedIn || isAdmin));
        System.out.println("Not logged in: " + (!isLoggedIn));
    }
}
