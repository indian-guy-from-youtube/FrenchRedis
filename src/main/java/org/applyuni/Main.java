package org.applyuni;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        FileManager fm = new FileManager();
        Scanner scan = new Scanner(System.in);
        Diviser div = new Diviser();
        System.out.println("Salut! Bienvenue dans le REDIS FRANCAISE! C'est ma propre base de données comme Redis.");
        for(String commande : fm.lireFile()){
            div.trouverCommande(commande, false);
        }
        while (true) {
            System.out.print(">> ");
            String ligne = scan.nextLine();

            if (ligne.equalsIgnoreCase("QUITTER")) {
                System.out.println("<< Au revoir!");
                break;
            }
            try {
                String reponse = div.trouverCommande(ligne, true);
                System.out.println("<< " + reponse);
            } catch (IllegalArgumentException e) {
                System.out.println("<< " + e.getMessage());
            } catch (RuntimeException e){
                System.out.println("<< " + e.getMessage());
            }
        }
    }
}