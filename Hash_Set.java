import java.util.*;
public class Hash_Set {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        HashSet<Integer> set = new HashSet<>();
        for (int i=0;i<n;i++){
            set.add(sc.nextInt());
        }
        System.out.println(set.size());
    }
}