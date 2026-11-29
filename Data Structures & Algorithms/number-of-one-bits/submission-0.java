class Solution {
    public int hammingWeight(int n) {
        String binaryStr = Integer.toBinaryString(n);
        char[] charArr = binaryStr.toCharArray();
        int counter = 0;
        for (int i = 0; i < charArr.length; i++) {
            if (charArr[i] == '1') {
                counter++;
            }
        }
        return counter;
    }
}
