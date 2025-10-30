package proxy;

import java.util.*;
import java.util.stream.Collectors;

public class RemoteMusicService implements SongService {
    private final Map<Integer, SongData> songDataBase = new HashMap<>();

    public RemoteMusicService(List<SongData> seed){
        for (SongData song: seed){
            songDataBase.put(song.getSongID(), song);
        }
    }

    private void serverDelay(){
        try {
            Thread.sleep(1000); 
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    @Override
    public SongData searchByID(Integer songID){
        serverDelay();
        return songDataBase.get(songID);
    }

    @Override
    public List<SongData> searchByTitle(String title){
        serverDelay();
        return songDataBase.values().stream()
                .filter(song -> song.getTitle().equalsIgnoreCase(title))
                .collect(Collectors.toList());
    }

    @Override
    public List<SongData> searchByArtist(String artist){
        serverDelay();
        return songDataBase.values().stream()
                .filter(song -> song.getArtist().equalsIgnoreCase(artist))
                .collect(Collectors.toList());
    }

    @Override
    public List<SongData> searchByAlbum(String album){
        serverDelay();
        return songDataBase.values().stream()
                .filter(song -> song.getAlbum().equalsIgnoreCase(album))
                .collect(Collectors.toList());
    }
}