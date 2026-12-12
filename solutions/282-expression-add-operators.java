import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<String> addOperators(String num, int target) {
        List<String> result = new ArrayList<>();
        if (num == null || num.length() == 0) {
            return result;
        }
        dfs(result, new StringBuilder(), num, target, 0, 0, 0);
        return result;
    }

    private void dfs(List<String> result, StringBuilder path, String num, int target, int index, long eval, long multed) {
        if (index == num.length()) {
            if (eval == target) {
                result.add(path.toString());
            }
            return;
        }

        for (int i = index; i < num.length(); i++) {
            if (i != index && num.charAt(index) == '0') {
                break;
            }
            long curr = Long.parseLong(num.substring(index, i + 1));
            int len = path.length();
            if (index == 0) {
                dfs(result, path.append(curr), num, target, i + 1, curr, curr);
                path.setLength(len);
            } else {
                dfs(result, path.append("+").append(curr), num, target, i + 1, eval + curr, curr);
                path.setLength(len);

                dfs(result, path.append("-").append(curr), num, target, i + 1, eval - curr, -curr);
                path.setLength(len);

                dfs(result, path.append("*").append(curr), num, target, i + 1, eval - multed + multed * curr, multed * curr);
                path.setLength(len);
            }
        }
    }
}