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

    public static void levelOrder(Node node) {
        Queue<Node> q = new ArrayDeque<>();
        q.add(node);

        while (q.size() > 0) {
            node = q.remove();
            System.out.print(node.data + " ");

            for (Node child : node.children) {
                q.add(child);
            }

        }

        System.out.println(".");
    }

    // Q. 5 level order linewise genral tree
    public static void LevelOrderLineWise(Node node) {

        if (node == null)
            return;

        Queue<Node> mq = new ArrayDeque<>();
        Queue<Node> cq = new ArrayDeque<>();

        mq.add(node);

        while (mq.size() > 0) {
            node = mq.remove();
            System.out.print(node.data + " ");

            for (Node child : node.children) {
                cq.add(child);
            }

            if (mq.size() == 0) {
                mq = cq;
                cq = new ArrayDeque<>();
                System.out.println();
            }

        }

    }

    // Q. 6 level order linewise zig -zig
    public static void levelOrderLinewiseZigZig(Node node) {
        Stack<Node> ms = new Stack<>();
        ms.push(node);

        Stack<Node> cs = new Stack<>();
        int level = 1;

        while (ms.size() > 0) {
            node = ms.pop();
            System.out.print(node.data + " ");

            if (level % 2 == 1) {
                for (int i = 0; i < node.children.size(); i++) {
                    Node child = node.children.get(i);
                    cs.push(child);
                }
            } else {
                for (int i = node.children.size() - 1; i >= 0; i--) {
                    Node child = node.children.get(i);
                    cs.push(child);
                }
            }

            if (ms.size() == 0) {
                ms = cs;
                cs = new Stack<>();
                level++;
                System.out.println();
            }

        }

    }

    // Q. 7 level order - traversals more approches
    public static void levelOrderLinewise2(Node node) {
        if (node == null)
            return;

        Queue<Node> mq = new ArrayDeque<>();
        mq.add(node);

        while (!mq.isEmpty()) {
            // 1. Count nodes at the current level
            int levelSize = mq.size();

            // 2. Process only the nodes belonging to this level
            for (int i = 0; i < levelSize; i++) {
                Node curr = mq.remove();
                System.out.print(curr.data + " ");

                for (Node child : curr.children) {
                    if (child != null) {
                        mq.add(child);
                    }
                }
            }
            // 3. Print a new line after the entire level is processed
            System.out.println();
        }
    }

    // Q.8 second approach as count 

    public static void levelOrderLinewise3(Node node){
        // base case
        if(node == null){
            return ;
        }

        Queue<Node> mq = new ArrayDeque<>();

        mq.add(node);

        while (mq.size() > 0) {
            int cicl = mq.size();

            for(int i = 0; i < cicl; i++){
                node  = mq.remove();
                System.out.print(node.data + " ");


                for(Node child: node.children){
                    mq.add(child);
                }
            }

            System.out.println();
            
        }
    }


    // Q.9 pair stratergy
    public static class pair{
        Node node;
        int level;

        pair(Node node , int level){
            this.node = node;
            this.level = level;
        }
    }


    public static void levelOrderLinewise4(Node node){
        if(node == null){
            return;
        }

        Queue<pair> mq = new ArrayDeque<>();

        mq.add(new pair(node, 1));

        int level = 1;

        while (mq.size() > 0) {
            pair p = mq.remove();
            if(p.level > level){
                level = p.level;
                System.out.println();
            }
            
            System.out.print(p.node.data + " ");

            for(Node child: p.node.children){
                pair cp = new pair(child, p.level + 1);
                mq.add(cp);
            }
        }

    }

    // Q.10 mirror a genric tree

    public static void mirror(Node node){

        if(node == null){
            return;
        }

        for(Node child: node.children){
            mirror(child);
        }

        Collections.reverse(node.children);
    }

    // Q . 11 removeleave in genric tree
    public static  void removeleves(Node node){

        if(node == null){
            return;
        }

        for(int i = node.children.size() -1; i >= 0; i--){
            Node child = node.children.get(i);
            if(child.children.size() == 0){
                node.children.remove(child);
            }
        }
        for(Node child: node.children){
            removeleves(child);
        }
    }


    // Q. 12 linearsize a genric tree

    public static void linearsize(Node node){
        for(Node child: node.children){
            linearsize(child);
        }

        while (node.children.size() > 1) {
            Node lc = node.children.remove(node.children.size() -1);
            Node sl = node.children.get(node.children.size() -1);
            Node slt = getTailNode(sl);

            slt.children.add(lc);
            
        }
    }

    public static Node getTailNode(Node node){
        while (node.children.size() == 1) {
            node = node.children.get(0);
        }
        return node;
    }

    // Q. 12 linearsize a genric tree second way
    public static Node linearSize2(Node node) {

    if (node.children.size() == 0) {
        return node;
    }

    Node lastChild = node.children.get(node.children.size() - 1);

    Node lastTail = linearSize2(lastChild);

    while (node.children.size() > 1) {

        Node last = node.children.remove(node.children.size() - 1);

        Node secondLast = node.children.get(node.children.size() - 1);

        Node secondLastTail = linearSize2(secondLast);

        secondLastTail.children.add(last);
    }

    return lastTail;
}

    
    public static void main(String[] args) {
        int[] arr = { 10, 20, 50, -1, 60, -1, -1, 30, 70, -1, 80, 110, -1, 120, -1, -1, 90, -1, -1, 40, 100, -1, -1,
                -1 };
        // int[] arr = { 10,20,30,40,60,50};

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

        // Trarsals(root);
        // levelOrder(root);
        // LevelOrderLineWise(root);
        // levelOrderLinewiseZigZig(root);
        // levelOrderLinewise2(root);
        // levelOrderLinewise3(root);
        // levelOrderLinewise4(root);
        // mirror(root);
        // Display(root);
        // removeleves(root);
        // Display(root);
        // linearsize(root);
        linearSize2(root);
        Display(root);

    }

}
