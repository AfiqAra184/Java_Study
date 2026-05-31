package Tutorial.JavaArrays;

public class LoopThruArray {
    public static void main(String[] args){

        //Loop Through an Array
        String[] cars = {"BMW", "Perodua", "BYD"};
        for (int i=0;i<cars.length;i++){
            System.out.println(cars[i]);
        }

        //Calculate the Sum of Elements
        int[] num = {1,5,10,25};
        int sum = 0;
        for (int i=0;i<num.length;i++){
            sum+=num[i];
        }
        System.out.println("The sum is: " + sum);

        //Loop Through an Array with For-Each
        for (String car : cars){
            System.out.println(car);
        }
        sum = 0;
        for (int nums : num){
            sum+=nums;
        }
        System.out.println("The sum is: " + sum);

        //Use regular for loop if you need both the position (index) of each element and its value
        String[] seats = {"Jenny", "Liam", "Angie", "Bo"};
        for (int i=0;i<seats.length;i++){
            System.out.println("Seat number " + i + " is taken by " + seats[i]);
        }
    }
}
