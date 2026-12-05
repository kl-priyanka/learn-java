import java.util.Scanner;
public class Main{
    public static int countVowels(String s){
        s = s.toLowerCase();
        int count=0;
        if(s.isEmpty())
            return count;
        for(int i=0;i<s.length();i++){
            if((s.charAt(i)=='a')||(s.charAt(i)=='e')||(s.charAt(i)=='i')||(s.charAt(i)=='o')||(s.charAt(i)=='u')){
            //if ("aeiou".indexOf(s.charAt(i)) != -1){
                count++;
            }
        }
        return count;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        System.out.println(countVowels(s));
        sc.close();
    }
}