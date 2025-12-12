package p3;

import java.util.Arrays;

public class P3_main {
    public static void main(String[] args) {
        int[] t1 = {1,2,3};
        int[] t2 = {4,5,6};
        int[] t3 = {1,0};
        int[] t4 = {0,1};

        int[] produkt = elementwiseMultiply(t1, t2);
        System.out.println("Produkt t1*t2: " + Arrays.toString(produkt));

        boolean istOrthogonal = areOrthogonal(t3, t4);
        System.out.println("Sind t3 und t4 orthogonal?: " + istOrthogonal);
    }

    public static int [] elementwiseMultiply (int[] arr1, int[] arr2) {
        if (arr1.length != arr2.length) {
            return new int[0];
        }

        int[] result = new int [arr1.length];

        for(int i=0; i< arr1.length; i++) {
            result[i] = arr1[i]*arr2[i];
        }
        return result;
    }
    public static boolean areOrthogonal(int[] arr1, int[] arr2) {
        int[] multiplied = elementwiseMultiply(arr1, arr2);
        int sum = 0;
        for(int i=0; i< multiplied.length; i++) {
            sum += multiplied[i];
        }
        return sum == 0;
    }
}
