package com.example.taskmanagement.mapper;

import com.example.taskmanagement.dto.TaskDto;
import com.example.taskmanagement.dto.TaskRequest;
import com.example.taskmanagement.dto.UserSummaryDto;
import com.example.taskmanagement.model.Task;
import com.example.taskmanagement.model.User;
import org.mapstruct.*;

import java.util.Set;

@Mapper(componentModel = "spring", uses = {UserMapper.class})
public interface TaskMapper {
    
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "owner", ignore = true)
    @Mapping(target = "assignedUsers", ignore = true)
    @Mapping(target = "completedAt", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Task toEntity(TaskRequest taskRequest);
    
    @Mapping(target = "owner", source = "owner", qualifiedByName = "userToSummary")
    @Mapping(target = "assignedUsers", source = "assignedUsers", qualifiedByName = "userToSummary")
    TaskDto toDto(Task task);
    
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "owner", ignore = true)
    @Mapping(target = "assignedUsers", ignore = true)
    @Mapping(target = "completedAt", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateTaskFromRequest(
            @MappingTarget Task task,
            TaskRequest taskRequest);
            
}


