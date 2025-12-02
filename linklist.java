import java.util.*;

class linklist {
    static class SinglyLinkedList {
        private static class Node {
            int data;
            Node next;

            Node(int data) {
                this.data = data;
            }
        }

        private Node head;
        private int size;

        public void addLast(int data) {
            Node node = new Node(data);
            if (head == null) {
                head = node;
            } else {
                Node cur = head;
                while (cur.next != null) cur = cur.next;
                cur.next = node;
            }
            size++;
        }

        public void addAt(int index, int data) {
            if (index < 0 || index > size) throw new IndexOutOfBoundsException();
            Node node = new Node(data);
            if (index == 0) {
                node.next = head;
                head = node;
            } else {
                Node cur = head;
                for (int i = 0; i < index - 1; i++) cur = cur.next;
                node.next = cur.next;
                cur.next = node;
            }
            size++;
        }

        public boolean deleteFirstOccurrence(int data) {
            if (head == null) return false;
            if (head.data == data) {
                head = head.next;
                size--;
                return true;
            }
            Node cur = head;
            while (cur.next != null && cur.next.data != data) cur = cur.next;
            if (cur.next == null) return false;
            cur.next = cur.next.next;
            size--;
            return true;
        }

        public int indexOf(int data) {
            Node cur = head;
            int idx = 0;
            while (cur != null) {
                if (cur.data == data) return idx;
                cur = cur.next;
                idx++;
            }
            return -1;
        }

        public void reverse() {
            Node prev = null;
            Node cur = head;
            while (cur != null) {
                Node next = cur.next;
                cur.next = prev;
                prev = cur;
                cur = next;
            }
            head = prev;
        }

        public int size() {
            return size;
        }

        public void display() {
            if (head == null) {
                System.out.println("List is empty.");
                return;
            }
            Node cur = head;
            StringJoiner sj = new StringJoiner(" -> ");
            while (cur != null) {
                sj.add(String.valueOf(cur.data));
                cur = cur.next;
            }
            System.out.println(sj.toString());
        }
    }

    public static void printMenu() {
        System.out.println();
        System.out.println("Menu:");
        System.out.println("1. Insert at end");
        System.out.println("2. Insert at position (0-based)");
        System.out.println("3. Delete first occurrence");
        System.out.println("4. Search element");
        System.out.println("5. Display list");
        System.out.println("6. Size");
        System.out.println("7. Reverse list");
        System.out.println("0. Exit");
        System.out.print("Enter choice: ");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SinglyLinkedList list = new SinglyLinkedList();
        boolean running = true;
        while (running) {
            printMenu();
            if (!sc.hasNextInt()) {
                System.out.println("Invalid input. Exiting.");
                break;
            }
            int choice = sc.nextInt();
            switch (choice) {
                case 1 -> {
                    System.out.print("Enter value to insert at end: ");
                    int v = sc.nextInt();
                    list.addLast(v);
                    System.out.println("Inserted " + v);
                }
                case 2 -> {
                    System.out.print("Enter index (0-based): ");
                    int idx = sc.nextInt();
                    System.out.print("Enter value: ");
                    int val = sc.nextInt();
                    try {
                        list.addAt(idx, val);
                        System.out.println("Inserted " + val + " at index " + idx);
                    } catch (IndexOutOfBoundsException ex) {
                        System.out.println("Invalid index.");
                    }
                }
                case 3 -> {
                    System.out.print("Enter value to delete: ");
                    int d = sc.nextInt();
                    boolean removed = list.deleteFirstOccurrence(d);
                    System.out.println(removed ? "Deleted " + d : d + " not found");
                }
                case 4 -> {
                    System.out.print("Enter value to search: ");
                    int s = sc.nextInt();
                    int idx = list.indexOf(s);
                    if (idx >= 0) System.out.println(s + " found at index " + idx);
                    else System.out.println(s + " not found");
                }
                case 5 -> list.display();
                case 6 -> System.out.println("Size: " + list.size());
                case 7 -> {
                    list.reverse();
                    System.out.println("List reversed.");
                }
                case 0 -> {
                    running = false;
                    System.out.println("Exiting.");
                }
                default -> System.out.println("Invalid choice.");
            }
        }
        sc.close();
    }
}