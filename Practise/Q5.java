import java.util.*;

public class Q5{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int totalIncome = 0;
        int patientCount = 0;
        boolean isValid = true;

        while(sc.hasNextInt()){
            int age = sc.nextInt();

            if(age == -1){
                break;
            }

            patientCount++;

            if(age <= 0 || age > 120){
                isValid = false;
            }

            if(isValid){
                if(age < 17){
                    totalIncome += 200;
                } else if(age >= 17 && age <= 40){
                    totalIncome += 400;
                } else{
                    totalIncome += 300;
                }

            }


            if(patientCount > 20){
                isValid = false;
            }

            if (isValid) {
                System.out.println("Total income: " + totalIncome + " INR");
            } else {
                System.out.println("INVALID INPUT");
            }
        }
    }
}