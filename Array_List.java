import java.util.*;
public class Array_List {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> list = new ArrayList<>();
        int n = sc.nextInt();
        for (int i =0;i<n;i++){
            list.add(sc.nextInt());
        }
        list.remove(2);
        System.out.println(list);
    }
}