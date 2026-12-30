// PROBLEM: Spiral Matrix (print a matrix in clockwise spiral order)
// SOURCE: LeetCode #54 | Striver Sheet - Arrays
// APPROACH: Four boundaries (top, bottom, left, right); print one side, move that boundary inward
// PATTERN: matrix traversal with shrinking boundaries; the two if-checks stop duplicates when one row or column remains
// TIME: O(m * n) | SPACE: O(1) extra, apart from the output list


class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> answer = new ArrayList<>();

        int top = 0;
        int bottom = matrix.length - 1;
        int left = 0;
        int right = matrix[0].length - 1;

        while (top <= bottom && left <= right) {

            // Top row
            for (int j = left; j <= right; j++) {
                answer.add(matrix[top][j]);
            }
            top++;

            // Right column
            for (int i = top; i <= bottom; i++) {
                answer.add(matrix[i][right]);
            }
            right--;

            // Bottom row
            if (top <= bottom) {
                for (int j = right; j >= left; j--) {
                    answer.add(matrix[bottom][j]);
                }
                bottom--;
            }

            // Left column
            if (left <= right) {
                for (int i = bottom; i >= top; i--) {
                    answer.add(matrix[i][left]);
                }
                left++;
            }
        }

        return answer;
    }
}