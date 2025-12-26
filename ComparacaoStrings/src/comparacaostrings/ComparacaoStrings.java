/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package comparacaostrings;

/**
 *
 * @author HP-ELITEBOOK
 */
public class ComparacaoStrings {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        String nome1 = "Veizon";
        String nome2 = "Veizon";
        String nome3 = new String ("Veizon");
        String resultado = (nome1.equals(nome3))?"Igual":"Diferente";
        System.out.println(resultado);
    }
    
}
