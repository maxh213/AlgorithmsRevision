public abstract class SortingAlgorithm {

    protected SortCallback callback;
    protected long comparisons;
    protected long swaps;

    public void execute(int[] array, SortCallback callback) {
        this.callback = callback;
        this.comparisons = 0;
        this.swaps = 0;
        try {
            sort(array);
            // Completion sweep: mark each bar sorted left to right
            for (int i = 0; i < array.length; i++) {
                if (callback.isStopped()) break;
                callback.onMarkSorted(i);
                pause(Math.max(1, 800 / array.length));
            }
        } catch (SortStoppedException e) {
            // user stopped
        }
    }

    protected abstract void sort(int[] array);

    protected int compare(int[] array, int i, int j) {
        checkState();
        comparisons++;
        callback.onCompare(i, j);
        callback.updateStats(comparisons, swaps);
        pause(callback.getDelay());
        return Integer.compare(array[i], array[j]);
    }

    protected void swap(int[] array, int i, int j) {
        checkState();
        swaps++;
        int temp = array[i];
        array[i] = array[j];
        array[j] = temp;
        callback.onSwap(i, j);
        callback.updateStats(comparisons, swaps);
        pause(callback.getDelay());
    }

    protected void set(int[] array, int index, int value) {
        checkState();
        array[index] = value;
        callback.onSet(index, value);
        callback.updateStats(comparisons, swaps);
        pause(Math.max(1, callback.getDelay() / 2));
    }

    protected void markSorted(int index) {
        callback.onMarkSorted(index);
    }

    protected void pause(int ms) {
        try {
            if (ms > 0) Thread.sleep(ms);
        } catch (InterruptedException e) {
            // woken up — checkState will handle stop
        }
    }

    protected void checkState() {
        if (callback.isStopped()) throw new SortStoppedException();
        while (callback.isPaused() && !callback.isStopped()) {
            try { Thread.sleep(50); } catch (InterruptedException e) { break; }
        }
        if (callback.isStopped()) throw new SortStoppedException();
    }

    public abstract String getName();
    public abstract String getBestTime();
    public abstract String getAverageTime();
    public abstract String getWorstTime();
    public abstract String getSpaceComplexity();
    public abstract String getDescription();
    public abstract boolean isStable();
}
