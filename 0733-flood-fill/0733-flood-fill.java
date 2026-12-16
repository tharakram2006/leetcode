class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        if(image[sr][sc]==color)
        {
            return image;
        }
        int orgin=image[sr][sc];
        dfs(image,sr,sc,orgin, color);
        return image;
    
}
  public  void dfs(int[][] image,int r, int c ,int orgin,int col)
  {
    if(r<0 || r>=image.length ||c<0 || c>=image[0].length)
    {
        return ;
    }
    if(image[r][c]!=orgin)
    {
        return ;
    }
   image[r][c]=col;
  
 dfs(image,r-1,c,orgin,col);
  dfs(image,r,c-1,orgin,col);
  dfs(image,r+1,c,orgin,col);
  dfs(image,r,c+1,orgin,col);
}
}