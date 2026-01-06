public class Main {
    public static void main(String[] args) {
        Solution solution = new Solution();

        char[][] board = {
            {'A','B','C','E'},
            {'S','F','C','S'},
            {'A','D','E','E'}
        }; 

        String word = "ABCCED";

        boolean result = solution.exist(board, word);
        System.out.println("Result: " + result);
    }
}
