public class Codec {

    public String serialize(TreeNode root) {
        StringBuilder sb = new StringBuilder();
        encode(root, sb);
        return sb.toString();
    }

    private void encode(TreeNode root, StringBuilder sb) {
        if (root == null) {
            sb.append("#,");
            return;
        }

        sb.append(root.val).append(",");
        encode(root.left, sb);
        encode(root.right, sb);
    }

    public TreeNode deserialize(String data) {
        Queue<String> queue = new LinkedList<>(
            Arrays.asList(data.split(","))
        );

        return decode(queue);
    }

    private TreeNode decode(Queue<String> queue) {
        String val = queue.poll();

        if (val.equals("#")) {
            return null;
        }

        TreeNode root = new TreeNode(Integer.parseInt(val));

        root.left = decode(queue);
        root.right = decode(queue);

        return root;
    }
}