import java.util.ArrayList;
import java.util.List;

class MyList implements IList<Integer> {
    List<Integer> list = new ArrayList<>();
    SortType sortType;
    PrintType printType;
    ISort chosenSort;
    IPrint chosenPrinter;
    
    MyList(List<Integer> list, SortType sortType, PrintType printType) {
        this.list = list;
        this.sortType = sortType;
        this.printType = printType;
        this.chosenSort = SorterFactory.createSorter(sortType);
        this.chosenPrinter = PrinterFactory.createPrinter(printType);
    }

    @Override
    public void add(int element) {
        System.out.println("Adding " + element);
        list.add(element);
    }

    @Override
    public int search(int element) {
        System.out.println("Searching for " + element);
        return list.indexOf(element);
    }

    public void sort() {
        this.chosenSort.sort((ArrayList<Integer>) list);
    }

    public void print() {
        this.chosenPrinter.print((ArrayList<Integer>) list);
    }
}