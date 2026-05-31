package Tutorial.Booleans;

public class JavaBooleans {
    public static void main(String[] args){
        boolean isJavaFun = true, isFishyTasty = false, isGreater = 10 > 9;
        System.out.println(isJavaFun);
        System.out.println(isFishyTasty);
        System.out.println(isJavaFun + " " + isFishyTasty);
        //The moment you use the + operator with a String literal (" "), Java triggers string concatenation

        System.out.println(10 > 9);
        System.out.println(10 == 11);
        System.out.println(isGreater);
    }
}
