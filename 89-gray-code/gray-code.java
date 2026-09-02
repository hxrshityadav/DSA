class Solution {
    public List<Integer> grayCode(int n) {
        List<Integer> result = new ArrayList<>();
      
        int totalNumbers = 1 << n;  
      
        for (int i = 0; i < totalNumbers; i++) {
            int grayCodeValue = i ^ (i >> 1);
            result.add(grayCodeValue);
        }
      
        return result;
    }
}
