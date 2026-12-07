package entity;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

class WatchlistTest {

    private static Review review(int movieID, double rating) {
        return new Review(new Movie(movieID, "Movie " + movieID, 2020, Set.of(), "", "", ""), rating, "");
    }

    @Test
    void addsDifferentMoviesInOrder() {
        final Watchlist watchlist = new Watchlist();
        final Review first = review(1, 3.0);
        final Review second = review(2, 4.0);

        watchlist.addReview(first);
        watchlist.addReview(second);

        assertEquals(List.of(first, second), watchlist.getReviews());
    }

    @Test
    void addingTheSameMovieReplacesItsReview() {
        final Watchlist watchlist = new Watchlist();
        final Review newer = review(1, 5.0);

        watchlist.addReview(review(1, 2.0));
        watchlist.addReview(newer);

        assertEquals(List.of(newer), watchlist.getReviews());
    }

    @Test
    void findsReviewsByMovieOrID() {
        final Watchlist watchlist = new Watchlist();
        final Review saved = review(1, 3.0);
        watchlist.addReview(saved);

        assertSame(saved, watchlist.getReview(1));
        assertSame(saved, watchlist.getReview(saved.getMovie()));
        assertNull(watchlist.getReview(99));
        assertNull(watchlist.getReview((Movie) null));
    }

    @Test
    void removesByReviewOrIDAndIgnoresNull() {
        final Watchlist watchlist = new Watchlist();
        final Review first = review(1, 3.0);
        watchlist.addReview(first);
        watchlist.addReview(review(2, 4.0));

        watchlist.removeReview((Review) null);
        assertEquals(2, watchlist.getReviews().size());

        watchlist.removeReview(first);
        watchlist.removeReview(2);
        assertEquals(List.of(), watchlist.getReviews());
    }

    @Test
    void reviewListCannotBeModifiedFromOutside() {
        final Watchlist watchlist = new Watchlist();

        assertThrows(UnsupportedOperationException.class,
                () -> watchlist.getReviews().add(review(1, 3.0)));
    }
}
