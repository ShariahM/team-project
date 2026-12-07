package interface_adapter.stats;

import use_case.stats.StatsInputBoundary;

/** Controller for the stats use case. */
public class StatsController {
  private final StatsInputBoundary statsInteractor;

  /** Creates a controller that forwards requests to the given input boundary. */
  public StatsController(StatsInputBoundary statsInteractor) {
    this.statsInteractor = statsInteractor;
  }

  /** Asks the interactor to compute and present the viewing stats. */
  public void execute() {
    statsInteractor.execute();
  }
}
