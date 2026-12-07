package entity;

import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;

class MovieTest {

    @Test
    void gettersReturnConstructorValues() {
        final Movie movie = new Movie(27205, "Inception", 2010, Set.of("Sci-Fi"),
                "Christopher Nolan", "A heist inside dreams.", "poster.jpg", 148);

        assertEquals(27205, movie.getMovieID());
        assertEquals("Inception", movie.getTitle());
        assertEquals(2010, movie.getReleaseYear());
        assertEquals(Set.of("Sci-Fi"), movie.getGenres());
        assertEquals("Christopher Nolan", movie.getDirector());
        assertEquals("A heist inside dreams.", movie.getOverview());
        assertEquals("poster.jpg", movie.getPosterURL());
        assertEquals(148, movie.getRuntimeMinutes());
    }

    @Test
    void runtimeDefaultsToZero() {
        final Movie movie = new Movie(1, "Untimed", 2000, Set.of(), "", "", "");

        assertEquals(0, movie.getRuntimeMinutes());
    }
}
