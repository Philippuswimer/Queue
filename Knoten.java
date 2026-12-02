
public class Knoten <T>
{
    T content;
    Knoten next;
    public Knoten(T pContent, Knoten pNext)
    {
     this.content = pContent;
     this.next= pNext;
    }
    public void setNext(Knoten pNext){
        this.next = pNext;
    }
}