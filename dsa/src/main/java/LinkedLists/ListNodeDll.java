package LinkedLists;

public class ListNodeDll {
    int data;
    ListNodeDll next;
    ListNodeDll prev;
    public ListNodeDll(int data){
        this.data = data;
    }
    public ListNodeDll(int data,ListNodeDll next,ListNodeDll prev){
        this.data = data;
        this.next = next;
        this.prev = prev;
    }

    public int getData() {
        return data;
    }

    public void setData(int data) {
        this.data = data;
    }

    public ListNodeDll getNext() {
        return next;
    }

    public void setNext(ListNodeDll next) {
        this.next = next;
    }

    public ListNodeDll getPrev() {
        return prev;
    }

    public void setPrev(ListNodeDll prev) {
        this.prev = prev;
    }
}
