public class Experiment {

    private Sorter sorter = new Sorter();
    private Searcher searcher = new Searcher();

    public long measureSortTime(int[] arr, String type) {
        int[] copy = arr.clone(); // avoid modifying original

        long start = System.nanoTime();

        if (type.equals("basic")) {
            sorter.basicSort(copy);
        } else {
            sorter.advancedSort(copy);
        }

        long end = System.nanoTime();
        return end - start;
    }

    public long measureSearchTime(int[] arr, int target) {
        long start = System.nanoTime();

        searcher.search(arr, target);

        long end = System.nanoTime();
        return end - start;
    }

    public void runAllExperiments() {

        int[] sizes = {10, 100, 1000};

        for (int size : sizes) {

            System.out.println("\n==============================");
            System.out.println("Array Size: " + size);

            // RANDOM ARRAY
            int[] randomArr = sorter.generateRandomArray(size);

            // SORTED ARRAY (copy of random)
            int[] sortedArr = randomArr.clone();
            sorter.advancedSort(sortedArr);

            // ---- RANDOM DATA ----
            long basicRandom = measureSortTime(randomArr, "basic");
            long advancedRandom = measureSortTime(randomArr, "advanced");

            // ---- SORTED DATA ----
            long basicSorted = measureSortTime(sortedArr, "basic");
            long advancedSorted = measureSortTime(sortedArr, "advanced");

            // ---- SEARCH (must use sorted array for binary search) ----
            int target = sortedArr[size / 2];
            long searchTime = measureSearchTime(sortedArr, target);

            // PRINT RESULTS
            System.out.println("---- Random Array ----");
            System.out.println("Selection Sort: " + basicRandom);
            System.out.println("Merge Sort: " + advancedRandom);

            System.out.println("---- Sorted Array ----");
            System.out.println("Selection Sort: " + basicSorted);
            System.out.println("Merge Sort: " + advancedSorted);

            System.out.println("Binary Search Time: " + searchTime);
        }
    }
}