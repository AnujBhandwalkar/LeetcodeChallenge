class Solution {
    public List<Integer> numOfBurgers(int tomatoSlices, int cheeseSlices) {
        ArrayList<Integer> ans = new ArrayList<>();
        if(tomatoSlices%2==1){
            return ans;
        }
        int x=(tomatoSlices - (2*cheeseSlices))/2;
        int y=cheeseSlices-x;
        if(x<0|| y<0){
            return ans;
        }
        if(4*x + 2*y != tomatoSlices){
            return ans;
        }
        ans.add(x);
        ans.add(y);
        return ans;
    }
}