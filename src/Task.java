public class Task {
    int id;
    String title;
    boolean done;

    public Task(int id, String title) {
        this.id = id;
        this.title = title;
        this.done = false;
    }
    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public boolean isDone(){
        return done;
    }
    public void markDone(){
        this.done = true;
    }
    @Override
    public String toString() {
        return "[" + (done ? "x" : " ") + "] " + id + ". " + title;
    }

}
