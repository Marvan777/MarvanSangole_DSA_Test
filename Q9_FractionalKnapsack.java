public class Q9_FractionalKnapsack {
    public static void main(String[] args) {
        
        double[] weights = {10, 20};
        double[] values = {60, 100};
        double capacity = 25; 
        
        double totalValue = 0;

        for (int i = 0; i < weights.length; i++) {
            if (capacity >= weights[i]) {
                capacity -= weights[i];
                totalValue += values[i];
            } else {
                // Take the remaining fraction
                totalValue += (values[i] / weights[i]) * capacity;
                break;
            }
        }

        System.out.println("Maximum value = " + totalValue);
    }
}