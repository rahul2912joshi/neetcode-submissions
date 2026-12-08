class Solution {
    public int lengthOfLongestSubstring(String s) {
        if(s.length()==0) return 0;
        HashSet<Character> seen = new HashSet<>();
        seen.add(s.charAt(0));
        int result = 1;
        int start = 0;
        int i=1;
        while(i < s.length()){
            char c = s.charAt(i);
            if(!seen.contains(c)){
                seen.add(c);
                i++;
            }
            else{
                int len = s.substring(start,i).length();
                result = Math.max(result,len);
                while(seen.contains(s.charAt(i))){
                    seen.remove(s.charAt(start++));
                }
            }
        }
        // talking care of last character and last substring is max.
        int len = s.substring(start,i).length();
        result = Math.max(result,len);
        return result;
    }
}
// pwwkew - seen: p