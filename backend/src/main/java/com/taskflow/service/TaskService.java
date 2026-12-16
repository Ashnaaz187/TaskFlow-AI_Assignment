package com.taskflow.service;
import com.taskflow.dto.TaskRequest;
import com.taskflow.model.Task;
import com.taskflow.repository.TaskRepository;
import org.springframework.stereotype.Service;
import java.time.Instant;
import java.util.List;
@Service
public class TaskService {
 private final TaskRepository tasks;
 public TaskService(TaskRepository tasks){this.tasks=tasks;}
 public List<Task> list(String userId){return tasks.findByUserIdOrderByCreatedAtDesc(userId);}
 public Task create(TaskRequest r,String userId){Task t=new Task();t.setUserId(userId);apply(t,r);return tasks.save(t);}
 public Task update(String id,TaskRequest r,String userId){Task t=owned(id,userId);apply(t,r);t.setUpdatedAt(Instant.now());return tasks.save(t);}
 public void delete(String id,String userId){tasks.delete(owned(id,userId));}
 private Task owned(String id,String userId){return tasks.findByIdAndUserId(id,userId).orElseThrow(()->new IllegalArgumentException("Task not found"));}
 private void apply(Task t,TaskRequest r){
  String p=r.priority().toUpperCase(),s=r.status().toUpperCase();
  if(!List.of("LOW","MEDIUM","HIGH").contains(p))throw new IllegalArgumentException("Priority must be LOW, MEDIUM or HIGH");
  if(!List.of("PENDING","IN_PROGRESS","COMPLETED").contains(s))throw new IllegalArgumentException("Status must be PENDING, IN_PROGRESS or COMPLETED");
  t.setTitle(r.title().trim());t.setDescription(r.description());t.setPriority(p);t.setStatus(s);t.setCategory(r.category());t.setDeadline(r.deadline());
 }
}
