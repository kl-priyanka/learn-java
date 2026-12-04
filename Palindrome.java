import java.util.Scanner;
public class Palindrome {
    public static void main(String[] args){
        String s;
        int count=0;
        Scanner sc = new Scanner(System.in);
        s = sc.nextLine();
        s = s.toLowerCase();
        s = s.replaceAll("\\s","");
        for(int i=1; i<=s.length()/2; i++){
            if(s.charAt(i-1)==s.charAt(s.length()-i)){
                count++;
            }
        }
        if (count==s.length()/2)
            System.out.println("Palindrome");
        else
            System.out.println("Not a Palindrome");
        sc.close();
    }
}
