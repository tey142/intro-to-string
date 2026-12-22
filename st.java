import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;
public class st{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        List<String> s=new ArrayList<>();
        System.out.println("enter the number of characters you would like in your string: ");
        int amount=sc.nextInt();
        System.out.println("enter the characters: ");
        sc.nextLine();
        for(int i=1; i<=amount; i++){
            s.add(sc.nextLine());
        }
        String word=String.join("",s);
        System.out.println("created word: "+word);
        String reversed=new StringBuilder(word).reverse().toString();
        System.out.println("reversed word: "+reversed);
        int w1;
        int w2;
        if(amount%2==1){
            w1=(amount+1)/2;
            w2=amount-w1;
        }
        else{
            w1=amount/2;
            w2=amount-w1;
        }
        List<String> word1=new ArrayList<>();
        List<String> word2=new ArrayList<>();
        for(int a=0; a<w1; a++){
            String temp=s.get(a);
            word1.add(temp);
        }
        for(int b=w1; b<amount; b++){
            String temp=s.get(b);
            word2.add(temp);
        }
        String wordone=String.join("", word2);
        String wordtwo=String.join("", word1);
        System.out.println("segmented words: ");
        System.out.println(wordone);
        System.out.println(wordtwo);
    }
}