class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        int max = Integer.MIN_VALUE;
        for(int i=0;i<candies.length;i++){
            if(candies[i]>max){
                max=candies[i];
            }
        }
        ArrayList<Boolean> arr = new ArrayList<>(candies.length);
        for(int i=0;i<candies.length;i++){
            arr.add(candies[i] + extraCandies>= max);
        }
    return arr;
    }
}