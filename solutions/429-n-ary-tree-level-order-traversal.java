import java.util.*;

class Solution {
    public List<List<Integer>> levelOrder(Node root) {
        List<List<Integer>> result = new ArrayList<>();
        if (root == null) {
            return result;
        }
        
        Queue<Node> queue = new LinkedList<>();
        queue.offer(root);
        
        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            List<Integer> currentLevel = new ArrayList<>();
            
            for (int i = 0; i < levelSize; i++) {
                Node currentNode = queue.poll();
                currentLevel.add(currentNode.val);
                
                if (currentNode.children != null) {
                    for (Node child : currentNode.children) {
                        if (child != null) {
                            queue.offer(child);
                        }
                    }
                }
            }
            result.add(currentLevel);
        }
        
        return result;
    }
}