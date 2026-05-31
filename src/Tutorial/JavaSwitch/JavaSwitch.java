package Tutorial.JavaSwitch;

public class JavaSwitch {
    public static void main(String[] args){
        int day = 3;
        switch(day) {
            case 1:
                System.out.println("monday");
                break;
            case 2:
                System.out.println("tuesday");
                break;
            case 3:
                System.out.println("wednesday");
            default:
                System.out.println("print also because no break at case 3");
        }
    }
}
