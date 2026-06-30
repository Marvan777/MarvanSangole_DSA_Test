import java.util.ArrayList;

public class Q12_BackTracking {
    public static void main(String[] args) {
        int[] set = {2, 3, 7, 8, 10};
        int target = 11;
        
        ArrayList<Integer> subset = new ArrayList<>();
        
        if (findSubset(set, 0, target, subset)) {
            System.out.println("Subset exists: " + subset);
        } else {
            System.out.println("No subset exists");
        }
    }

    public static boolean findSubset(int[] set, int index, int target, ArrayList<Integer> subset) {
        
        if (target == 0) return true;
        
        
        if (index == set.length || target < 0) return false;

        
        subset.add(set[index]);
        if (findSubset(set, index + 1, target - set[index], subset)) {
            return true;
        }

        subset.remove(subset.size() - 1);
        return findSubset(set, index + 1, target, subset);
    }
}