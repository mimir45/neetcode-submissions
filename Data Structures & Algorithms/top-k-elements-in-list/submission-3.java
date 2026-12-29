class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();
        
        // num - ammount 
        for(int n :nums){
            map.put(n,map.getOrDefault(n, 0) +1);
        }

        List<Integer> [] freq = new List[nums.length+1];

        // init freq bucket

        for(int i = 0 ; i < freq.length;i++){
            freq[i] = new ArrayList<>();
        }

        // fill freq


        for(Map.Entry<Integer,Integer> entry: map.entrySet()){
            freq[entry.getValue()].add(entry.getKey());
        }

        // [0,1,2,3,4,5,6]
        // [0,1,2,3,0,0,0] 
        //     2


        int index = 0 ;
        int []res = new int[k];

        for (int i = freq.length-1; i >= 0 && index < k ; i--) {  
            for(int n : freq[i]){
              
                    res[index] = n;
                    index++;
                    if(index == k) return res;
                
            }
        }        


     return res;


       
    }
}
