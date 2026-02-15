import java.util.Scanner;

public class PatternNumberOne {
//            *
//           ***
//          *****
//         *******
//        *********
//     Code to make this pattern

    static int n;

    public static void main(String[] args) {
        //Taking input for the number of lines.
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        PatternNumberOne ob = new PatternNumberOne();
        ob.printPattern(n);
    }

    private void printPattern(int n) {
        for(int i =0; i<n; i++){
            for(int j =5-i-1; j>=0; j--){
                System.out.print(" ");
            }
            for(int k = 0; k<i*2+1; k++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
