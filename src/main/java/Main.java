import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args){
        //10.1
        int size = 4;
        List<Integer> listInt = new ArrayList<>();
        for (int i = 1; i < size + 1; i++) {
            listInt.add(i);
        }

        Collection.listPairChange(listInt);

        //10.2
        Collection.bubbleSort(new int[]{1, 3, 7, 5, 4, 6});

        //10.3
        Collection.reverse(new int[]{1, 3, 2, 5, 4, 6});
        Collection.reverse(new ArrayList<>(Arrays.asList(1, 3, 2, 5, 4, 6)));
    }

}

