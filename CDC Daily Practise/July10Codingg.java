// You are using Java
import java.util.*;

public class July10Codingg {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (sc.hasNextInt()) {
            int n = sc.nextInt();
            

            int inputPod = getProductOfDigits(n);
            

            List<Integer> primeFactors = getUniquePrimeFactors(n);
            

            int factorsPod = 1;
            for (int factor : primeFactors) {
                factorsPod *= getProductOfDigits(factor);
            }

            if (inputPod == factorsPod) {
                System.out.println("A PrimePOD number with a value = " + inputPod);
            } else {
                System.out.println("Not a PrimePOD number with a value = " + inputPod);
            }
        }
    }
    

    private static int getProductOfDigits(int num) {
        if (num == 0) return 0;
        int prod = 1;
        while (num > 0) {
            prod *= (num % 10);
            num /= 10;
        }
        return prod;
    }
    

    private static List<Integer> getUniquePrimeFactors(int num) {
        List<Integer> factors = new ArrayList<>();

        if (num % 2 == 0) {
            factors.add(2);
            while (num % 2 == 0) {
                num /= 2;
            }
        }
        

        for (int i = 3; i * i <= num; i += 2) {
            if (num % i == 0) {
                factors.add(i);
                while (num % i == 0) {
                    num /= i;
                }
            }
        }
        

        if (num > 2) {
            factors.add(num);
        }
        
        return factors;
    }
}