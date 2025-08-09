package Problem_4;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class CountMultiples {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter the size of an array: ");
        int n= input.nextInt();

        System.out.println("Enter the array elements: ");
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = input.nextInt();
        }

        Map<Integer,Integer> res = countMul(arr);

        System.out.print("{");
        for(Map.Entry<Integer, Integer> ele : res.entrySet()){
            System.out.print(ele.getKey() + ":" + ele.getValue() + ", ");
        }
        System.out.println("}");
    }

    private static Map<Integer, Integer> countMul(int[] arr) {
        Map<Integer, Integer> map = new HashMap<>();
        for(int i=1;i<10;i++){
            map.put(i,0);
        }

        if(arr.length==0){
            return map;
        }

        Arrays.sort(arr);
        int num=2;
        map.computeIfPresent(1,(key,value) -> arr.length);
        while(num<=9){
            for(int n : arr){
                if(n<num){
                    continue;
                }
                if(n%num==0){
                    map.computeIfPresent(num, (key,value) -> value + 1);
                }
            }
            num++;
        }

        return map;
    }
}
