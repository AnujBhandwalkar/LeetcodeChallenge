class Solution {
    public List<String> commonChars(String[] words) {
        int freq[]=new int[26];
        Arrays.fill(freq, Integer.MAX_VALUE);
        for(String word: words){
            int temp[] = new int[26];
            for (int i = 0; i < word.length(); i++) {
                temp[word.charAt(i) - 'a']++;
            }
            for (int i = 0; i < 26; i++) {
                freq[i] = Math.min(freq[i], temp[i]);
            }
        } 
        ArrayList<String> result = new ArrayList<>();
        for (int i = 0; i < 26; i++) {
            while (freq[i] > 0) {
                result.add(String.valueOf((char) (i + 'a')));
                freq[i]--;
            }
        }
        return result;
    }
}