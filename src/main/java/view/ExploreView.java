package view;

import interface_adapter.explore.ExploreController;
import interface_adapter.movie_details.MovieDetailsController;
import interface_adapter.explore.ExploreState;
import interface_adapter.explore.ExploreViewModel;
import interface_adapter.explore.ExploreViewModelListener;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.SwingWorker;
import java.awt.BorderLayout;
import java.awt.Font;
import java.util.concurrent.ExecutionException;

/**
 * Swing view for searching movies and displaying matching results.
 */
public class ExploreView extends JPanel implements ExploreViewModelListener {
    private final ExploreViewModel exploreViewModel;
    private final JTextField queryField = new JTextField(30);
    private final JButton searchButton = new JButton(ExploreViewModel.SEARCH_BUTTON_LABEL);
    private final JLabel statusLabel = new JLabel(" ");
    private final DefaultListModel<ExploreState.MovieResult> resultsModel = new DefaultListModel<>();
    private final JList<ExploreState.MovieResult> resultsList = new JList<>(resultsModel);

    private ExploreController exploreController;

    /**
     * Creates the movie-search form and results list.
     *
     * @param exploreViewModel model supplying search state
     * @throws IllegalArgumentException if the view model is {@code null}
     */
    public ExploreView(ExploreViewModel exploreViewModel) {
        if (exploreViewModel == null) {
            throw new IllegalArgumentException("Explore view model must not be null.");
        }
        this.exploreViewModel = exploreViewModel;
        this.exploreViewModel.addListener(this);

        setLayout(new BorderLayout(0, 12));
        setBorder(BorderFactory.createEmptyBorder(24, 24, 24, 24));

        final JLabel title = new JLabel(ExploreViewModel.TITLE_LABEL);
        title.setFont(new Font("Arial", Font.BOLD, 22));

        final JPanel header = new JPanel();
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.add(title);

        final JPanel searchPanel = new JPanel(new BorderLayout(8, 0));
        queryField.setToolTipText("Enter a movie title");
        searchPanel.add(queryField, BorderLayout.CENTER);
        searchPanel.add(searchButton, BorderLayout.EAST);

        final JPanel topPanel = new JPanel(new BorderLayout(0, 12));
        topPanel.add(header, BorderLayout.NORTH);
        topPanel.add(searchPanel, BorderLayout.CENTER);
        topPanel.add(statusLabel, BorderLayout.SOUTH);

        WrappingText.wrapRows(resultsList, ExploreView::describe,
                movie -> movie.getOverview().isEmpty() ? null : movie.getOverview());
        resultsList.setVisibleRowCount(12);

        add(topPanel, BorderLayout.NORTH);
        add(new JScrollPane(resultsList), BorderLayout.CENTER);

        searchButton.addActionListener(event -> searchMovies());
        queryField.addActionListener(event -> searchMovies());
        stateChanged();
    }

    /**
     * Sets the controller invoked when the user submits a search.
     *
     * @param exploreController controller handling movie searches
     */
    public void setExploreController(ExploreController exploreController) {
        this.exploreController = exploreController;
    }

    public void connectMovieDetails(MovieDetailsController controller, Runnable showDetails) {
        JButton button = new JButton("View details");
        button.setEnabled(false);
        resultsList.addListSelectionListener(event -> button.setEnabled(!resultsList.isSelectionEmpty()));
        add(button, BorderLayout.SOUTH);
        button.addActionListener(event -> {
            ExploreState.MovieResult selected = resultsList.getSelectedValue();
            if (selected == null) {
                return;
            }
            button.setVisible(false);
            statusLabel.setText("Loading movie details...");
            new SwingWorker<Void, Void>() {
                @Override
                protected Void doInBackground() {
                    controller.execute(selected.getMovieID());
                    return null;
                }

                @Override
                protected void done() {
                    button.setVisible(true);
                    try {
                        get();
                        statusLabel.setText(resultsModel.size() + " movie(s) found.");
                        if (ExploreView.this.isShowing() && selected == resultsList.getSelectedValue()) {
                            showDetails.run();
                        }
                    } catch (InterruptedException exception) {
                        Thread.currentThread().interrupt();
                        statusLabel.setText("Loading movie details was interrupted.");
                    } catch (ExecutionException exception) {
                        statusLabel.setText("Could not load movie details.");
                    }
                }
            }.execute();
        });
    }

    /**
     * Refreshes the search field, results list, and status text from the view model.
     */
    @Override
    public void stateChanged() {
        if (!SwingUtilities.isEventDispatchThread()) {
            SwingUtilities.invokeLater(this::stateChanged);
            return;
        }

        final ExploreState state = exploreViewModel.getState();
        queryField.setText(state.getQuery());
        resultsModel.clear();
        for (ExploreState.MovieResult movie : state.getMovies()) {
            resultsModel.addElement(movie);
        }

        if (state.getErrorMessage() != null) {
            statusLabel.setText(state.getErrorMessage());
        }
        else if (!state.getQuery().isEmpty() && state.getMovies().isEmpty()) {
            statusLabel.setText("No movies found.");
        }
        else if (!state.getMovies().isEmpty()) {
            statusLabel.setText(state.getMovies().size() + " movie(s) found.");
        }
        else {
            statusLabel.setText(" ");
        }
    }

    /**
     * Starts a search for the title currently entered in the form.
     */
    private void searchMovies() {
        if (exploreController == null) {
            statusLabel.setText("Movie search is not available.");
            return;
        }

        final String query = queryField.getText();
        searchButton.setEnabled(false);
        statusLabel.setText("Searching...");

        new SwingWorker<Void, Void>() {
            @Override
            protected Void doInBackground() {
                exploreController.execute(query);
                return null;
            }

            @Override
            protected void done() {
                searchButton.setEnabled(true);
                try {
                    get();
                }
                catch (InterruptedException exception) {
                    Thread.currentThread().interrupt();
                    statusLabel.setText("Movie search was interrupted.");
                }
                catch (ExecutionException exception) {
                    final Throwable cause = exception.getCause();
                    final String message = cause == null || cause.getMessage() == null
                            ? "Movie search failed."
                            : "Movie search failed: " + cause.getMessage();
                    statusLabel.setText(message);
                }
            }
        }.execute();
    }

    /**
     * Formats a search result as its title and release year, leaving out an unknown year.
     *
     * @param movie result to describe
     * @return the row text
     */
    private static String describe(ExploreState.MovieResult movie) {
        final String year = movie.getReleaseYear() > 0
                ? " (" + movie.getReleaseYear() + ")"
                : "";
        return movie.getTitle() + year;
    }
}
