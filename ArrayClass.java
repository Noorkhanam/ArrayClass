import java.util.ArrayList;
public class arrayClass {
    public static void main(String[] args) {
//        Integer i=Integer.valueOf(4);
//        System.out.println(i);
//        float f= Float.valueOf(4.5f);
//        System.out.println(f);
        ArrayList<Integer> l1 = new ArrayList<>();
        ArrayList<Boolean> l2 = new ArrayList<>();
        ArrayList<Float> l3 = new ArrayList<>();
//        add new element
        l1.add(5);
        l1.add(6); //5 ke baad
        l1.add(7); //6 ke baad
        l1.add(8);
//        get an element at index i
        System.out.println(l1.get(1));
//        print with loop
//        for(int i=0;i<li.size();i++){
//            System.out.println(li.get(i)); //5,6,7,8
    
//            printing the array list directly
            System.out.println(l1);
//           adding element at some index i //[5,100,6,7,8]
            l1.add(1,100);
            System.out.println(l1);

        }
    }

