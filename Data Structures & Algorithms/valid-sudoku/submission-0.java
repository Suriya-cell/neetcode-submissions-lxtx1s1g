class Solution {
    public boolean isValidSudoku(char[][] b) {

        Map<Integer, HashSet<Character>> row = new HashMap();
        Map<Integer, HashSet<Character>> col = new HashMap();
        Map<String, HashSet<Character>> square = new HashMap();

        for(int i = 0; i < 9; i++){
            for(int j = 0; j < 9; j++){
                if(b[i][j] == '.') continue;

                String  key = (i/3) + "." + (j/3);

                if(row.computeIfAbsent(i, k -> new HashSet<>()).contains(b[i][j])
            || col.computeIfAbsent(j, k -> new HashSet<>()).contains(b[i][j]) ||
            square.computeIfAbsent(key, k -> new HashSet<>()).contains(b[i][j])){
                    return false;
                }
                row.get(i).add(b[i][j]);
                col.get(j).add(b[i][j]);
                square.get(key).add(b[i][j]);
            }
        }
    return true;
    }
}
