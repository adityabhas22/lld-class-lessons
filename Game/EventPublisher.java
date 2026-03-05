import java.util.ArrayList; 
import java.util.List;
class EventPublisher {
    private List<IUpdate> updates = new ArrayList<>();
    public void subscribe(IUpdate update) {
        updates.add(update);
    }
    public void unsubscribe(IUpdate update) {
        updates.remove(update);
    }
    public void update() {
        for (IUpdate update : updates) {
            update.update();
        }
    }
}