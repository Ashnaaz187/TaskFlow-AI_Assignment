package com.taskflow.controller;
import com.taskflow.service.MockAiService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
@RestController @RequestMapping("/api/ai")
public class AiController {
 private final MockAiService ai;
 public AiController(MockAiService ai){this.ai=ai;}
 public record AiRequest(@NotBlank String title,String details){}
 @PostMapping("/breakdown") public Map<String,Object> breakdown(@Valid @RequestBody AiRequest r){return ai.breakdown(r.title(),r.details());}
 @PostMapping("/description") public Map<String,Object> description(@Valid @RequestBody AiRequest r){return ai.description(r.title());}
}
