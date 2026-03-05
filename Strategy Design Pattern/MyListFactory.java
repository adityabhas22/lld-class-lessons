import java.util.List;

class MyListFactory {
    public static MyList createMyList(List<Integer> list, SortType sortType, PrintType printType) {
        return new MyList(list, sortType, printType);
    }
}