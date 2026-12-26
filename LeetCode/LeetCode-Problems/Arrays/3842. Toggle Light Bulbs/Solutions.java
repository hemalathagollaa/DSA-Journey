class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> li=new ArrayList<>();
        int n=bulbs.size();
        for(int i=0;i<n;i++){
            int val=bulbs.get(i);
            if(li.contains(val)){
                int j=li.indexOf(val);
                li.remove(j);
            }else{
                li.add(val);
            }
        }Collections.sort(li);
        return li;
    }
}
