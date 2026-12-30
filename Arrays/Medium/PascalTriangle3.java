// PROBLEM: Pascal's Triangle - generate the first n rows
// SOURCE: Striver Sheet - Arrays (Medium), Pascal's Triangle variation 3
// APPROACH: Use the previous row to generate the next row by adding adjacent elements
// PATTERN: ArrayList of ArrayLists (List of Lists)
// TIME: O(n^2) | SPACE: O(n^2) including output


class Solution {
    public List<List<Integer>> pascalTriangleIII(int n) {
        List<List<Integer>> pascalTriangle = new ArrayList<>();
        pascalTriangle.add(new ArrayList<>(Arrays.asList(1)));

        for(int i = 1; i<n; i++) {
            List<Integer> prevRow = pascalTriangle.get(pascalTriangle.size() -1);
            List<Integer> newRow = new ArrayList<>();
            newRow.add(1);
            for(int j = 0; j<prevRow.size() - 1; j++) {
                newRow.add(prevRow.get(j) + prevRow.get(j+1));
            }
            newRow.add(1);
            pascalTriangle.add(newRow);
        }
        return pascalTriangle;
    }
}