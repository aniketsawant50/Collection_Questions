import java.util.ArrayList;

public class contains_list {
    public static void main(String[] args)
    {
        ArrayList<String> list = new ArrayList<>();

        list.add("Doremon");
        list.add("Aniket");
        list.add("Mahesh");
        list.add("Ishwar");
        list.add("Shashi");
        list.add("Shivam");
 
        System.out.println(list);
       
        System.out.println(list.contains("Ishwar"));
        System.out.println(list.size());

        
    }
}
