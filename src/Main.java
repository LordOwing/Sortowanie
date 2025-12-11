import java.util.Random;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void  sortujRosnaco(int[] tab){
        int temp;
        for (int i = 0; i < tab.length-1; i++) {
            for (int j = 0; j < tab.length-i-1; j++) {
                if(tab[j] > tab[j+1]){
                    temp = tab[j];
                    tab[j] = tab[j+1];
                    tab[j+1] = temp;
                }
            }
        }
    }
    public static void  sortujMalejaco(int[] tab){
        int temp;
        for (int i = 0; i < tab.length-1; i++) {
            for (int j = 0; j < tab.length-i-1; j++) {
                if(tab[j] < tab[j+1]){
                    temp = tab[j];
                    tab[j] = tab[j+1];
                    tab[j+1] = temp;
                }
            }
        }
    }
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        Random r = new Random();
        int n;
        System.out.println("Podaj wielkość tablicy");
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        int[] tab = new int[n];
        for (int i = 0; i < n; i++) {
            tab[i] = r.nextInt(-25, 25);
            System.out.println(tab[i]);
        }

        sortujRosnaco(tab);
        System.out.println("Rosnąco: ");
        for (int i = 0; i < n; i++) {

            System.out.println(tab[i]);
        }
        System.out.println("Malejąco: ");
        sortujMalejaco(tab);
        for (int i = 0; i < n; i++) {

            System.out.println(tab[i]);
        }


    }
}