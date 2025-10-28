class Solution {
    public int finalPositionOfSnake(int n, List<String> commands) {
        int ans=0;
        for(int i=0;i<commands.size();i++){
            String s=commands.get(i);
            if(s.equals("UP"))
            ans-=n;
            if(s.equals("DOWN"))
            ans+=n;
            if(s.equals("RIGHT"))
            ans+=1;
            if(s.equals("LEFT"))
            ans-=1;
        }
        return ans;
    }
}
