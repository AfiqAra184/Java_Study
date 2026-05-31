package Tutorial.JavaForLoop;

public class ForEachLoop {
    public static void main(String[] args){
        String[] cars = {"Volvo", "BMW", "Ford"};
        for (String car : cars){
            System.out.println(car);
        }
        int[] numbers = {10,20,30,40};
        for (int num : numbers){
            System.out.println(num);
        }
    }
}
