class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        int n=p.length();
        int freq[]=new int[26];
        ArrayList<Integer> result = new ArrayList<>();
        for(int i=0;i<p.length();i++){
            freq[p.charAt(i)-'a']++;
        }
        int left= 0;
        for (int right = 0; right < s.length(); right++) {
            freq[s.charAt(right) - 'a']--;
            if (right - left + 1 > n) {
                freq[s.charAt(left) - 'a']++;
                left++;
            }
            if(right - left + 1 == n) {
                boolean flag = true;
                for(int k = 0; k < 26; k++) {
                    if(freq[k] != 0) {
                        flag = false;
                        break;
                    }
                }
                if(flag){
                    result.add(left);
                }
            }
        }
        return result;
    }
}