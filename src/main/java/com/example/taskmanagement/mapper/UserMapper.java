package com.example.taskmanagement.mapper;

import com.example.taskmanagement.dto.UserSummaryDto;
import com.example.taskmanagement.model.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

@Mapper(componentModel = "spring")
public interface UserMapper {
    
    @Named("userToSummary")
    @Mapping(target = "id", source = "id")
    @Mapping(target = "name", source = "name")
    @Mapping(target = "email", source = "email")
    UserSummaryDto toSummaryDto(User user);
}


