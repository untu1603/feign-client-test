package org.test.feignclienttest;

import lombok.Data;

@Data
public class JsonApiResponse<T> {
    private JsonApiData<T> data;
}
