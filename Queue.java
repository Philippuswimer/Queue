
public class Queue<T>
{
    Knoten head;
    public Queue()
    {

    }

    public void add(T data){
        if (head == null){
            head = new Knoten(data, null);
        } else{
            Knoten tempKnot = head;
            while(tempKnot.next!=null){
                tempKnot = tempKnot.next;
            }
            tempKnot.setNext(new Knoten(data, null));
        }
    }

    public void pop(){ //lösche vordersten
        if (head!=null){
            head = head.next;
        }
    }

    public T getValueOf(int place){
        Knoten<T> returnvalue = null;
        for(int i = 0;i<place && head!= null;i++){
            returnvalue = head.next;
        }
        if (returnvalue != null){return returnvalue.content;}
        return null;
    }
}