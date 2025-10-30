package proxy;

import java.util.*;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class ProxyTest{
    private List<SongData> sampleSongs;
    private SongService remote;
    private SongService proxy;

    @BeforeEach
    public void setUp(){
        sampleSongs = Arrays.asList(
                new SongData(1, "SongA", "Artist1", "AlbumX", 210),
                new SongData(2, "SongB", "Artist2", "AlbumY", 180),
                new SongData(3, "SongC", "Artist1", "AlbumZ", 200),
                new SongData(4, "SongD", "Artist3", "AlbumX", 240)
        );
        remote = new RemoteMusicService(sampleSongs);
        proxy = new CacheMusicServiceProxy(remote);
    }

    @Test
    public void testSearchByID_Caching(){
        long startTime = System.currentTimeMillis();
        SongData firstCall = proxy.searchByID(1);
        long firstDuration = System.currentTimeMillis() - startTime;

        startTime = System.currentTimeMillis();
        SongData secondCall = proxy.searchByID(1);
        long secondDuration = System.currentTimeMillis() - startTime;
        assertEquals(firstCall, secondCall);
        assertTrue(secondDuration < firstDuration, "Second call should be faster due to caching");
    }

    @Test
    public void testSearchByArtist_Caching(){
        long startTime = System.currentTimeMillis();
        List<SongData> firstCall = proxy.searchByArtist("Artist1");
        long firstDuration = System.currentTimeMillis() - startTime;

        startTime = System.currentTimeMillis();
        List<SongData> secondCall = proxy.searchByArtist("Artist1");
        long secondDuration = System.currentTimeMillis() - startTime;
        assertEquals(firstCall, secondCall);
        assertTrue(secondDuration < firstDuration, "Second call should be faster due to caching");
    }   

    @Test
    public void testSearchByTitle_Caching(){
        long startTime = System.currentTimeMillis();
        List<SongData> firstCall = proxy.searchByTitle("SongB");
        long firstDuration = System.currentTimeMillis() - startTime;

        startTime = System.currentTimeMillis();
        List<SongData> secondCall = proxy.searchByTitle("SongB");
        long secondDuration = System.currentTimeMillis() - startTime;
        assertEquals(firstCall, secondCall);
        assertTrue(secondDuration < firstDuration, "Second call should be faster due to caching");
    }

    @Test
    public void testSearchByAlbum_Caching(){
        long startTime = System.currentTimeMillis();
        List<SongData> firstCall = proxy.searchByAlbum("AlbumX");
        long firstDuration = System.currentTimeMillis() - startTime;

        startTime = System.currentTimeMillis();
        List<SongData> secondCall = proxy.searchByAlbum("AlbumX");
        long secondDuration = System.currentTimeMillis() - startTime;
        assertEquals(firstCall, secondCall);
        assertTrue(secondDuration < firstDuration, "Second call should be faster due to caching");
    }   

    @Test
    public void testCacheReducesTimeAfterFirstCall(){
        // Test ID caching
        long startTime = System.currentTimeMillis();
        proxy.searchByID(2);
        long firstDuration = System.currentTimeMillis() - startTime;

        startTime = System.currentTimeMillis();
        proxy.searchByID(2);
        long secondDuration = System.currentTimeMillis() - startTime;

        assertTrue(secondDuration < firstDuration, "ID caching did not reduce time on second call");
    }
}