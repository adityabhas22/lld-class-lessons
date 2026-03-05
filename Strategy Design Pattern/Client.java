import java.util.ArrayList;

class Client {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        SortType sortType = SortType.BUBBLE;
        PrintType printType = PrintType.VERTICAL;
        MyList myList = MyListFactory.createMyList(list, sortType, printType);
        myList.add(5);
        myList.add(1);
        myList.add(2);
        myList.sort();
        myList.print();
    }
}