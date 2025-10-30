package flyweight;

import java.util.*;

public class CharacterPropertyFactory {
    private static final Map<String, CharacterProperty> properties = new HashMap<>();

    public static CharacterProperty getCharacterProperty(String font, String color, int size) {
        String key = font + "-" + color + "-" + size;

        if (!properties.containsKey(key)) {
            properties.put(key, new CharacterProperty(font, color, size));
        }

        return properties.get(key);
    }

    public static int cacheSize(){ return properties.size(); }

    public static void showCacheStatus() {
        System.out.println("CharacterProperty Cache Status: " + properties.size());
        properties.values().forEach(System.out::println);
    }
}
