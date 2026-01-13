package org.test.feignclienttest;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class JsonApiData<T> {
    private String type;
    private String id;
    private T attributes;
}
