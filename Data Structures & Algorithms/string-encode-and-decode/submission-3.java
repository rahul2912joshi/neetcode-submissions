class Solution {

    public String encode(List<String> strs) {
        StringBuilder encoded = new StringBuilder();
        for(String str : strs){
            int len=str.length();
            encoded.append(len).append('#').append(str);
        }
        return encoded.toString();
    }

    public List<String> decode(String str) {
        List<String> result = new ArrayList<>();
        int start=0,k=0;
        while(k<str.length()){
            while(k<str.length() && str.charAt(k)!='#'){
                k++;
            }
            String len = str.substring(start,k);
            result.add(str.substring(k+1,k+Integer.parseInt(len)+1));
            k=k+Integer.parseInt(len)+1;
            start=k;
        }
        return result;
    }
}
// rahul joshi cat hi
// 5#rahul5#joshi3#cat2#hi
