public class Queue {
    Node front;
    Node rear;
    int size;

    public Queue(){
        front = null;
        rear = null;
        size = 0;
    }
    public void enqueue(char letter){
        Node newLetter = new Node(letter);
        if(isEmpty()){
            front = rear = newLetter;
        }
        else{
            rear.next = newLetter;
            rear = newLetter;
        }
        size++;
    }
    public char dequeue(){
        Node delete = front;
        if(isEmpty()){
            System.out.println("The queue is empty.");
        }
        else{
            front = front.next;
        }
        size--;
        return delete.letter;
    }

    public boolean isEmpty(){
        return size == 0;
    }

}
