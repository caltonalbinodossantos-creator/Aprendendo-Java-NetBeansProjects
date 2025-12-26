/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package operadoresaritmeticos;

/**
 *
 * @author HP-ELITEBOOK
 */
public class OperadoresAritmeticos {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        /*int n1 = 3;
        int n2 = 5;
        float m = (n1 + n2)/2;
        System.out.println("A media e igual a " + m);*/
        
        /*int numero = 5;
        numero++;
        System.out.println(numero);*/
        
        /*int x = 4;
        x+= 2;
        System.out.println(x);*/
        
        //Arredondamentos
        /*float valor = 8.5f;
        int ar = (int) Math.round(valor);
        System.out.println(ar);*/
        
        //Gerador de numeros aleatorios
        double aleatorio = Math.random();
        int n = (int) (1 + aleatorio * (11-1));
        System.out.println(n);
    }
    
}
