import java.util.*;

public class TimeMachine {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Time in 12 Hour format: ");
        String s = sc.nextLine();
        int space = s.indexOf(' ');
        int colon = s.indexOf(':');
        String a = s.substring(space+1);
        int hr = Integer.parseInt(s.substring(0, colon));
        int min = Integer.parseInt(s.substring(colon+1, space));
        if(a.equals("AM")){
            if(hr == 12){
                hr = 0;
            }
        }
        else if(a.equals("PM")){
            if(hr != 12){
                hr = hr + 12;
            }
        }
        System.out.println("Time in 24 Hour format: ");
        System.out.println(hr+":"+min);
    }
}
