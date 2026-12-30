// PROBLEM: Pascal's Triangle - return all elements in the rth row
// SOURCE: Striver Sheet - Arrays (Medium), Pascal's Triangle variation 2 | LeetCode #119
// APPROACH: Use nCr to calculate each element from the previous one
// FORMULA: result = result * (n - j) / (j + 1), where n = r - 1
// PATTERN: generate each element iteratively using the previous one
// TIME: O(r) | SPACE: O(r) for the output array

class Solution {
    public int[] pascalTriangleII(int r) {
        int[] answer = new int[r];

        int result = 1;
        int n = r - 1;

        for (int j = 0; j < r; j++) {
            answer[j] = result;
            result = result * (n - j) / (j + 1);
        }

        return answer;
    }
}

//LeetCode solution

class Solution {
    public List<Integer> getRow(int rowIndex) {
        List<Integer> answer = new ArrayList<>();
        int result = 1;
        for(int i = 0; i<rowIndex; i++) {
            answer.add(result);
            result = result * (rowIndex-i)/(i+1);
        }
        answer.add(1);
        return answer;
    }
}