public interface SortCallback {
    void onCompare(int i, int j);
    void onSwap(int i, int j);
    void onSet(int index, int value);
    void onMarkSorted(int index);
    void updateStats(long comparisons, long swaps);
    int getDelay();
    boolean isPaused();
    boolean isStopped();
}
