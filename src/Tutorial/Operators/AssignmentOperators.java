package Tutorial.Operators;

public class AssignmentOperators {
    public static void main(String[] args){
        int x = 5;
        System.out.println(x);
        x += 3;
        System.out.println(x);
        x = 5;
        x -= 3;
        System.out.println(x);
        x = 5;
        x *= 3;
        System.out.println(x);
        x = 5;
        x /= 3;
        System.out.println(x);
        x = 5;
        x %= 3;
        System.out.println(x);
        x = 5;
        x &= 3;
        //5 in binary: 0101
        //3 in binary: 0011
        //5 & 3: 0001 (which is 1 in decimal)
        System.out.println(x);
        x = 5;
        x |= 3;
        //5 in binary: 0101
        //3 in binary: 0011
        //5 | 3: 0111 (which is 7 in decimal)
        System.out.println(x);
        x = 5;
        x ^= 3;
        //5 in binary: 0101
        //3 in binary: 0011
        //5 ^ 3: 0110 (which is 6 in decimal)
        System.out.println(x);
        x = 5;
        x >>= 3;
        //5 in binary: 0000 0101
        //Shifted right by 3: 0000 0000 (the bits fall off the right edge, resulting in 0)
        System.out.println(x);
        x = 5;
        x <<= 3;
        //5 in binary: 0000 0101
        //Shifted left by 3: 0010 1000 (which is 32 + 8 = 40 in decimal)
        System.out.println(x);
    }
}
