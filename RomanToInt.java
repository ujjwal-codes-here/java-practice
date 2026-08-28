import java.util.Scanner;
public class RomanToInt {
    public static void main(String args[])
    {
        int number;
        String str;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Roman number: ");
        str = sc.next();

        RomanToInt ob = new RomanToInt();
        number = ob.romanToInt(str);

        System.out.println("Entered number is = "+number+" in Integers.");
    }
    public int romanToInt(String s) {
        int num=0;
        int n= s.length();

        for(int i=n-1; i>=0; i--){

            switch (s.charAt(i)) {
                case 'I':
                num += 1;
                break;

                case 'V':
                if(i==0)
                num += 5;
                else if(s.charAt(i-1) == 'I')
                {
                num += 4;
                i--;}
                else
                num += 5;
                break;

                case 'X':
                if(i==0)
                num+=10;
                else if(s.charAt(i-1) == 'I')
                {
                num += 9;
                i--;}
                else
                num += 10;
                break;

                case 'L':
                if(i==0)
                num += 50;
                else if(s.charAt(i-1) == 'X')
                {
                num += 40;
                i--;}
                else
                num += 50;
                break;

                case 'C':
                if(i==0)
                num += 100;
                else if(s.charAt(i-1) == 'X')
                {
                num += 90;
                i--;}
                else
                num += 100;
                break;

                case 'D':
                if(i==0)
                num+=500;
                else if(s.charAt(i-1) == 'C')
                {
                num += 400;
                i--;}
                else
                num += 500;
                break;

                case 'M':
                if(i==0)
                num+=1000;
                else if(s.charAt(i-1) == 'C')
                {
                num += 900;
                i--;}
                else
                num += 1000;
                break;
            }
        }
        return num;
    }
}
