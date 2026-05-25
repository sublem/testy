package music;

import database.DatabaseConnection;

import javax.xml.crypto.Data;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;

public class Song {
    private String title;
    private String artist;
    private int duration;
    private int streams = 0;

    public Song(String title, String artist, int duration) {
        this.title = title;
        this.artist = artist;
        this.duration = duration;
    }

    public String getTitle() {
        return title;
    }

    public String getArtist() {
        return artist;
    }

    public int getDuration() {
        return duration;
    }

    public static class Persistence
    {
        public static Optional<Song> read (int id) throws SQLException
        {
            String sql = "SELECT title, artist, length FROM songs WHERE id = ?";
            PreparedStatement statement = DatabaseConnection.getConnection().prepareStatement(sql);
            statement.setInt(1,id);

            ResultSet result = statement.getResultSet();
            if (result.next())
            {
                Song song = new Song (result.getString("title"),result.getString("artist"),result.getInt("length"));
                return Optional.of(Song);
            }
            return
        }
    }
}
