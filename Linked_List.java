import java.util.*;
public class Linked_List {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        LinkedList<Integer> list = new LinkedList<>();
        int n =sc.nextInt();
        for (int i= 0;i<n;i++){
            int element = sc.nextInt();
            int position = sc.nextInt();
            list.add(position,element);
        }
        System.out.println(list);
    }
}