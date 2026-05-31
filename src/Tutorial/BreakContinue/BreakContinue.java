package Tutorial.BreakContinue;

public class BreakContinue {
    public static void main(String[] args){
        System.out.println("Break example:");
        for (int i=0;i<10;i++){
            if (i==4){
                break;
            }
            System.out.println(i);
        }
        System.out.println("Continue example:");
        for (int i=0;i<10;i++){
            if (i==4){
                continue;
            }
            System.out.println(i);
        }
        System.out.println("Combine break and continue example:");
        for (int i=0;i<6;i++){
            if (i==2){
                continue;
            }
            if (i==4){
                break;
            }
            System.out.println(i);
        }
        System.out.println("Break in while loop example:");
        int i = 0;
        while (i<10){
            System.out.println(i);
            i++;
            if(i==4){
                break;
            }
        }
        System.out.println("Continue in while loop example:");
        i = 0;
        while (i<10){
            if(i==4){
                i++;
                continue;
            }
            System.out.println(i);
            i++;
        }
        System.out.println("Real-Life example:");
        int[] numbers = {3,-1,7,0,9};
        for (int n : numbers){
            if (n<0){
                continue; //skip -ve number
            }
            if (n==0){
                break; //stop loop when found '0'
            }
            System.out.println(n);
        }
    }
}
