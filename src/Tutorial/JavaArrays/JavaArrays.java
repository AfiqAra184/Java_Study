package Tutorial.JavaArrays;

public class JavaArrays {
    public static void main(String[] args){
        String[] cars = {"Volvo", "Ford", "BMW"};
        int[] num = {10,20,30,40};

        System.out.println(cars[0]);
        cars[0] = "Avanza";
        System.out.println(cars[0]);
        System.out.println(num.length);

        String[] food = new String[4];

        food[0] = "KFC";
        food[1] = "McD";
        food[2] = "MarryBrown";
        food[3] = "Burger King";

        String[] drink = new String[] {"F&N", "RedBull", "Monster Hunter"};

        System.out.println(food[0]);
        System.out.println(drink[1]);
    }
}
