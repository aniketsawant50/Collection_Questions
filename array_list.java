import java.util.ArrayList;

public class array_list {

    public static void main(String args[])
    {
        ArrayList list = new ArrayList<>();
        list.add("Hello");
        list.add(10);
        String str = (String) list.get(0);
        System.out.println(str);

        System.out.println(list);
    }
    
}
