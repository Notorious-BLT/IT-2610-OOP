package practice1;

public class BreakStack {
    public static void main(String[] args) {
        History history = new History();
        NumberStack stack = new NumberStack("A", history);

        stack.push(1);
        stack.push(2);
        stack.push(3);

        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.pop());

        System.out.println(history.getLast());
        System.out.println(history.getCount());
    }
}