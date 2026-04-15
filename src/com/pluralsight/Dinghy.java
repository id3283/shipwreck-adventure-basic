package com.pluralsight;

/**
 * Tracks the repair state of the player's escape boat.
 */
public class Dinghy {
    private boolean mastRepaired;
    private boolean sailInstalled;
    private boolean chartStored;

    /**
     * Creates a dinghy with all repair tasks incomplete.
     */
    public Dinghy() {
        this.mastRepaired = false;
        this.sailInstalled = false;
        this.chartStored = false;
    }

    public boolean isMastRepaired() {
        return mastRepaired;
    }

    public void setMastRepaired(boolean mastRepaired) {
        this.mastRepaired = mastRepaired;
    }

    public boolean isSailInstalled() {
        return sailInstalled;
    }

    public void setSailInstalled(boolean sailInstalled) {
        this.sailInstalled = sailInstalled;
    }

    public boolean isChartStored() {
        return chartStored;
    }

    public void setChartStored(boolean chartStored) {
        this.chartStored = chartStored;
    }

    /**
     * Derived getter for whether the dinghy can be launched.
     *
     * @return true if all repairs are complete; otherwise false
     */
    public boolean isReadyToLaunch() {
        return mastRepaired && sailInstalled && chartStored;
    }
}
