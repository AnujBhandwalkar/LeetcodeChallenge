class Solution {
    public String getHint(String secret, String guess) {
        int bull = 0;
        int cow = 0;
        int freq[] = new int[10];
        for (int i = 0; i < secret.length(); i++) {
            if (guess.charAt(i) == secret.charAt(i)) {
                bull++;
            } else if (guess.charAt(i) != secret.charAt(i)) {
                if(freq[secret.charAt(i)-'0']<0){
                    cow++;
                }
                if(freq[guess.charAt(i)-'0']>0){
                    cow++;
                }
                freq[secret.charAt(i) - '0']++;
                freq[guess.charAt(i) - '0']--;
            }
        }
        return bull + "A" + cow + "B";
    }
}