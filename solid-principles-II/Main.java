import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        ArrayList<ArrayList<Integer>> matrix = new ArrayList<>();
        list.add(1);
        list.add(2);
        matrix.add(list);

        DemoImmutable object = new DemoImmutable(10, "Hi", list, matrix);
        System.out.println(object.getA());
        System.out.println(object.getB());

        //Add something to list after using getter.
        object.getList().add(0);
        //Adding to original list
        list.add(1);
        printArray(object.getList());
        System.out.println();
        printMatrix(object.getMatrix());
    }
    private static void printArray(ArrayList<Integer> array) {
        for (Integer integer : array) {
            System.out.print(integer + " ");
        }
    }
    private static void printMatrix(ArrayList<ArrayList<Integer>> matrix) {
        for (ArrayList<Integer> integers : matrix) {
            for (Integer integer : integers) {
                System.out.print(integer + " ");
            }
        }
    }
}
