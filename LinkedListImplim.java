public class LinkedListImplim {

    static class Node {
        int data;
        Node next;

        Node(int d) {
            this.data = d;
            this.next = null;
        }
    }

    static Node addAtHead(Node head, int value) {
        Node newNode = new Node(value);
        newNode.next = head;
        return newNode;
    }

    static Node addAtTail(Node head, int d) {
        if (head == null)
            return new Node(d);

        Node temp = head;

        while (temp.next != null) {
            temp = temp.next;
        }

        temp.next = new Node(d);
        return head;
    }

    static Node addAtPos(Node head, int val, int pos) {

        if (pos == 1)
            return addAtHead(head, val);

        Node temp = head;

        for (int i = 1; i < pos - 1 && temp != null; i++) {
            temp = temp.next;
        }

        if (temp == null)
            return head;

        Node newNode = new Node(val);
        newNode.next = temp.next;
        temp.next = newNode;

        return head;
    }

    static Node deleteAtPos(Node head, int pos) {

        if (head == null)
            return null;

        if (pos == 1)
            return head.next;

        Node temp = head;

        for (int i = 1; i < pos - 1 && temp.next != null; i++) {
            temp = temp.next;
        }

        if (temp.next != null)
            temp.next = temp.next.next;

        return head;
    }

    static Node deleteHead(Node head) {
        if (head == null)
            return null;

        return head.next;
    }

    static Node deleteAtTail(Node head) {

        if (head == null || head.next == null)
            return null;

        Node temp = head;

        while (temp.next.next != null) {
            temp = temp.next;
        }

        temp.next = null;

        return head;
    }

    static Node deleteWithData(Node head, int key) {

        if (head == null)
            return null;

        if (head.data == key)
            return head.next;

        Node temp = head;

        while (temp.next != null && temp.next.data != key) {
            temp = temp.next;
        }

        if (temp.next != null) {
            temp.next = temp.next.next;
        }

        return head;
    }

    static Node updateNodeAtData(Node head, int data, int newData) {

        Node temp = head;

        while (temp != null && temp.data != data) {
            temp = temp.next;
        }

        if (temp != null) {
            temp.data = newData;
        }

        return head;
    }

    static void printList(Node head) {

        Node temp = head;

        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }

        System.out.println("null");
    }

    static boolean detectCycle(Node head) {

        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {

            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast)
                return true;
        }

        return false;
    }
    static Node reverse(Node head){
    	if(head== null) return null;
	Node prev= null;
	Node curr= head;
	Node next;
	while(curr!= null){
		next= curr.next;
		curr.next= prev;
		prev= curr;
		curr= next;
	}
	return prev;
    }

    static Node addLList(Node head1, Node head2){
	
	if(head1== null && head2== null) return null;

	if(head1== null) return head2;
	if(head2== null) return head1;

	Node temp1= reverse(head1);
	Node temp2= reverse(head2);
	
	int carry=0;
	Node ans= new Node(-1);
	while(temp1!= null && temp2!= null){
		
		int sum= temp1.data+ temp2.data+ carry;
		Node newNode= new Node(sum%10);
		
		carry= sum/10;

		newNode.next= ans.next;
		ans.next= newNode;
		temp1= temp1.next;
		temp2= temp2.next;
	}
	while(temp1!= null){
		Node newNode= new Node(temp1.data);
		newNode.next= ans.next;
		ans.next= newNode;
		temp1= temp1.next;
	}

	while(temp2!= null){
		Node newNode= new Node(temp2.data);
		newNode.next= ans.next;
		ans.next= newNode;
		temp2= temp2.next;
	}

	if(carry!= 0){
		Node newNode= new Node(carry);
		newNode.next= ans.next;
		ans.next= newNode;
	}
	
	return ans.next;
    }
    

    public static void main(String[] args) {

        Node head = new Node(10);

        head = addAtTail(head, 20);
        head = addAtTail(head, 30);
        head = addAtPos(head, 25, 3);

        printList(head);
	
	Node head1= new Node(7);
	head1= addAtTail(head1, 4);
	head1= addAtTail(head1, 3);

	
	Node head2= new Node(6);
	head2= addAtTail(head2, 8);
	head2= addAtTail(head2, 9);

	

	printList(head1);
	printList(head2);

	Node head3= addLList(head1, head2);
	printList(head3);

	//System.out.println("Cycle Present: " + detectCycle(head));
    }
}
