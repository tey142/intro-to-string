import java.util.Scanner;
public class stringfun{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        //take user input
        System.out.println("enter the string of your choice: ");
        String s=sc.nextLine();
        //print origional string
        System.out.println("origional string: "+s);
        //create reversed string
        //tostring converts back into sting
        String reverse=new StringBuilder(s).reverse().toString();
        //print reversed string
        System.out.println("reversed string: "+reverse);
        //print condensed string
        System.out.println("concentrated string: "+s+"("+reverse+")");
    }
}