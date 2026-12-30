class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer> map=new HashMap<>();
        for (String c : arr) {
    map.put(c, map.getOrDefault(c, 0) + 1);
}
  int count=0;
  for(int i=0;i<arr.length;i++)
  {
    if(map.get(arr[i])==1)
    {
        count++;
        
    }
    if(count==k)
    {
        return arr[i];
    }
  }
  return "";

    }
}