class Solution {
    private String[] map = {
            "",     // 0
            "",     // 1
            "abc",  // 2
            "def",  // 3
            "ghi",  // 4
            "jkl",  // 5
            "mno",  // 6
            "pqrs", // 7
            "tuv",  // 8
            "wxyz"  // 9
    };
 

    public List<String> letterCombinations(String digits) {
        List<String> out = new ArrayList<>() ; 
        StringBuilder sb = new StringBuilder() ; 
        helper(digits , 0  , sb , out ) ;  
        return out ; 
    }

    private void helper(String digits , int idx , StringBuilder sb , List<String> out ){ 
        
        if ( idx == digits.length()){
            String s = sb.toString() ; 
            out.add(s) ; 
            return ; 
        } 
        int mapIdx = (digits.charAt(idx) - '0');
        int choices = map[mapIdx].length() ; 

        for( int i = 0 ; i < choices ; i ++) { 
            sb.append(map[mapIdx].charAt(i)) ; 
            helper(digits , idx + 1 , sb , out ) ; 
            sb.deleteCharAt(sb.length() - 1);
        }
        return ; 
    }

}
