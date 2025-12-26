class MyNode implements Comparable<MyNode> {
    int key;
    MyNode left;
    MyNode right;

    public MyNode(int key) {
        this.key = key;
        this.left = null;
        this.right = null;
    }

    @Override
    public int compareTo(MyNode o) {
        return this.key-o.key;
    }
}
