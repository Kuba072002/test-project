package first;

import java.util.ArrayList;
import java.util.List;

public class Main {
    private static List<Integer> mixed2;
    public static void main(String[] args) {
        TestArray<Integer> t = new TestArray<>(new ArrayList<>());
        List<Integer> mixed = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            t.add(i);
        }
        for (int i = 0; i < 6; i++) {
            mixed.add(t.removeFirst());
            mixed.add(t.removeLast());
        }

        System.out.println(mixed);
    }

    public static void method(int i){
        mixed2.add(i);
    }

    public static List<Integer> method2(){
        return mixed2;
    }
}
