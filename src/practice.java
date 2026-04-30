import java.util.ArrayList;
import java.util.Collections;

public class practice {
    static void main() {
        ArrayList<Integer> numbers = new ArrayList<Integer>();
        numbers.add(90);
        numbers.add(45);
        numbers.add(76);
        numbers.add(33);
        numbers.add(11);
        System.out.println(numbers);
        Collections.sort(numbers);
        System.out.println("the number after sorting are :"+numbers);
        for (int num : numbers) {
            if (num % 2 == 0) {
                System.out.println(num);
            }
        }
        //finding the greatest numbers
        int max = numbers.get(0);
        for(int i = 0; i < numbers.size();i++){
            if (numbers.get(i) > max){
                max = numbers.get(i);
            }
        }
        System.out.println("the greatest number is"+ max);

        int sum = 0;
        for (int n=0;n<=100;n++){
            sum = sum +n;
        }
        System.out.println("the total sum up to 100 is :"+sum);
    }
}
