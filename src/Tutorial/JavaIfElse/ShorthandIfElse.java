package Tutorial.JavaIfElse;

public class ShorthandIfElse {
    public static void main(String[] args){
        //Shorthand if else (Ternary Operator)
        //variable = (condition) ? expressionTrue :  expressionFalse;
        int num = 10;
        String result = (num < 18) ? "Below 18" : "Above 18";
        System.out.println(result);
        System.out.println((num > 9) ? "Above 9" : "Below 9");
        //Nested Ternary Operator
        System.out.println((num < 5) ? "Below 5"
                : (num == 10) ? "Num is 10 "
                : "What is num?");
        System.out.print((num % 2 == 0) ? "Num is even" : "Num is odd");
    }
}
