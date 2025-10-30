package proxy;

import java.util.*;

public class CacheMusicServiceProxy implements SongService{
    private final SongService musicService;

    private final Map<Integer, SongData> idCache = new HashMap<>();
    private final Map<String, List<SongData>> titleCache = new HashMap<>();
    private final Map<String, List<SongData>> artistCache = new HashMap<>();

    public CacheMusicServiceProxy(SongService musicService){
        this.musicService = musicService;
    }

    @Override
    public SongData searchByID(Integer songID){
        if (idCache.containsKey(songID)){
            return idCache.get(songID);
        }
        SongData resultSong = musicService.searchByID(songID);
        idCache.put(songID, resultSong);
        return resultSong;
    }

    @Override
    public List<SongData> searchByTitle(String title){
        if (titleCache.containsKey(title)){
            return titleCache.get(title);
        }
        List<SongData> resultSongs = musicService.searchByTitle(title);
        titleCache.put(title, resultSongs);
        return resultSongs;
    }

    @Override
    public List<SongData> searchByArtist(String artist){
        if (artistCache.containsKey(artist)){
            return artistCache.get(artist);
        }
        List<SongData> resultSongs = musicService.searchByArtist(artist);
        artistCache.put(artist, resultSongs);
        return resultSongs;
    }

    @Override
    public List<SongData> searchByAlbum(String album){
        if (artistCache.containsKey(album)){
            return artistCache.get(album);
        }
        List<SongData> resultSongs = musicService.searchByAlbum(album);
        artistCache.put(album, resultSongs);
        return resultSongs;
    }
}