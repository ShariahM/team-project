package interface_adapter.stats;

/** Listener notified when the stats state changes. */
public interface StatsViewModelListener {
  /** Called when the stats state has changed. */
  void stateChanged();
}
