package weekendprogram;
import java.util.Scanner;

public class stringvowels {
    public static void main(String[] args) {

        Scanner p = new Scanner(System.in);
        String s = p.nextLine();
        int count = 0;

        String words[] = s.split(" ");

        for(int i=0; i<words.length; i++) {

            char ch = words[i].charAt(0);

            if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'||
               ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U') {

                count++;
            }
        }

        System.out.print(count);
    }
}