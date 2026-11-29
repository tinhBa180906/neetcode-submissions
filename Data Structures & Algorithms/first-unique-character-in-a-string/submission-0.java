class Solution {
    public int firstUniqChar(String s) {
         boolean[] check = new boolean[s.length()];
        
        for (int i = 0; i < s.length(); i++) {
            char temp = s.charAt(i);
            for (int j = i + 1; j < s.length(); j++) {
                if(s.charAt(j) == temp) {
                    check[i] = true;
                    check[j] = true;
                }
            }
        }
        
        for (int i = 0; i < s.length(); i++) {
            if(check[i] == false) return i;
        }
        
        return -1;
    }
}