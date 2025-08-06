import java.util.ArrayList;

public class integer_list {
    public static void main(String args[])
    {
      ArrayList <Integer>num = new ArrayList<>();

      num.add(1);
      num.add(2);
      num.add(3);
      num.add(4);
      num.add(5);

    //   System.out.println(fruit.get(0));
    //   System.out.println(fruit.get(1));
    //   System.out.println(fruit.get(2));

    System.out.println(num);
      num.set(1,10);
      num.set(2,20);
      num.set(4,40);

      for(Integer nums: num)
      {
        System.out.println(nums);
      }
    
      
    }
}
