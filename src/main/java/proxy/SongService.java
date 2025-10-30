package proxy;

import java.util.*;

public interface SongService {
    SongData searchByID(Integer songID);
    List<SongData> searchByArtist(String artist);
    List<SongData> searchByTitle(String title);
    List<SongData> searchByAlbum(String album);
}