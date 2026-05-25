package Tutorial.Variables;

public class Constants {
    public static void main(String[] args){
        /*
        When to Use final?
        You should declare variables as final when their values should never change.
        For example, the number of minutes in an hour, or your birth year:
         */
        final int MINUTES_PER_HOUR = 60;
        final int BIRTHYEAR = 1980;
        System.out.println("There are " + MINUTES_PER_HOUR + " minutes per hour and there are people born on " + BIRTHYEAR);
    }
}
