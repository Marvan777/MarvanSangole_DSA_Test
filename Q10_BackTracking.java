public class Q10_BackTracking {
    public static void main(String[] args) {
        int[] board = new int[4]; 
        int col = 0;
        
        
        for (int i = 0; i < 4; i++) board[i] = -1;

        while (col >= 0) {
            board[col]++;

            
            while (board[col] < 4) {
                boolean safe = true;
                for (int i = 0; i < col; i++) {
                    
                    if (board[i] == board[col] || Math.abs(board[i] - board[col]) == Math.abs(i - col)) {
                        safe = false;
                        break;
                    }
                }
                if (safe) break; 
                board[col]++;   
            }

            if (board[col] < 4) {
                if (col == 3) { 
                    
                    for (int r = 0; r < 4; r++) {
                        for (int c = 0; c < 4; c++) {
                            System.out.print(board[c] == r ? "Q " : ". ");
                        }
                        System.out.println();
                    }
                    return;
                }
                col++; 
            } else {
                board[col] = -1; 
                col--;          
            }
        }
    }
}