package org.applyuni;

import java.io.*;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class FileManager {
    private final String CHEMIN_VERS_FILE = "/home/yaroslav/";
    private final String FILE_NAME = "fr_redis.txt";
    private final LocalDateTime dat = LocalDateTime.now().withNano(0);
    public void ajouterAuFin(String titre){
        try(BufferedWriter bw = new BufferedWriter(new FileWriter(CHEMIN_VERS_FILE+FILE_NAME, true))){
            bw.write(dat+" "+titre);
            bw.newLine();
        }catch(IOException ex){
            System.out.println(ex.getMessage());
        }
    }
    public List<String> lireFile(){
        String ligne;
        List<String> commandes = new ArrayList<>();
        try(BufferedReader br = new BufferedReader(new FileReader(CHEMIN_VERS_FILE+FILE_NAME))){
            while((ligne=br.readLine())!=null){
                commandes.add(ligne);
            }
        }catch (IOException ex){
            System.out.println(ex.getMessage());
        }
        return commandes;
    }
    public void viderFile(){
        try(BufferedWriter bf = new BufferedWriter(new FileWriter(CHEMIN_VERS_FILE+FILE_NAME))){}
        catch (IOException ex){System.out.println(ex.getMessage());}
    }
}
