import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Queue queue = new Queue();
        Stack stack = new Stack();
        String word;
        System.out.print("Enter a word: ");
        word = scanner.nextLine();
        int n = word.length();

        char [] letters = word.toCharArray();
        int i = 0;
        while (i < n){
            stack.push(letters[i]);
            queue.enqueue(letters[i]);
            i++;
        }

        boolean result = true;
        while (!stack.isEmpty()){
            if(stack.pop() != queue.dequeue()){
                result = false;
                break;
            }
        }
        if(result){
            System.out.println(word +" is palindrome");
        }
        else{
            System.out.println(word + " is not palindrome");
        }

    }
}