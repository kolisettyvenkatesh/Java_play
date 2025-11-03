package lib.StarterPack.Switches;

public class Whileloop2 {
    public static void main(String[] args) {
        System.out.println(sumDigits(9));
    }
    public static int sumDigits(int number){
        int sum=0;

        if (number>0)
        {
            while(number!=0){
                sum+=number%10;
                number=number/10;
            }

        }
        return sum;
    }
}
