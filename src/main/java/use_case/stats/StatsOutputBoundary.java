package use_case.stats;

/** Output boundary for the stats use case. */
public interface StatsOutputBoundary {
  /** Presents the computed stats. */
  void prepareSuccessView(StatsOutputData outputData);
}
