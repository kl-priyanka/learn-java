public class Testing{

    public static void add(int a, int b){
        int c = a+b;
        System.out.println(c);
    }
    public static void main(String[] args){
        //c = add(5,3); //is an error because void doesn't return anything.
        add(5,3);
    }
}