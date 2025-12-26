/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package mediaaluno;

import java.util.Scanner;

/**
 *
 * @author HP-ELITEBOOK
 */
public class MediaAluno {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nome do aluno: ");
        String nome = scanner.nextLine();
        System.out.print("Insira a nota da ACS1: ");
        float acs1 = scanner.nextFloat();
        System.out.print("Insira a nota da ACS2: ");
        float acs2 = scanner.nextFloat();
        float media = (acs1 + acs2)/2;
        if(media>=10){
            System.out.println("Estimado aluno " + nome + ", a sua media e de " + media + ". Parabens!");
        }
        else{
            System.out.println("Caro aluno " + nome + ", a sua media e de " + media + ". Voce reprovou");
        }
    }
    
}
