package orientation_task_2_1;

import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;

public class EventList {
    private PriorityQueue<Event> queue;
    public EventList() {
        queue = new PriorityQueue<>();
    }

    public void addEvent(Event e){
        queue.add(e);
    }

    public Event getNextEvent(){
        return queue.poll(); // removes and returns earliest event
    }

    public boolean isEmpty(){
        return queue.isEmpty();
    }

    // To print events in order, copy to a list and sort
    public void printEvents(){
        List<Event> copy = new ArrayList<>(queue);
        copy.sort(null); // sort using natural order (compareTo)
        for(Event e : copy) {
            System.out.println(e);
        }
    }
}
