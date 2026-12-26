class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        ArrayList<Integer> arr=new ArrayList<Integer>();
        int freq[]=new int[101];
        for(int i=0;i<bulbs.size();i++){
            freq[bulbs.get(i)]++;
        }
        for(int i=1;i<101;i++){
            if(freq[i]%2==1){
                arr.add(i);
            }
        }
    return arr;
    }
}