import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        List<Integer> MyOddNumberList = new ArrayList<>();
        MyOddNumberList.add(3);
        MyOddNumberList.add(7);
        MyOddNumberList.add(2);
        List<Integer> MyOddList = new ArrayList<>();
        List<Integer> MyEvenList = new ArrayList<>();
        int length = MyOddNumberList.size();
        for(int n = 1; n <= 10; n+=2){
            MyOddList.add(n);
        }
        for(int m = 2; m <= 10; m+=2){
            MyEvenList.add(m);
        }
        for (int item1 : MyOddList) {
            if (MyOddNumberList.contains(item1)) {
                ;
            } else {
                MyOddNumberList.add(item1);

            }
        }
        for (int item2 : MyEvenList) {
            if (MyOddNumberList.contains(item2)) {
                MyOddNumberList.remove(item2);
            }
        }
        Collections.sort(MyOddNumberList);
        System.out.println(MyOddNumberList);
    }
}
