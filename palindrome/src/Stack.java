public class Stack {
    Node top ;
    int size;

    public Stack(){
        size = 0;
        top = null;
    }
    public void push(char letter){
        Node newLetter = new Node(letter);
        if(isEmpty()){
            top = newLetter;
        }
        else{
            newLetter.next = top;
            top = newLetter;
        }
        size++;
    }
    public char pop(){
        Node delete = top;
        if(isEmpty()){
            System.out.println("No letter.");
        }
        else{
            top = top.next;
        }
        size--;
        return delete.letter;
    }






    public boolean isEmpty(){
        return size == 0;
    }

}
