import java.util.HashSet;

public class lc36 {

    public boolean isValidSudoku(char[][] board){
        int N = 9;

        HashSet<Character>[] rows = new HashSet[N];
        HashSet<Character>[] cols = new HashSet[N];
        HashSet<Character>[] boxes = new HashSet[N];

        for (int r = 0; r < N; r++) {
            rows[r] = new HashSet<Character>();
            cols[r] = new HashSet<Character>();
            boxes[r] = new HashSet<Character>();
        }

        for (int r = 0; r < N ; r++) {
            for( int c = 0; c < N; c++){
                char val = board[r][c];

                // skip empty cells
                if(val == '.') continue;

                // row check
                if(rows[r].contains(val)) return false;
                rows[r].add(val);

                // column check
                if(cols[c].contains(val)) return false;
                cols[c].add(val);

                // box check
                int index = (r / 3) * 3 + (c / 3);
                if(boxes[index].contains(val)) return false;
                boxes[index].add(val);
            }
        }
        return true;
    }

    public static void main(String[] args) {

        // Sample valid sudoku board
        char[][] board = {
                {'5','3','.','.','7','.','.','.','.'},
                {'6','.','.','1','9','5','.','.','.'},
                {'.','9','8','.','.','.','.','6','.'},
                {'8','.','.','.','6','.','.','.','3'},
                {'4','.','.','8','.','3','.','.','1'},
                {'7','.','.','.','2','.','.','.','6'},
                {'.','6','.','.','.','.','2','8','.'},
                {'.','.','.','4','1','9','.','.','5'},
                {'.','.','.','.','8','.','.','7','9'}
        };

        lc36 solver = new lc36();
        boolean result = solver.isValidSudoku(board);

        System.out.println("Sudoku validity: " + result);
    }
}
