package music;

import java.util.ArrayList;

public class Playlist extends ArrayList<Song> {
    public Song atSecond(int second) throws IndexOutOfBoundsException
    {
        if (second<1)
            throw new IndexOutOfBoundsException("Ujemny czas");
        int sum=0;
        for (Song song : this)
        {
           sum+= song.getDuration();
           if (sum>second)
               return song;
        }
        throw new IndexOutOfBoundsException("Zbyt dlugi czas");
    }
    public void addSong(String title, String artist, int length)
    {
        this.add(new Song(title,artist,length));
    }
}
