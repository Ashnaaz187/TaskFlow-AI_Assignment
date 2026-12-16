package com.taskflow.controller;
import com.taskflow.dto.TaskRequest;
import com.taskflow.model.Task;
import com.taskflow.repository.UserRepository;
import com.taskflow.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/tasks")
public class TaskController {
 private final TaskService tasks;private final UserRepository users;
 public TaskController(TaskService tasks,UserRepository users){this.tasks=tasks;this.users=users;}
 private String userId(Authentication a){return users.findByEmailIgnoreCase(a.getName()).orElseThrow().getId();}
 @GetMapping public List<Task> list(Authentication a){return tasks.list(userId(a));}
 @PostMapping public Task create(@Valid @RequestBody TaskRequest r,Authentication a){return tasks.create(r,userId(a));}
 @PutMapping("/{id}") public Task update(@PathVariable String id,@Valid @RequestBody TaskRequest r,Authentication a){return tasks.update(id,r,userId(a));}
 @DeleteMapping("/{id}") public void delete(@PathVariable String id,Authentication a){tasks.delete(id,userId(a));}
}
