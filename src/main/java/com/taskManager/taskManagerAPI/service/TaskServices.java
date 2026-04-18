package com.taskManager.taskManagerAPI.service;

import com.taskManager.taskManagerAPI.dto.taskDto;

public interface TaskServices {
    taskDto getAllTaskList();

    taskDto getTaskById(Long id);

    void deleteTask(Long id);
}
