package org.applyuni;

import java.util.HashMap;

public class FrenchRedis {
    private final String fileName = "";
    private final HashMap<String, String> storage = new HashMap<>();
    public void defenir (String key, String value){
        storage.put(key, value);
    }
    public void supprimer (String key){
        storage.remove(key);
    }
    public String obtenir(String key){
        String value = storage.get(key);
        if(value == null) {
            throw new RuntimeException("cle n'existe pas");
        }
        return value;
    }
    public boolean existe(String key){
        return storage.containsKey(key);
    }
    public int taille(){
        return storage.size();
    }
    public void vider(){
        storage.clear();
    }
}
