class Solution {
    public boolean detectCapitalUse(String word) {
        int capcount=0;
        int smallcount=0;
        for(int i=0; i<word.length();i++){
            if(word.charAt(i)>='A' && word.charAt(i)<='Z'){
                capcount++;
            }
            else{
                smallcount++;
            }
        }
        if(smallcount==word.length()|| capcount==word.length()){
            return true;
        } 
        else if((word.charAt(0)>='A' && word.charAt(0)<='Z')&& smallcount==word.length()-1){
            return true;
        }
    return false;  
    }
}