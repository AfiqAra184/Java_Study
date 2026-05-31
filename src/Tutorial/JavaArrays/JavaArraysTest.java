package Tutorial.JavaArrays;

public class JavaArraysTest {
    public static void main(String[] args){
        //Calculate the average of different ages
        int ages[] = {20, 22, 18, 35, 48, 26, 87, 70}, sum = 0;
        for (int age:ages){
            sum+=age;
        }
        System.out.println("Avg is " + (sum/ages.length));

        //Find the lowest age among different ages
        int lowest = ages[0];
        for (int age:ages){
            if (lowest > age)
                lowest = age;
        }
        System.out.println("Lowest age among them: " + lowest);
    }
}
