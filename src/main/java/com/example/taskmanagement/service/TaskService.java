package com.example.taskmanagement.service;

import com.example.taskmanagement.dto.TaskDto;
import com.example.taskmanagement.dto.TaskRequest;

import java.util.List;

public interface TaskService {
    TaskDto createTask(TaskRequest taskRequest);
    
    List<TaskDto> getAllTasks();
    
    TaskDto getTaskById(Long id);
    
    TaskDto updateTask(Long id, TaskRequest taskRequest);
    
    void deleteTask(Long id);
    
    TaskDto updateTaskStatus(Long id, String status);
    
    TaskDto assignTaskToUsers(Long id, List<Long> userIds);
    
    List<TaskDto> getTasksByCategory(String category);
    
    List<TaskDto> getAllTasksInSystem();
}


