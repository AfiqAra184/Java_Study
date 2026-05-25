package Tutorial.Variables;

public class Identifiers {
    public static void main(String[] args){
        /*
        The general rules for naming variables are:
        - Names can contain letters, digits, underscores, and dollar signs
        - Names must begin with a letter
        - Names should start with a lowercase letter, and cannot contain whitespace
        - Names can also begin with $ and _
        - Names are case-sensitive ("myVar" and "myvar" are different variables)
        - Reserved words (like Java keywords, such as int or boolean) cannot be used as names
         */

        // Good
        int minutesPerHour = 60;
        //OK, but not so easy to understand what m actually is
        int s = 60;
        System.out.println("There are " + minutesPerHour + " minutes per hour and there are " + s + " seconds per minute");
    }
}
