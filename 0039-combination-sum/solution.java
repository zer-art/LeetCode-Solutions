class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<Integer> elm = new ArrayList<>() ; 
        List<List<Integer>> out  = new ArrayList<>() ; 
        int sum  = 0 ; 
        int i  = 0; 
        int j = candidates.length  ; 
        helper(sum ,j ,  i , elm , out , candidates , target ) ; 

        return out ; 
    }

    private void helper(int sum , int j , int i ,List<Integer> elm ,  List<List<Integer>> out , int[] candidates, int target){ 
        if(sum == target){ 
            List<Integer> toAdd = new ArrayList<>(elm) ; 
            out.add(toAdd) ; 
            return ; 
        }
        
        if ( i == j ) return ; 
        
        if ( sum + candidates[i] <= target ){ 
            elm.add(candidates[i]) ; 
            helper(sum + candidates[i] , j , i , elm ,  out,candidates , target) ; 
            elm.remove(elm.size() -1 ) ;
        }   
        helper(sum , j, i + 1 , elm ,  out,candidates , target) ; 

    }
}
