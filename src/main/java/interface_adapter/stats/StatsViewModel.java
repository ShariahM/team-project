package interface_adapter.stats;

import java.util.ArrayList;
import java.util.List;

/** View model holding the stats state and notifying listeners. */
public class StatsViewModel {

  public static final String TITLE_LABEL = "Movie Diary - Stats";
  public static final String VIEW_NAME = "stats";

  private final List<StatsViewModelListener> listeners = new ArrayList<>();

  private StatsState state = new StatsState();

  public StatsState getState() {
    return this.state;
  }

  public void setState(StatsState state) {
    this.state = state;
  }

  /** Registers a listener to be told when the state changes. */
  public void addListener(StatsViewModelListener listener) {
    listeners.add(listener);
  }

  /** Tells every listener that the state has changed. */
  public void notifyStateChanged() {
    for (StatsViewModelListener listener : listeners) {
      listener.stateChanged();
    }
  }
}
