
import java.util.*;

public class Main {

    private static class Node {
        int data;
        ArrayList<Node> children = new ArrayList<>();

    }

    public static void Display(Node node) {

        String str = node.data + "->";

        for (Node child : node.children) {
            str += child.data + ",";
        }

        str += ".";

        System.out.println(str);

        for (Node child : node.children) {
            Display(child);
        }

    }

    public static int Size(Node node) {
        if (node == null) {
            return 0;
        }

        int s = 0;

        for (Node child : node.children) {
            int cs = Size(child);
            s = s + cs;
        }
        s = s + 1;
        return s;
    }

    public static int Max(Node node) {

        if (node == null) {
            return Integer.MIN_VALUE;
        }
        int maxVal = node.data;

        for (Node child : node.children) {
            maxVal = Math.max(maxVal, Max(child));
        }

        return maxVal;
    }

    public static int Height(Node node) {

        if (node == null) {
            return -1;
        }

        int ht = -1;
        for (Node child : node.children) {
            int ch = Height(child);
            ht = Math.max(ch, ht);
        }

        ht += 1;
        return ht;
    }

    public static void Trarsals(Node node) {

        if (node == null) {
            return;
        }

        System.out.println("node pre" + node.data);

        for (Node child : node.children) {
            System.out.println("Edge pre" + node.data + "--" + child.data);

            Trarsals(child);
            System.out.println("Edge post" + node.data + "--" + child.data);
        }

        System.out.println("node post" + node.data);
    }

    public static void main(String[] args) {
        int[] arr = { 10, 20, 50, -1, 60, -1, -1, 30, 70, -1, 80, 110, -1, 120, -1, -1, 90, -1, -1, 40, 100, -1, -1,
                -1 };

        Node root = null;

        Stack<Node> st = new Stack<>();

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] == -1) {
                st.pop();
            } else {
                Node t = new Node();
                t.data = arr[i];

                if (st.size() > 0) {
                    st.peek().children.add(t);
                } else {
                    root = t;
                }

                st.push(t);
            }
        }

        // Display(root);
        System.out.println("count of node" + " " + Size(root));
        System.out.println("count of node" + " " + Max(root));
        System.out.println("count of node" + " " + Height(root));

        Trarsals(root);

    }

}
