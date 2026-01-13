package org.test.feignclienttest;

import lombok.Data;

@Data
public class PostAttributes {
    private Long userId;
    private String title;
    private String body;
}
