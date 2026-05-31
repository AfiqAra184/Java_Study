package Tutorial.Strings;

public class SpecialCharacters {
    public static void main(String[] args){
        String txt = "We are the so-called \"Vikings\" from the north",
        txt2 = "It\'s alright", txt3 = "The character \\ is called backlash";
        System.out.println( txt + "\n" + txt2 + "\b");
        System.out.println( "Name:\tJohn\tID:\t123");
        System.out.println(txt3 + "\rDone!");
        System.out.println(txt3 + "\fPage");
    }
}
