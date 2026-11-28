class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n = s.length();

        int maxLen = 0;
        int l = 0;
        int r = 0;
        HashMap<Character, Integer> mp = new HashMap<>();

        while(r < n){
            char c = s.charAt(r);

            if(mp.containsKey(c)){
                while(mp.containsKey(c)){
                    char ch = s.charAt(l);
                    mp.put(ch, mp.getOrDefault(ch, 0)-1);
                    if(mp.get(ch) == 0){
                        mp.remove(ch);
                    }
                    l++;
                }
            }

            mp.put(c, mp.getOrDefault(c, 0)+1);

            maxLen = Math.max(maxLen, r-l+1);

            r++;
        }

        return maxLen;
    }
}
