package org.test.feignclienttest;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@Slf4j
@RestController
@RequestMapping("/api/test")
@RequiredArgsConstructor
public class TestFeignController {


    private final PostService postService;


    // Test raw feign
    @GetMapping("/raw/{id}")
    public PostAttributes raw(@PathVariable Long id) {
        log.info("TEST");
        return postService.getPostAsJsonApi(id).getData().getAttributes();
    }


    // Test JSON:API style response
    @GetMapping("/jsonapi/{id}")
    public JsonApiResponse<PostAttributes> jsonApi(@PathVariable Long id) {
        log.info("TEST");
        return postService.getPostAsJsonApi(id);
    }
}
