package first;

import java.util.List;

public class TestArray <T>{
    private List<T> array;

    public TestArray(List<T> list){
        array=list;
        System.out.println("TestArray initialized!");
    }

    public void add(T item){
        array.add(item);
    }

    public T removeFirst(){
        return array.remove(0);
    }

    public T removeLast(){
        return array.removeLast();
    }
}
