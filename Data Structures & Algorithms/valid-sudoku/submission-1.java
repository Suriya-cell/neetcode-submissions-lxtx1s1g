public class Solution {
    public boolean isValidSudoku(char[][] board) {

        Map<Integer, Set<Character>> rows = new HashMap<>();
        Map<Integer, Set<Character>> cols = new HashMap<>();
        Map<String, Set<Character>> squares = new HashMap<>();

        for (int i = 0; i < 9; i++) {
            rows.put(i, new HashSet<>());
            cols.put(i, new HashSet<>());
        }

        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                squares.put(r + "," + c, new HashSet<>());
            }
        }

        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {

                if (board[r][c] == '.') {
                    continue;
                }

                char value = board[r][c];
                String squareKey = (r / 3) + "," + (c / 3);

                if (rows.get(r).contains(value) ||
                    cols.get(c).contains(value) ||
                    squares.get(squareKey).contains(value)) {
                    return false;
                }

                rows.get(r).add(value);
                cols.get(c).add(value);
                squares.get(squareKey).add(value);
            }
        }

        return true;
    }
}