package flyweight;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.io.TempDir.*;
import static org.junit.jupiter.api.Assertions.*;

import java.io.*;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.Set;

import org.junit.jupiter.api.io.TempDir;

public class FlyweightTest {

    private static int distinctStylesInFile(File file) throws Exception{
        Set<String> styles = new HashSet<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(file))){
            for (String line; (line = reader.readLine()) != null; ){
                if (line.isBlank()) continue;
                String[] p = line.split(",");
                if (p.length == 4) styles.add(p[1] + " - " + p[2] + " - " + p[3]);
            }
        }
        return styles.size();
    }

    // Check: Same key for same instance 
    @Test
    void shareSameFlyweight(){
        var a = CharacterPropertyFactory.getCharacterProperty("Arial","Red",14);
        var b = CharacterPropertyFactory.getCharacterProperty("Arial","Red",14);
        assertSame(a,b);
    }

    // Check: Different key for different instance
    @Test
    void differentKeysFlyweight() {
        var a = CharacterPropertyFactory.getCharacterProperty("Arial","Red",12);
        var b = CharacterPropertyFactory.getCharacterProperty("Calibri","Blue",14);
        assertNotSame(a, b, "Different properties should return different flyweight instances");
    }

    //Check: Loading doesnt overwhelm cache
    @Test
    void loadDoesntOverwhelmCache(@TempDir Path tmp) throws Exception{
        var p1 = CharacterPropertyFactory.getCharacterProperty("Arial","Red",12);
        Document doc = new Document();
        for (char ch: "HelloFlyweight".toCharArray())
            doc.addCharacter(ch, p1);
        
        File file = tmp.resolve("doc.csv").toFile();
        doc.save(file.getAbsolutePath());
        assertTrue(file.exists());

        int beforeLoadCacheSize = CharacterPropertyFactory.cacheSize();

        Document doc2 = new Document();
        doc2.load(file.getAbsolutePath());

        int afterLoadCacheSize = CharacterPropertyFactory.cacheSize();
        assertEquals(beforeLoadCacheSize, afterLoadCacheSize, "Loading document should not increase flyweight cache size");
    }

    // CCheck: Save to CSV creates correct number of lines
    @Test
    void saveCreateCsv(@TempDir Path tmp) throws Exception{
        var p1 = CharacterPropertyFactory.getCharacterProperty("Arial","Red",12);
        Document doc = new Document();
        for (char ch: "Hi!".toCharArray())
            doc.addCharacter(ch, p1);
        
        File file = tmp.resolve("doc.csv").toFile();
        doc.save(file.getAbsolutePath());
        assertTrue(file.exists());

        try (BufferedReader reader = new BufferedReader(new FileReader(file))){
            assertEquals(3, reader.lines().count(), "File should contain 3 lines for 3 characters");
        }
    }

    //Check: Load does not throw on valid file
    void loadValidFile(@TempDir Path tmp){
        assertDoesNotThrow(() -> {
            var p1 = CharacterPropertyFactory.getCharacterProperty("Arial","Red",12);
            Document doc = new Document();
            for (char ch: "Test".toCharArray())
                doc.addCharacter(ch, p1);
            File file = tmp.resolve("valid_doc.csv").toFile();
            doc.save(file.getAbsolutePath());

            Document doc2 = new Document();
            doc2.load(file.getAbsolutePath());
        });
    }

    // Check: Main Flyweight check 
    @Test
    void saveAndLoadHelloWorldCS5800() {
        Document doc = new Document();
        var p1 = CharacterPropertyFactory.getCharacterProperty("Arial","Red",12);
        var p2 = CharacterPropertyFactory.getCharacterProperty("Calibri","Blue",14);
        var p3 = CharacterPropertyFactory.getCharacterProperty("Verdana","Black",16);
        var p4 = CharacterPropertyFactory.getCharacterProperty("Arial","Blue",14);

        String text = "HelloWorldCS5800";
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (i < 4)       doc.addCharacter(ch, p1);
            else if (i < 8)  doc.addCharacter(ch, p2);
            else if (i < 12) doc.addCharacter(ch, p3);
            else             doc.addCharacter(ch, p4);
        }

        String file = "test_doc.txt";
        doc.save(file);
        assertTrue(new File(file).exists(), "Document file should be created");

        Document loaded = new Document();
        loaded.load(file);
        assertTrue(CharacterPropertyFactory.cacheSize() >= 4);
        new File(file).delete();
    }
}
