/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {

        Map<Node, Node> map = new HashMap<>();
        map.put(null, null);
        Node temp = head;
        Node sentinal = new Node(0);
        Node prev = sentinal;
        while(temp != null)
        {
            Node newNode = new Node(temp.val);
            prev.next = newNode;
            map.put(temp, newNode);

            temp = temp.next;
            prev = prev.next;
        }
        Node secondHead = sentinal.next;
        temp = head;
        Node t2 = secondHead;
        while(temp != null)
        {
           Node random = temp.random;
           t2.random  = map.get(random);
           
           

           temp = temp.next;
           t2 = t2.next;
        }
        return secondHead;

        

    }
}
