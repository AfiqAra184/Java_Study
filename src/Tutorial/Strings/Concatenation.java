package Tutorial.Strings;

public class Concatenation {
    public static void main(String[] args){
        String fName = "John", lName = "Doe",
                a = "Java ", b = "is ", c = "fun!",
                result = a.concat(b).concat(c);
        int age = 25;
        System.out.println(fName + " " + lName);
        System.out.println(fName + " is " + age + " years old");
        System.out.println(fName.concat(lName));
        System.out.println(result);
    }
}
