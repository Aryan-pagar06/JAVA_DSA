// PROBLEM: Pascal's Triangle - find the element at row r, column c
// SOURCE: Striver Sheet - Arrays (Medium), Pascal's Triangle variation 1 | LeetCode #118
// APPROACH: element = C(r-1, c-1), computed as result = result * (n - i) / (i + 1)
// PATTERN: when asked for a single element, use nCr; when asked for the whole row or triangle, build it from the row above
// TIME: O(c) | SPACE: O(1)

class Solution {
    public int pascalTriangleI(int r, int c) {
       int result = 1;
       int n = r-1; //5
       int k = c-1;
       for(int i = 0; i<k; i++) {
          result = result * (n-i) / (i+1);
       }
       return result;
    }
}

//LeetCode solution


class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> pascal = new ArrayList<>();

        pascal.add(new ArrayList<>(Arrays.asList(1)));

        for(int i = 1; i < numRows; i++) {
            List<Integer> prevRow = pascal.get(pascal.size() - 1);
            List<Integer> newRow = new ArrayList<>();

            newRow.add(1);

            for(int j = 0; j < prevRow.size() - 1; j++) {
                newRow.add(prevRow.get(j) + prevRow.get(j+1));
            }

            newRow.add(1);
            pascal.add(newRow);
        }

        return pascal;
    }
}