package flyweight;

import java.io.*;
import java.util.*;

public class Document {
    private final List<Character> characters = new ArrayList<>();

    public void addCharacter(char symbol, CharacterProperty property){
        characters.add(new Character(symbol, property));
    }

    public void displayDocument() {
        for (Character character : characters) {
            character.display();
        }
    }   

    public void save (String filename) {
        try(BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            for (Character character : characters) {
                writer.write(character.getSymbol() + "," +
                            character.getProperty().getFont() + "," +
                            character.getProperty().getColor() + "," +
                            character.getProperty().getSize());
                writer.newLine();
            }
            System.out.println("Document saved to " + filename);
        } catch (IOException e) {
            System.err.println("Error saving document: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void load(String filename) {
        characters.clear();
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 4) {
                    char symbol = parts[0].charAt(0);
                    String font = parts[1];
                    String color = parts[2];
                    int size = Integer.parseInt(parts[3]);
                    
                    CharacterProperty property = CharacterPropertyFactory.getCharacterProperty(font, color, size);
                    addCharacter(symbol, property);
                }
            }
            System.out.println("Document loaded from " + filename);
        } catch (IOException e) {
            System.err.println("Error loading document: " + e.getMessage());
            e.printStackTrace();
        }
    }
}