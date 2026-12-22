class Solution {
    
    public String encode(List<String> strs) {

        StringBuilder build = new StringBuilder();
        for(String str : strs)
        {
            build.append(str.length()).append('#').append(str);
        }
        return build.toString();
    }

    public List<String> decode(String s) {
        List<String> result = new ArrayList<>();
        int i = 0;
        while(i < s.length())
        {
            int j = i;
            while(s.charAt(j)!= '#')
            {
                j++;
            }
            int len = Integer.parseInt(s.substring(i,j));

            String val = s.substring(j+1, j+1+len);
            result.add(val);
            i = j+len+1;
        }
        return result;
    }
}
