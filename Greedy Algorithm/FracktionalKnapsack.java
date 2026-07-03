import java.util.*;

public class FracktionalKnapsack {
    static class Item{
        int value;
        int weight;

        Item(int value, int weight){
            this.value = value;
            this.weight = weight;
        }
    }

    static class ItemComparator implements Comparator<Item>{
        public int compare(Item a, Item b){
            double r1 = (double)a.value / a.weight;
            double r2 = (double) b.value /b.weight;
            return Double.compare(r2, r1);
        }
    }

    public double fractionalKnapsack(int W, Item[] arr, int n){
        Arrays.sort(arr, new ItemComparator());

        int curWeight = 0;
        double finalValue = 0.0;

        for(int i= 0; i < n; i++){
            if(curWeight + arr[i].weight <= W){
                curWeight += arr[i].weight;
                finalValue += arr[i].value;
            }else{
                int remain = W - curWeight;
                finalValue += ((double) arr[i] .value / arr[i].weight) * remain;
                break;
            }
        }
        return finalValue;
    }

    public static void main(String[] args){
        int n = 3;
        int weight = 50;

        Item[] arr = {
            new Item(100, 20),
            new Item(60, 10),
            new Item(120, 30),
        };

        FracktionalKnapsack obj = new FracktionalKnapsack();

        double ans = obj.fractionalKnapsack(weight, arr, n);

        System.out.printf("The maximum value is: %.2f%n", ans);
    }
}
