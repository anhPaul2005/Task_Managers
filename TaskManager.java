
import java.util.ArrayList;
import java.util.List;

public class TaskManager {
    private List<Task> tasks = new ArrayList<>();

    
    public void addTask(int id, String title) {
        tasks.add(new Task(id, title));
    }

    
    public void showTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks!");
            return;
        }
        tasks.forEach(System.out::println);
    }

    
    public void updateTask(int id, String newTitle) {
        for (Task t : tasks) {
            if (t.getId() == id) {
                t.setTitle(newTitle);
                System.out.println("Updated!");
                return;
            }
        }
        System.out.println("Task not found!");
    }

    
    public void deleteTask(int id) {
        tasks.removeIf(t -> t.getId() == id);
        System.out.println("Deleted!");
    }
}