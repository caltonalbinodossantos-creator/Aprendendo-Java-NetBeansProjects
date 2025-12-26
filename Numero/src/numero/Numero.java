/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package numero;

import java.util.Scanner;

/**
 *
 * @author HP-ELITEBOOK
 */
public class Numero {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int n, s=0;
        String resp = "";
        Scanner teclado = new Scanner(System.in);
        do{
            System.out.print("Digite um numero: ");
            n = teclado.nextInt();
            s+= n; //s = s+n;
            System.out.print("Voce quer continuar? [S/N] ");
            resp=teclado.next();
        } while (resp.equals("S"));
        System.out.println("A soma de todos os valores e " + s);
    }
    
}
