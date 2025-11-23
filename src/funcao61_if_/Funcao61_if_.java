
package funcao61_if_;

import java.util.Scanner;

/* Esse é um exercicio que mostra qual dos dois numeros inteiros inseridos é maior
 * @author Josue_Geek
 */
public class Funcao61_if_ {

    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int higher = max(a, b);
        showResult(higher);
        sc.close();
     }
    public static int max(int x, int y){
        int aux;
        if (x > y){
            aux = x;
        }
        else{
            aux = y;
    }
        return aux;
    }
    public static void showResult(int value){
        System.out.println(value + " Higher");
    }
}
