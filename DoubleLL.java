import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.PriorityQueue;

class DoubleNode extends SingleNode
{
	private DoubleNode prev;
	public DoubleNode(int initialData)
    {
        super(initialData);
	    prev = null;
    }
    public DoubleNode getPrev() { return prev;}
    public void setPrev(DoubleNode newLink) {prev = newLink;}
}

public class DoubleLL extends SingleLL{

	private DoubleNode bidirectionalCursor;
	
	public DoubleLL() { super(); bidirectionalCursor = null;}
	
	public class DoubleLL extends SingleLL
{
	private DoubleNode bidirectionalCursor;
	
	public DoubleLL() { super(); bidirectionalCursor = null;}
	
		public DoubleLL(SingleLL oldList) throws Exception
	{
		oldList.resetCursor();
		if(oldList.isEmpty())
		{
			head = tail = cursor = null;
			bidirectionalCursor = null;
		}
		else
		{
			bidirectionalCursor= new DoubleNode(oldList.getNodeData());
			bidirectionalCursor.setPrev(null);
			head =(SingleNode)bidirectionalCursor;//CAST REQUIRED?
			while(oldList.advanceCursor())
			{   
                
				DoubleNode temp = new DoubleNode(oldList.getNodeData());
                temp.setPrev(bidirectionalCursor);
                bidirectionalCursor.setNext(temp);
                bidirectionalCursor=temp;
				

				
			}
		tail = bidirectionalCursor; //CAST REQUIRED?
		tail.setNext(null);
		bidirectionalCursor = (DoubleNode)head; //CAST REQUIRED?
		cursor = (DoubleNode)head; //CAST REQUIRED?
		}
	}}

	
	public void resetCursorToBack() {
		bidirectionalCursor = (DoubleNode)tail;
		cursor = bidirectionalCursor;
	}
	
	public boolean regressCursor() {
		if (bidirectionalCursor != head) {
			bidirectionalCursor = bidirectionalCursor.getPrev();
			cursor = bidirectionalCursor;
			return true;
		}
		else
			return false;
	}
	/*
	If the List is empty print: "Empty List"
	Otherwise print: "Tail: " + <first value> + "->" + ... + <last value> + " :Head"
	*/
	public static void PrintListBackwards(DoubleLL source) throws Exception
	{
		if (source.isEmpty()) {
        System.out.println("Empty List");
        return;
    }
    source.resetCursorToBack();
    System.out.print("Tail: " + source.getNodeData());
    while (source.regressCursor()) {
        System.out.print("->" + source.getNodeData());
    }
    System.out.println(" :Head");
	}

	
	//The new DoubleLL should have the n largest nodes in the SAME ORDER as the original SingleLL
	public static DoubleLL TopNodes(SingleLL source, int n) throws Exception
	{DoubleLL q4result = new DoubleLL();
    if (n <= 0){ 
		return q4result;}
    if (source.isEmpty()){
		return q4result;} 

    PriorityQueue<Integer[]> checkheap = new PriorityQueue<>((a, b) -> {
        if (a[0] != b[0]) return a[0] - b[0];
        else return b[1] - a[1];
    });

    source.resetCursor();
    int index = 0;
    do {
        int value = source.getNodeData();
        if (checkheap.size() < n) {
            checkheap.offer(new int[]{value, index});
        } 
		else {
            int[] min = checkheap.peek();
            if (value > min[0] || (value == min[0] && index < min[1])) {
                checkheap.poll();
                checkheap.offer(new int[]{value, index});
            }
        }
        index++;
    } 
	while (source.advanceCursor());{

    List<int[]> list = new ArrayList<>();}
    while (!checkheap.isEmpty()) {
        list.add(checkheap.poll());
    }
    Collections.sort(list,(a,b)->a[1]-b[1]);

    for (int[] pair : list) {
        if (q4result.isEmpty()) {
            q4result.Insert(pair[0]);
        } 
		else {
            q4result.resetCursorToBack();
            q4result.Insert(pair[0]);
        }
    }
    return q4result;
		
	}
	
	public static void main(String args[]) throws Exception
	{
		System.out.println("Hello World");
	}
}