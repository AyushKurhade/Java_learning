import java.util.Scanner;

public class _13_incrementOfnumber {
    
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in); 
            int num = sc.nextInt(); 
            sc.nextLine();    // 1234
            String result = "";


            while(num!= 0){
                int last = num % 10;   //  4 
                int increment = (last + 1) % 10 ;
                result = result+ increment;
                num = num / 10;

            }
            StringBuilder sb = new StringBuilder(result);
            sb.reverse();
            String output = new String(sb);
            int revnum = Integer.parseInt(output);
            System.err.println(revnum);

    }
}
