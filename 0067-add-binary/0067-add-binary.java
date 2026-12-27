class Solution {
    public String addBinary(String a, String b) {
        int n=a.length()-1;
        int m=b.length()-1;
        StringBuilder s = new StringBuilder();
        int carry=0;
        while(n>= 0 || m>= 0 || carry > 0){
            int sum = carry;
            if(n>=0){
                sum += a.charAt(n) - '0';
                n--;
            }
            if (m>= 0){
                sum += b.charAt(m) - '0';
                m--;
            }
            s.append(sum% 2);
            carry = sum/2;
        }
        return s.reverse().toString();
    }
}