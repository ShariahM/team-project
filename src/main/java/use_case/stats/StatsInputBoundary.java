package use_case.stats;

/** Input boundary for the stats use case. */
public interface StatsInputBoundary {
  /** Computes the viewing stats and hands them to the presenter. */
  void execute();
}
