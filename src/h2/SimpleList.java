package h2;

public class SimpleList {
	
	public Node head;

	public SimpleList() {
		this.head = new Node(Integer.MIN_VALUE); 
	}

	public Node getFirst() {
		return this.head.next; 
	}

	public Node getLast() {
		Node current = this.head.next;

		if (current == null) {
			return null;
		}

		while (current.next != null) { 
			current = current.next;
		}

		return current;
	}

	public void append(int newValue) {
		Node newNode = new Node(newValue);
		Node current = this.head;
        
		while (current.next != null) { 
			current = current.next;
		}
		current.next = newNode; 
	}

	public Node findFirst(int value) {
		Node current = this.head.next;

		while (current != null) {
			if (current.value == value) { 
				return current;
			}
			current = current.next;
		}

		return null;
	}

	public boolean insertAfter(int preValue, int newValue) {
		Node predecessor = findFirst(preValue);

		if (predecessor == null) {
			return false;
		}

		Node newNode = new Node(newValue);
        
		newNode.next = predecessor.next;
		predecessor.next = newNode;

		return true;
	}

	public boolean delete(int value) {

		Node current = this.head;

		while (current.next != null) {

			if (current.next.value == value) {

				Node nodeAfterDeleted = current.next.next;
				
				current.next = nodeAfterDeleted;
				return true;
			}

			current = current.next;
		}

		return false;
	}
    
	public String toString() {
		StringBuilder sb = new StringBuilder();
		Node current = this.head.next;

		while (current != null) {
			sb.append(current.value);
			if (current.next != null) {
				sb.append(", ");
			}
			current = current.next;
		}
		return sb.toString();
	}
}