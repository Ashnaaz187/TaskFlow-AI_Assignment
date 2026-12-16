package com.taskflow.model;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.Instant;
import java.time.LocalDate;
@Document(collection="tasks")
public class Task {
 @Id private String id;
 private String userId, title, description, category, priority, status;
 private LocalDate deadline;
 private Instant createdAt=Instant.now(), updatedAt=Instant.now();
 public Task() {}
 public String getId(){return id;} public void setId(String id){this.id=id;}
 public String getUserId(){return userId;} public void setUserId(String v){userId=v;}
 public String getTitle(){return title;} public void setTitle(String v){title=v;}
 public String getDescription(){return description;} public void setDescription(String v){description=v;}
 public String getCategory(){return category;} public void setCategory(String v){category=v;}
 public String getPriority(){return priority;} public void setPriority(String v){priority=v;}
 public String getStatus(){return status;} public void setStatus(String v){status=v;}
 public LocalDate getDeadline(){return deadline;} public void setDeadline(LocalDate v){deadline=v;}
 public Instant getCreatedAt(){return createdAt;} public void setCreatedAt(Instant v){createdAt=v;}
 public Instant getUpdatedAt(){return updatedAt;} public void setUpdatedAt(Instant v){updatedAt=v;}
}
