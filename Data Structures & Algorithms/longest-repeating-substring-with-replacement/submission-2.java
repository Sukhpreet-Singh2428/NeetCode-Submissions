class Solution {
    public int characterReplacement(String s, int k) {
        int n = s.length();

        int l = 0;
        int r = 0;
        int maxLen = 0;
        int maxf = 0;
        int[] hash = new int[26];

        while(r<n){
            char c = s.charAt(r);

            hash[c-'A']++;
            maxf = Math.max(maxf, hash[c-'A']);

            while((r-l+1)-maxf > k){
                char ch = s.charAt(l);
                hash[ch-'A']--;
                maxf = 0;
                for(int i=0; i<26; i++){
                    maxf = Math.max(maxf, hash[i]);
                }
                l++;
            }

            if((r-l+1)-maxf <= k){
                maxLen = Math.max(maxLen, r-l+1);
            }

            r++;
        }


        return maxLen;
    }
}
