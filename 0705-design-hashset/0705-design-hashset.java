class MyHashSet {
    ArrayList<Integer> al;
    public MyHashSet() {
        al=new ArrayList<>();
    }
    
    public void add(int key) {
        if(!al.contains(key))
        al.add(key);
    }
    
    public void remove(int key) {
        int i=0;
        for(i=0;i<al.size();i++){
            if(al.get(i)==key){
                al.remove(i);
                break;
            }
        }
    }
    
    public boolean contains(int key) {
        return al.contains(key);
    }
}

/**
 * Your MyHashSet object will be instantiated and called as such:
 * MyHashSet obj = new MyHashSet();
 * obj.add(key);
 * obj.remove(key);
 * boolean param_3 = obj.contains(key);
 */