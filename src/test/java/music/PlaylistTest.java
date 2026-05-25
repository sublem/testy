package music;

import org.junit.Test;

import static org.junit.jupiter.api.Assertions.*;

 public class PlaylistTest {
    @Test
    public void testEmptyPlaylist()
    {
        Playlist playlist = new Playlist();
        assertTrue(playlist.isEmpty());
    }

    @Test
     public void testIfSizeOneWhenFirstAdded()
    {
        Playlist playlist = new Playlist();
        playlist.add(new Song("Oczy zielone","Zenon Martyniuk",300));
//        assertTrue(playlist.size()==1);
        assertEquals(1,playlist.size());
    }

     @Test
     public void testIfTheSameSongOnTheListAdded()
     {
         Playlist playlist = new Playlist();
         Song ulubionapiosenka = new Song("Oczy zielone","Zenon Martyniuk",300);
         playlist.add(ulubionapiosenka);
         assertEquals(ulubionapiosenka,playlist.get(0));
     }
     @Test
     public void testIfTheExactlySongOnTheListAdded()
     {
         Playlist playlist = new Playlist();
         Song ulubionapiosenka = new Song("Oczy zielone","Zenon Martyniuk",300);
         playlist.add(ulubionapiosenka);
         assertTrue(ulubionapiosenka == playlist.get(0));
     }

     @Test
     public void atSecond()
     {
         Playlist playlist = new Playlist();
         Song ulubionapiosenka = new Song("Oczy zielone","Zenon Martyniuk",300);
         playlist.add(ulubionapiosenka);
         assertTrue(playlist.atSecond(20) == ulubionapiosenka);


         IndexOutOfBoundsException thrownforTooLong = assertThrows(
                 IndexOutOfBoundsException.class,
                 () -> playlist.atSecond(500),
                 "Zbyt dlugi czas"
         );
         assertTrue(thrownforTooLong.getMessage() == "Zbyt dlugi czas");


         IndexOutOfBoundsException thrownforNegative = assertThrows(
                 IndexOutOfBoundsException.class,
                 () -> playlist.atSecond(-5500),
                 "Ujemny czas"
         );
         assertTrue(thrownforNegative.getMessage() == "Ujemny czas");

         playlist.addSong("x","y",100);
         playlist.addSong("x","y",50);
         playlist.addSong("x","y",1000);
         assertTrue(playlist.atSecond(420) == playlist.get(2));
         assertTrue(playlist.atSecond(1420) == playlist.get(3));
         assertTrue(playlist.atSecond(320) == playlist.get(1));
         assertTrue(playlist.atSecond(0) == playlist.get(0));
     }

}