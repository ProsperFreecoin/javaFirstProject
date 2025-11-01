/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package gestion_notes;


import java.util.Scanner;
public class Gestion_notes {

    public static void main(String[] args) {
        Scanner SC = new Scanner(System.in);
        System.out.print("Veuillez renseigner le nombre de notes\n");
        int nbreNotes = SC.nextInt();//Déclaration d'une var qui va stocker ce que l'user va entrer
        int[] notes = new int[nbreNotes];//Déclaration d'une var(tableau) et assignation du nombre de case que l'user avait entré
        String[] noms = new String[nbreNotes];
        /*int max = 0;noms[i] = SC.nextLine();
        int min = 0;*/
        
        for(int i=0; i< nbreNotes; i++){
           System.out.println("Entrez les noms des etudiants  " + (i+1) +":");
           noms[i] = SC.next();//Récuperation des noms  des etudiants
        }
        
        for(int i=0; i< nbreNotes; i++){
           System.out.println("\nEntrez la note de l'etudiant  " + noms[i] +":");
           notes[i] = SC.nextInt();//Récuperation des notes des etudiants
        }
        
        System.out.println("Voici vos etudiants ainsi que leur note :");
        for(int i=0; i< nbreNotes; i++){
            System.out.println(noms[i] + " à une note de : " + notes[i]);
        }
        SC.close();
        /*
        if( max< notes[i]){
            System.out.println("le max est : "+ max);
        }*/
    }
    
}
