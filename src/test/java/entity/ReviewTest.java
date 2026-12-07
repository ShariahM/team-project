package entity;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;

class ReviewTest {

    private final Movie movie = new Movie(1, "Movie", 2020, Set.of(), "", "", "");

    @Test
    void gettersReturnConstructorValues() {
        final LocalDate watched = LocalDate.of(2026, 1, 15);
        final Review review = new Review(movie, 4.5, "Great", watched);

        assertSame(movie, review.getMovie());
        assertEquals(4.5, review.getRating());
        assertEquals("Great", review.getReview());
        assertEquals(watched, review.getDateWatched());
    }

    @Test
    void dateWatchedIsOptional() {
        assertNull(new Review(movie, 3.0, "").getDateWatched());
    }

    @Test
    void ratingTextAndDateCanBeChanged() {
        final Review review = new Review(movie, 2.0, "Meh");

        review.updateRating(4.0);
        review.setReview("Better on rewatch");
        review.setDateWatched(LocalDate.of(2026, 2, 1));

        assertEquals(4.0, review.getRating());
        assertEquals("Better on rewatch", review.getReview());
        assertEquals(LocalDate.of(2026, 2, 1), review.getDateWatched());
    }
}
