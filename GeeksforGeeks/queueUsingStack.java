class myQueue {

    // Initialize your data members
    Stack<Integer> ms=new Stack<>();
    Stack<Integer> hs=new Stack<>();
    void enqueue(int x) {
        // Implement enqueue operation
        ms.push(x);
    }

    void dequeue() {
        // Implement dequeue operation
        if(ms.empty()){
            return ;
        }while(!ms.empty()){
            hs.push(ms.peek());
            ms.pop();
        }hs.pop();
        while(!hs.empty()){
            ms.push(hs.peek());
            hs.pop();
        }
    }

    int front() {
        // Implement front operation
        if(ms.empty()){
            return -1;
        }while(!ms.empty()){
            hs.push(ms.peek());
            ms.pop();
        }int data=hs.peek();
        while(!hs.empty()){
            ms.push(hs.peek());
            hs.pop();
        }
    return data;
    }

    int size() {
        // Implement size operation
        return ms.size();
    }
}
