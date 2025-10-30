package proxy;

import java.util.*;
import proxy.SongData;

public class ProxyDriver {

    public static void main(String[] args) {
        List<SongData> songs = Arrays.asList(
                new SongData(1, "Years On", "Novo Armor", "Album Y", 210),
                new SongData(2, "Birdcage", "Novo Armor", "Album Y", 180),
                new SongData(3, "A Way Back Home", "CHPTRS", "Album X", 200),
                new SongData(4, "You Will Find Me", "CHPTRS", "Album X", 240),
                new SongData(5, "Monty", "Novo Armor", "Album Y", 150),
                new SongData(6, "Bettery Days", "Dermot Kennedy", "Album V", 300),
                new SongData(7, "Outnumbered", "Dermot Kennedy", "Album V", 220),
                new SongData(8, "Two", "Sleeping At Last", "Album Z", 260),
                new SongData(9, "Saturn", "Sleeping At Last", "Album Z", 230)
        );

        SongService proxy = new RemoteMusicService(songs);
        SongService cached = new CacheMusicServiceProxy(proxy);

        long time;

        // ID Lookup
        System.err.println("\nID Lookup:");
        time = System.currentTimeMillis();
        System.out.println("Search ID 8: " + proxy.searchByID(8));
        System.out.println("Time taken: " + (System.currentTimeMillis() - time) + " ms");

        cached.searchByID(8);
        time = System.currentTimeMillis();
        System.out.println("Search ID 8: " + cached.searchByID(8));
        System.out.println("Time taken (cache): " + (System.currentTimeMillis() - time + " ms"));

        // Title Lookup
        System.err.println("\nTitle Lookup:");
        time = System.currentTimeMillis();
        System.out.println("Search Title 'Monty': " + proxy.searchByTitle("Monty"));
        System.out.println("Time taken: " + (System.currentTimeMillis() - time) + " ms");

        cached.searchByTitle("Monty");
        time = System.currentTimeMillis();
        System.out.println("Search Title 'Monty': " + cached.searchByTitle("Monty"));
        System.out.println("Time taken (cache): " + (System.currentTimeMillis() - time + " ms"));

        // Artist Lookup
        System.err.println("\nArtist Lookup:");
        time = System.currentTimeMillis();
        System.out.println("Search Artist 'Dermot Kennedy': " + proxy.searchByArtist("Dermot Kennedy"));
        System.out.println("Time taken: " + (System.currentTimeMillis() - time) + " ms");

        cached.searchByArtist("Dermot Kennedy");
        time = System.currentTimeMillis();
        System.out.println("Search Artist 'Dermot Kennedy': " + cached.searchByArtist("Dermot Kennedy"));
        System.out.println("Time taken (cache): " + (System.currentTimeMillis() - time + " ms"));

        // Album Lookup
        System.err.println("\nAlbum Lookup:");
        time = System.currentTimeMillis();
        System.out.println("Search Album 'Album X': " + proxy.searchByAlbum("Album X"));
        System.out.println("Time taken: " + (System.currentTimeMillis() - time) + " ms");

        cached.searchByAlbum("Album X");
        time = System.currentTimeMillis();
        System.out.println("Search Album 'Album X': " + cached.searchByAlbum("Album X"));
        System.out.println("Time taken (cache): " + (System.currentTimeMillis() - time + " ms"));

    }
}