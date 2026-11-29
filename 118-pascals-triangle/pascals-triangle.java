class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> out = new ArrayList<>(numRows);
        for(int i = 0; i < numRows; i++) {
            List<Integer> row = new ArrayList<>(i + 1);
            for(int j = 0; j <= i; j++) {
                if(j == 0 || j == i)
                    row.add(1);
                else if(i > 1)
                    row.add(out.get(i - 1).get(j - 1) + out.get(i - 1).get(j));
            }
            out.add(row);
        }
        return out;
    }
}