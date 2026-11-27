import java.util.*;
import java.time.*;
import java.time.format.*;
class Time{
    int hr , min , sec;
    Time(){
        hr =0;
        min =0;
        sec =0;
    }
    Time(int h , int m , int s){
        hr = h;
        min =m;
        sec= s;
    }
    void display(){
        System.out.println(hr+":"+min+":"+sec);
    }
}
public class Date_Time_inJava {
    public static void main(String[] args){
        Time t1 = new Time();
        Time t2 = new Time(10,20,30);
        t1.display();
        t2.display();
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter f = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        System.out.println(now.format(f));
    }
}