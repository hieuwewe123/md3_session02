package org.example.session2.repository;

import org.example.session2.entity.Task;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class TaskRepository {

    private final List<Task> tasks = new ArrayList<>();
    private Long currentId = 11L; // giả sử đã có 10 task giả lập từ trước

    // Constructor giả lập dữ liệu (giữ nguyên như bài trước)
    public TaskRepository() {
        // ... thêm 10 task giả lập nếu chưa có ...
    }

    public List<Task> findAll() {
        return new ArrayList<>(tasks);
    }

    public void save(Task task) {
        if (task.getId() == null) {
            task.setId(currentId++);
        }
        tasks.add(task);
    }

    // ── Thêm các phương thức mới ──

    public Optional<Task> findById(Long id) {
        return tasks.stream()
                .filter(t -> t.getId().equals(id))
                .findFirst();
    }

    public Optional<Task> save(Long id, Task updatedTask) {
        return findById(id).map(existing -> {
            // Cập nhật các trường (có thể dùng BeanUtils.copyProperties nếu muốn)
            if (updatedTask.getTitle() != null) {
                existing.setTitle(updatedTask.getTitle());
            }
            if (updatedTask.getDescription() != null) {
                existing.setDescription(updatedTask.getDescription());
            }
            if (updatedTask.getPriority() != null) {
                existing.setPriority(updatedTask.getPriority());
            }
            if (updatedTask.getAssignedTo() != null) {
                existing.setAssignedTo(updatedTask.getAssignedTo());
            }
            // có thể thêm các trường khác nếu cần

            return existing;
        });
    }


    public Optional<Task> deleteById(Long id) {
        Optional<Task> taskOpt = findById(id);
        taskOpt.ifPresent(tasks::remove);
        return taskOpt;
    }
}