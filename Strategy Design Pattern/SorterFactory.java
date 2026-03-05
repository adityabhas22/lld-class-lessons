public class SorterFactory {
    public static ISort createSorter(SortType sortType) {
        ISort chosenSorter = null;
        if (sortType == SortType.BUBBLE) {
            chosenSorter = new BubbleSort();
        } else if (sortType == SortType.QUICK) {
            chosenSorter = new QuickSort();
        } else if (sortType == SortType.INSERTION) {
            chosenSorter = new InsertionSort();
        }
        return chosenSorter;
    }
}