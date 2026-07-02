package com.enlr.jiemapi.models;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public abstract class ModelEntity<T> {
    private String id;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

}
