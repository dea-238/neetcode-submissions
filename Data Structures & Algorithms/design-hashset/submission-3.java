class MyHashSet {
    private List<List<Integer>> list;

    public MyHashSet() {
        list=new ArrayList<>();
        for(int i=0;i<1000;i++){
            list.add(new ArrayList<>());
        }
    }
    
    public void add(int key) {
        int hash=key%1000;
        if(!list.get(hash).contains(key)){
            list.get(hash).add(key);
        } 
    }
    
    public void remove(int key) {
        int hash=key%1000;
        if(list.get(hash).contains(key)){
            list.get(hash).remove(Integer.valueOf(key));
        }
        
    }
    
    public boolean contains(int key) {
        int hash=key%1000;
        if(list.get(hash).contains(key)){
            return true;
        }
        return false;
    }
}

/**
 * Your MyHashSet object will be instantiated and called as such:
 * MyHashSet obj = new MyHashSet();
 * obj.add(key);
 * obj.remove(key);
 * boolean param_3 = obj.contains(key);
 */