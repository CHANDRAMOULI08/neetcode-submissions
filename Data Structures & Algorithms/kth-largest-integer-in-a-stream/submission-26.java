class KthLargest {

    List<Integer> stream; 
    int largestElement;

    public KthLargest(int k, int[] nums) {
        this.stream = new ArrayList<>(Arrays.stream(nums).boxed().toList());
        this.largestElement = k;
    }
    
    public int add(int val) {
        stream.add(val);
        Collections.sort(stream);
        return stream.get(stream.size() - largestElement);
    }
}
