import java.util.ArrayList;

interface IPrint {
    void print(ArrayList<Integer> list);
}

class VerticalPrint implements IPrint {
    private IPrint printer;
    @Override
    public void print(ArrayList<Integer> list) {
        for (Integer integer : list) {
            System.out.println(integer);
        }
    }
}

class HorizontalPrint implements IPrint {
    @Override
    public void print(ArrayList<Integer> list) {
        for (Integer integer : list) {
            System.out.print(integer + " ");
        }
    }
}