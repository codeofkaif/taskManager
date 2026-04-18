package com.taskManager.taskManagerAPI.service;

import com.taskManager.taskManagerAPI.dto.taskDto;
import com.taskManager.taskManagerAPI.entity.task;
import com.taskManager.taskManagerAPI.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.modelmapper.internal.bytebuddy.implementation.bytecode.Throw;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class taskImp implements TaskServices {
    public final TaskRepository taskRepository;
    public final ModelMapper modelMapper;
    @Override
    public taskDto getAllTaskList() {
        List<task> tasks =taskRepository.findAll();
        return modelMapper.map(tasks, taskDto.class);
    }

    @Override
    public taskDto getTaskById(Long id) {
        task ts = taskRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Student not found by id"));
        return modelMapper.map(ts , taskDto.class);
    }

    @Override
    public void deleteTask(Long id) {
       if(!taskRepository.existsById(id)){
           throw new IllegalArgumentException("student not Exist by id"+id);
       }
       taskRepository.deleteById(id);


    }


}
