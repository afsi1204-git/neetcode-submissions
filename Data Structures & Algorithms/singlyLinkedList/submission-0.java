class LinkedList {

    class Node {
        int val;
        Node next;

        Node(int val) {
            this.val = val;
            this.next = null;
        }
    }

    Node head;

    public LinkedList() {
        head = null;
    }

    public int get(int index) {
        Node temp = head;

        for (int i = 0; i < index; i++) {
            if (temp == null) return -1;
            temp = temp.next;
        }

        if (temp == null) return -1;

        return temp.val;
    }

    public void insertHead(int val) {
        Node newNode = new Node(val);
        newNode.next = head;
        head = newNode;
    }

    public void insertTail(int val) {
        Node newNode = new Node(val);

        if (head == null) {
            head = newNode;
            return;
        }

        Node temp = head;

        while (temp.next != null) {
            temp = temp.next;
        }

        temp.next = newNode;
    }

    public boolean remove(int index) {
        if (head == null) return false;

        if (index == 0) {
            head = head.next;
            return true;
        }

        Node temp = head;

        for (int i = 0; i < index - 1; i++) {
            if (temp == null) return false;
            temp = temp.next;
        }

        if (temp == null || temp.next == null) {
            return false;
        }

        temp.next = temp.next.next;
        return true;
    }

    public ArrayList<Integer> getValues() {
        ArrayList<Integer> result = new ArrayList<>();

        Node temp = head;

        while (temp != null) {
            result.add(temp.val);
            temp = temp.next;
        }

        return result;
    }
}