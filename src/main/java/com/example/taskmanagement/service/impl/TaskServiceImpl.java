package com.example.taskmanagement.service.impl;

import com.example.taskmanagement.dto.TaskDto;
import com.example.taskmanagement.dto.TaskRequest;
import com.example.taskmanagement.exception.ResourceNotFoundException;
import com.example.taskmanagement.mapper.TaskMapper;
import com.example.taskmanagement.model.Task;
import com.example.taskmanagement.model.TaskStatus;
import com.example.taskmanagement.model.User;
import com.example.taskmanagement.repository.TaskRepository;
import com.example.taskmanagement.repository.UserRepository;
import com.example.taskmanagement.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;
    private final TaskMapper taskMapper;

    @Override
    @Transactional
    public TaskDto createTask(TaskRequest taskRequest) {
        Task task = taskMapper.toEntity(taskRequest);
        
        if (taskRequest.getAssignedUserIds() != null && !taskRequest.getAssignedUserIds().isEmpty()) {
            Set<User> assignedUsers = userRepository.findAllByIdIn(taskRequest.getAssignedUserIds());
            task.setAssignedUsers(new HashSet<>(assignedUsers));
        }
        
        Task savedTask = taskRepository.save(task);
        return taskMapper.toDto(savedTask);
    }

    @Override
    @Transactional(readOnly = true)
    public List<TaskDto> getAllTasks() {
        List<Task> tasks = taskRepository.findAll();
        return tasks.stream()
                .map(taskMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public TaskDto getTaskById(Long id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found with id: " + id));
        return taskMapper.toDto(task);
    }

    @Override
    @Transactional
    public TaskDto updateTask(Long id, TaskRequest taskRequest) {
        Task existingTask = taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found with id: " + id));
        
        // Update task fields
        taskMapper.updateTaskFromRequest(existingTask, taskRequest);
        
        // Update assigned users if provided
        if (taskRequest.getAssignedUserIds() != null) {
            Set<User> assignedUsers = userRepository.findAllByIdIn(taskRequest.getAssignedUserIds());
            existingTask.setAssignedUsers(new HashSet<>(assignedUsers));
        }
        
        Task updatedTask = taskRepository.save(existingTask);
        return taskMapper.toDto(updatedTask);
    }

    @Override
    @Transactional
    public void deleteTask(Long id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found with id: " + id));
        taskRepository.delete(task);
    }

    @Override
    @Transactional
    public TaskDto updateTaskStatus(Long id, String statusStr) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found with id: " + id));
        
        try {
            TaskStatus status = TaskStatus.valueOf(statusStr.toUpperCase());
            task.setStatus(status);
            Task updatedTask = taskRepository.save(task);
            return taskMapper.toDto(updatedTask);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid task status: " + statusStr);
        }
    }

    @Override
    @Transactional
    public TaskDto assignTaskToUsers(Long id, List<Long> userIds) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found with id: " + id));
        
        Set<User> users = userRepository.findAllByIdIn(new HashSet<>(userIds));
        task.setAssignedUsers(users);
        
        Task updatedTask = taskRepository.save(task);
        return taskMapper.toDto(updatedTask);
    }

    @Override
    @Transactional(readOnly = true)
    public List<TaskDto> getTasksByCategory(String category) {
        List<Task> tasks = taskRepository.findByCategory(category);
        
        return tasks.stream()
                .map(taskMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<TaskDto> getAllTasksInSystem() {
        List<Task> tasks = taskRepository.findAll();
        return tasks.stream()
                .map(taskMapper::toDto)
                .collect(Collectors.toList());
    }
}


