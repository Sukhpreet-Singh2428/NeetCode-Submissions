class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if(s1.length() > s2.length()) return false;
        HashMap<Character, Integer> mp = new HashMap<>();

        for(int i=0; i<s1.length(); i++){
            char c = s1.charAt(i);
            mp.put(c, mp.getOrDefault(c, 0)+1);
        }

        HashMap<Character, Integer> map = new HashMap<>();
        int l = 0;
        int r = 0;
        int n = s2.length();

        while(r < n){
            char c = s2.charAt(r);
            if(!mp.containsKey(c)){
                map.clear();
                l = r+1;
            }
            if(mp.containsKey(c)){
                while(map.getOrDefault(c,0) >= mp.get(c)){
                    char ch = s2.charAt(l);
                    map.put(ch, map.getOrDefault(ch, 0)-1);
                    if(map.get(ch) <= 0) map.remove(ch);
                    l++;
                }
                map.put(c, map.getOrDefault(c, 0)+1);
            }

           if(r-l+1 == s1.length() && mp.equals(map)){
            return true;
           }

            r++;
        }

        return false;
    }
}
