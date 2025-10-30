package flyweight;

public class FlyweightDriver {
    public static void main(String[] args) {
        Document document = new Document();

        CharacterProperty prop1 = CharacterPropertyFactory.getCharacterProperty("Arial", "Red", 12);
        CharacterProperty prop2 = CharacterPropertyFactory.getCharacterProperty("Calibri", "Blue", 14);
        CharacterProperty prop3 = CharacterPropertyFactory.getCharacterProperty("Verdana", "Black", 16);
        CharacterProperty prop4 = CharacterPropertyFactory.getCharacterProperty("Times New Roman", "Blue", 14);

        String text = "Flyweight Pattern Example";

        for (int i = 0; i< text.length(); i++) {
            if ( i< 5) {
                document.addCharacter(text.charAt(i), prop1);
            } else if (i < 10) {
                document.addCharacter(text.charAt(i), prop2);
            } else if (i < 15) {
                document.addCharacter(text.charAt(i), prop3);
            } else{
                document.addCharacter(text.charAt(i), prop4);
            }
        }

        System.out.println("Displaying Document:");
        document.displayDocument();

        document.save("document.txt");

        System.out.println("\nLoading Document from file:");
        Document loadedDocument = new Document();
        loadedDocument.load("document.txt");
        loadedDocument.displayDocument();

        System.out.println();
        CharacterPropertyFactory.showCacheStatus();
    }
}