import java.util.ArrayList;
import java.util.Collections;

interface ISort {
    void sort(ArrayList<Integer> list);
}

class BubbleSort implements ISort {
    @Override
    public void sort(ArrayList<Integer> list) {
        Collections.sort(list);
    }
}

class QuickSort implements ISort {
    @Override
    public void sort(ArrayList<Integer> list) {
        Collections.sort(list);
    }
}

class InsertionSort implements ISort {
    @Override
    public void sort(ArrayList<Integer> list) {
        Collections.sort(list);
    }
}