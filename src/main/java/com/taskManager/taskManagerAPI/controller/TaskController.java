package com.taskManager.taskManagerAPI.controller;

import com.taskManager.taskManagerAPI.dto.taskDto;
import com.taskManager.taskManagerAPI.service.TaskServices;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/task")
public class TaskController {
    public final TaskServices taskServices;
    @GetMapping
    public ResponseEntity<taskDto> getAllTaskList(){
        return ResponseEntity.ok(taskServices.getAllTaskList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<taskDto> getTaskById(@PathVariable Long id){
        return ResponseEntity.ok(taskServices.getTaskById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id){
         taskServices.deleteTask(id);
         return ResponseEntity.noContent().build();
    }


}
