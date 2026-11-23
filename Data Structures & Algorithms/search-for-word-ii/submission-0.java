class Solution {
    static class TrieNode {
        TrieNode[] children = new TrieNode[26];
        String word = null;
    }

    public List<String> findWords(char[][] board, String[] words) {
        TrieNode root = buildTrie(words);
        List<String> result = new ArrayList<>();

        int rows = board.length;
        int cols = board[0].length;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                dfs(board, r, c, root, result);
            }
        }
        return result;
    }

    private TrieNode buildTrie(String[] words) {
        TrieNode root = new TrieNode();
        for (String w : words) {
            TrieNode curr = root;
            for (char c : w.toCharArray()) {
                int idx = c - 'a';
                if (curr.children[idx] == null) {
                    curr.children[idx] = new TrieNode();
                }
                curr = curr.children[idx];
            }
            curr.word = w;
        }
        return root;
    }

    private void dfs(char[][] board, int r, int c, TrieNode parent, List<String> result) {
        if (r < 0 || r >= board.length || c < 0 || c >= board[0].length) {
            return;
        }

        char ch = board[r][c];
        if (ch == '#' || parent.children[ch - 'a'] == null) {
            return;
        }

        TrieNode curr = parent.children[ch - 'a'];

        // Found a word: record it and clear curr.word to avoid duplicates
        if (curr.word != null) {
            result.add(curr.word);
            curr.word = null;
        }

        // Mark visited and explore all 4 neighbors
        board[r][c] = '#';
        dfs(board, r + 1, c, curr, result);
        dfs(board, r - 1, c, curr, result);
        dfs(board, r, c + 1, curr, result);
        dfs(board, r, c - 1, curr, result);
        board[r][c] = ch; // Backtrack

        // Leaf pruning: if curr has no remaining children, detach it from parent
        if (isEmpty(curr)) {
            parent.children[ch - 'a'] = null;
        }
    }

    private boolean isEmpty(TrieNode node) {
        for (TrieNode child : node.children) {
            if (child != null) return false;
        }
        return true;
    }
}