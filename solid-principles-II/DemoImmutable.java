import java.util.*;


final class DemoImmutable {
    private final int a; 
    private final String b; 
    private final ArrayList<Integer> list;
    private final ArrayList<ArrayList<Integer>> matrix;

    public DemoImmutable(int a, String b, ArrayList<Integer> list, ArrayList<ArrayList<Integer>> matrix) {
        this.a = a;
        this.b = b;
        this.list = new ArrayList<>(list);
        this.matrix = new ArrayList<>();
        for (ArrayList<Integer> row : matrix) {
            this.matrix.add(new ArrayList<>(row));
        }
    }

    public int getA() {
        return a;
    }

    public String getB() {
        return b;
    }

    public ArrayList<Integer> getList() {
        return new ArrayList<>(this.list);
    }

    public ArrayList<ArrayList<Integer>> getMatrix() {
        ArrayList<ArrayList<Integer>> matrix = new ArrayList<>(this.matrix);
        return matrix;
    }
}