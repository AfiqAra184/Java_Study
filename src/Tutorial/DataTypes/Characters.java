package Tutorial.DataTypes;

public class Characters {
    public static void main(String[] args){
        char myGrade = 'B';
        System.out.println(myGrade);

        //Using ASCII values
        char myVar1 = 65, myVar2 = 66, myVar3 = 67;
        System.out.println(myVar1 + " " + myVar2 +  " " + myVar3);

        String greeting = "Hello World";
        System.out.println(greeting);

        /*
        The String type is so much used and integrated in Java, that
        some call it "the special ninth type".

        A String in Java is actually a non-primitive data type, because
        it refers to an object. The String object has methods that are
        used to perform certain operations on strings. Don't worry if
        you don't understand the term "object" just yet. We will learn
        more about strings and objects in a later chapter.
        */
    }
}
