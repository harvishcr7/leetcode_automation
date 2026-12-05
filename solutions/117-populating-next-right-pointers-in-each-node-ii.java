class Solution {
    public Node connect(Node root) {
        Node head = root;
        while (head != null) {
            Node dummyHead = new Node(0);
            Node currentChild = dummyHead;
            while (head != null) {
                if (head.left != null) {
                    currentChild.next = head.left;
                    currentChild = currentChild.next;
                }
                if (head.right != null) {
                    currentChild.next = head.right;
                    currentChild = currentChild.next;
                }
                head = head.next;
            }
            head = dummyHead.next;
        }
        return root;
    }
}