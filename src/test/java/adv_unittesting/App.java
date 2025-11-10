package adv_unittesting;

import com.sparta.af.FizzBuzz;

public class App {
    public static void main(String[] args) {
        int max = 50;

        for(int i =0; i <= max; i++){
            System.out.println(FizzBuzz.fizzBuzz(i));
        }

    }
}
