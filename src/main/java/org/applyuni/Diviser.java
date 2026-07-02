package org.applyuni;

public class Diviser {
    private String[] parties;
    private final FrenchRedis red = new FrenchRedis();
    private final FileManager fm = new FileManager();
    public String trouverCommande(String ligne, boolean saveToFile){
        if (ligne.isBlank()) {
            return "";
        }
        parties = ligne.trim().split("\\s+");
        parties[0] = parties[0].toUpperCase();
        switch (parties[0]){
            case "DEF":
                if(parties.length==3){
                    red.defenir(parties[1], parties[2]);
                    if (saveToFile) {
                        fm.ajouterAuFin(ligne);
                    }
                    return "DEFINI";
                }
                else{
                    throw new RuntimeException("Ne pas suffisant");
                }
            case "SUP":
                if(parties.length==2){
                    red.supprimer(parties[1]);
                    if (saveToFile) {
                        fm.ajouterAuFin(ligne);
                    }
                    return "SUPPRIME";
                }
                else{
                    throw new RuntimeException("Ne pas suffisant");
                }
            case "OBT":
                if(parties.length==2){
                    if (parties.length == 2) {
                        return red.obtenir(parties[1]);
                    }
                    return red.obtenir(parties[1]);
                }
                else{
                    throw new RuntimeException("Ne pas suffisant");
                }
            case "EX":
                if(parties.length==2){
                    if(red.existe(parties[1])){
                        return "EXISTE";
                    }else{
                        return "N'EXISTE PAS";
                    }
                }
                else{
                    throw new RuntimeException("Ne pas suffisant");
                }
            case "TAILLE":
                if(parties.length==1){
                    return String.valueOf(red.taille());
                }
                else{
                    throw new RuntimeException("Ne pas suffisant");
                }
            case "VID":
                if(parties.length==1){
                    red.vider();
                    fm.viderFile();
                    return "VIDE";
                }
                else{
                    throw new RuntimeException("Ne pas suffisant");
                }
        }
        throw new IllegalArgumentException("Commande inconnue");
    }
}
