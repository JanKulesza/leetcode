class Solution {
    public List<Integer> getRow(int rowIndex) {
        if(rowIndex == 0)
            return List.of(1);
        List<Integer> arr = new ArrayList<>(Collections.nCopies(2,1));
        for(int i = 2; i <= rowIndex; i++) {
            List<Integer> next = new ArrayList<>(Collections.nCopies(arr.size() + 1, 1));
            for(int j = 1; j < arr.size(); j++) {
                next.set(j, arr.get(j - 1) + arr.get(j));
            }
            arr = next;
        }
        return arr;
    }
}