public class Experiment {
    private Sorter sorter = new Sorter(); //create sorter
    private Searcher searcher = new Searcher(); //create searcher

    private int[] copyArray(int[] original) {
        int[] copy = new int[original.length];
        for (int i = 0; i < original.length; i++) {
            copy[i] = original[i];
        }
        return copy;
    }

    public void runAllExperiments() {
        int[] sizes = {10, 100, 1000}; //sizes

        for (int size : sizes) {
            System.out.println("\n test: " + size + " elements");
            int[] data = sorter.generateRandomArray(size);

            int[] bData = copyArray(data);
            long start = System.nanoTime();
            sorter.basicSort(bData);
            System.out.println("Bubble Sort: " + (System.nanoTime() - start) + " ns"); //Bubble sort time

            int[] mData = copyArray(data);
            start = System.nanoTime();
            sorter.advancedSort(mData);
            System.out.println("Merge Sort: " + (System.nanoTime() - start) + " ns"); //Merge sort time

            start = System.nanoTime();
            searcher.search(data, -1);
            System.out.println("Search Time: " + (System.nanoTime() - start) + " ns");
        }
    }
}