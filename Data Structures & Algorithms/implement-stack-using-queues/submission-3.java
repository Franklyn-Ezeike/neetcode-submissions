public class MyStack {
    private Queue<Integer> q1;
    private Queue<Integer> q2;
    private Queue<Integer> temp;


    public MyStack() {
        q1 = new LinkedList<>();
        q2 = new LinkedList<>();
        temp = new LinkedList<>();
    }

    public void push(int x) {
        q1.offer(x);
    }

    public int pop() {
        while(q1.size()>1){
            q2.offer(q1.poll());
        }
        temp = q1;
        q1 = q2;
        q2 = temp;

        return q2.poll();
    }

    public int top() {
         while(q1.size()>1){
            q2.offer(q1.poll());
        }
        temp = q1;
        q1 = q2;
        q2 = temp;
        q1.offer(q2.peek());

        return q2.poll();
    }


    public boolean empty() {
        return q1.isEmpty();
    }
    }
