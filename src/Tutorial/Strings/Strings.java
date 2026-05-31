package Tutorial.Strings;

public class Strings {
    public static void main(String[] args){
        String txt = "ABCDEFGHIJKLMNOPQRSTUVWXYZ", txt2 = "Hello World",
        txt3 = "Please locate where 'locate' occurs!",
        txt4 = "Hello World",
        txt5 = "  Hello World  ";
        System.out.println("the length of the txt string is: " + txt.length());
        System.out.println(txt2.toUpperCase());
        System.out.println(txt2.toLowerCase());
        System.out.println(txt3.indexOf("locate"));
        System.out.println(txt.charAt(12));
        System.out.println(txt.charAt(0));
        System.out.println(txt2.equals(txt4));
        System.out.println(txt3.equals(txt4));
        System.out.println("Before: [" + txt5 + "]");
        System.out.println("After: [" + txt5.trim() + "]");
    }
}
