package entity;

import java.util.List;
import java.util.Set;

/**
 * Represents a movie with metadata fetched from TMDB or stored in the user's diary.
 */
public class Movie {
  @SuppressWarnings("checkstyle:AbbreviationAsWordInName")
  private final int movieID;
  private final String title;
  private final int releaseYear;
  private final Set<String> genres;
  private final String director;
  private final List<String> cast;
  private final String overview;
  @SuppressWarnings("checkstyle:AbbreviationAsWordInName")
  private final String posterURL;
  private final int runtimeMinutes;

  /**
   * Creates a movie with default runtime (0 minutes) and an empty cast list.
   *
   * @param movieId the unique TMDB movie identifier
   * @param title the movie title
   * @param releaseYear the year the movie was released
   * @param genres the set of genre names
   * @param director the director's name
   * @param overview a short synopsis of the movie
   * @param posterUrl the URL of the movie poster image
   */
  public Movie(int movieId, String title, int releaseYear, Set<String> genres, String director,
      String overview, String posterUrl) {
    this(movieId, title, releaseYear, genres, director, overview, posterUrl, List.of());
  }

  /**
   * Creates a movie with a cast list and default runtime (0 minutes).
   *
   * @param movieId the unique TMDB movie identifier
   * @param title the movie title
   * @param releaseYear the year the movie was released
   * @param genres the set of genre names
   * @param director the director's name
   * @param overview a short synopsis of the movie
   * @param posterUrl the URL of the movie poster image
   * @param cast the list of featured cast member names
   */
  public Movie(int movieId, String title, int releaseYear, Set<String> genres, String director,
      String overview, String posterUrl, List<String> cast) {
    this(movieId, title, releaseYear, genres, director, overview, posterUrl, 0, cast);
  }

  /**
   * Creates a movie with runtime metadata and an empty cast list.
   *
   * @param movieId the unique TMDB movie identifier
   * @param title the movie title
   * @param releaseYear the year the movie was released
   * @param genres the set of genre names
   * @param director the director's name
   * @param overview a short synopsis of the movie
   * @param posterUrl the URL of the movie poster image
   * @param runtimeMinutes the movie runtime in minutes
   */
  public Movie(int movieId, String title, int releaseYear, Set<String> genres, String director,
      String overview, String posterUrl, int runtimeMinutes) {
    this(movieId, title, releaseYear, genres, director, overview, posterUrl, runtimeMinutes,
        List.of());
  }

  /**
   * Creates a movie with full metadata including runtime and cast.
   *
   * @param movieId the unique TMDB movie identifier
   * @param title the movie title
   * @param releaseYear the year the movie was released
   * @param genres the set of genre names
   * @param director the director's name
   * @param overview a short synopsis of the movie
   * @param posterUrl the URL of the movie poster image
   * @param runtimeMinutes the movie runtime in minutes
   * @param cast the list of featured cast member names
   */
  public Movie(int movieId, String title, int releaseYear, Set<String> genres, String director,
      String overview, String posterUrl, int runtimeMinutes, List<String> cast) {
    this.movieID = movieId;
    this.title = title;
    this.releaseYear = releaseYear;
    this.genres = genres;
    this.director = director;
    this.cast = cast == null ? List.of() : List.copyOf(cast);
    this.overview = overview;
    this.posterURL = posterUrl;
    this.runtimeMinutes = runtimeMinutes;
  }

  public int getRuntimeMinutes() {
    return runtimeMinutes;
  }

  @SuppressWarnings({"checkstyle:AbbreviationAsWordInName", "checkstyle:GoogleMethodName"})
  public int getMovieID() {
    return movieID;
  }

  public int getReleaseYear() {
    return releaseYear;
  }

  public String getDirector() {
    return director;
  }

  public List<String> getCast() {
    return cast == null ? List.of() : List.copyOf(cast);
  }

  public String getOverview() {
    return overview;
  }

  @SuppressWarnings({"checkstyle:AbbreviationAsWordInName", "checkstyle:GoogleMethodName"})
  public String getPosterURL() {
    return posterURL;
  }

  public String getTitle() {
    return title;
  }

  public Set<String> getGenres() {
    return genres;
  }
}
