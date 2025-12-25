package com.library.library_management_system.dto;

import lombok.Data;

@Data
public class AuthorBookCount {

    private final String authorName;
    private final Long bookCount;
}
