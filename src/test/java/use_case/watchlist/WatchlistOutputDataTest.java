package use_case.watchlist;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class WatchlistOutputDataTest {

    @Test
    void entryAndOutputDataKeepTheirValues() {
        final WatchlistOutputData.Entry entry = new WatchlistOutputData.Entry(
                7, "Arrival", 2016, "Denis Villeneuve", "poster.jpg", 4.5, "Loved it", "2026-03-01");
        final WatchlistOutputData data = new WatchlistOutputData(List.of(entry), "Saved");

        assertEquals(7, entry.getMovieId());
        assertEquals("Arrival", entry.getTitle());
        assertEquals(2016, entry.getReleaseYear());
        assertEquals("Denis Villeneuve", entry.getDirector());
        assertEquals("poster.jpg", entry.getPosterURL());
        assertEquals(4.5, entry.getRating());
        assertEquals("Loved it", entry.getReviewText());
        assertEquals("2026-03-01", entry.getDateWatched());
        assertEquals(List.of(entry), data.getEntries());
        assertEquals("Saved", data.getMessage());
    }
}
