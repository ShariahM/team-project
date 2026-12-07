package use_case.watchlist;

/**
 * Input boundary for watchlist use cases (loading, adding, updating, and deleting entries).
 */
public interface WatchlistInputBoundary {
  /**
   * Loads all saved watchlist entries and passes them to the presenter.
   */
  void loadWatchlist();

  /**
   * Adds a movie to the user's watchlist.
   *
   * @param inputData movie metadata and review details to save to the watchlist
   */
  void addToWatchlist(AddToWatchlistInputData inputData);

  /**
   * Updates an existing watchlist review's rating, text, and watched date.
   *
   * @param movieId the TMDB movie identifier of the entry to update
   * @param newRating the updated rating between 0.0 and 5.0
   * @param newReviewText the updated review text
   * @param newDateWatched the updated date watched in YYYY-MM-DD format, or blank to clear
   */
  void updateReview(int movieId, double newRating, String newReviewText, String newDateWatched);

  /**
   * Removes an entry from the user's watchlist.
   *
   * @param movieId the TMDB movie identifier of the entry to remove
   */
  void deleteReview(int movieId);
}
