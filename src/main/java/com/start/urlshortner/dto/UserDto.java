package com.start.urlshortner.dto;

import java.util.List;

import lombok.Data;

@Data
public class UserDto {
    private String userName;
    private String email;
    private String firstName;
    private String lastName;
    private String gender;
    private List<UrlDto> urls;
}
