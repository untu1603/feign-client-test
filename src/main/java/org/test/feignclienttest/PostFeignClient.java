package org.test.feignclienttest;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(
        name = "postClient",
        url = "${external.jsonapi.base-url}",
        configuration = org.test.feignclienttest.FeignConfig.class
)
public interface PostFeignClient {


    @GetMapping("/posts/{id}")
    PostAttributes getPostRaw(@PathVariable("id") Long id);
}
