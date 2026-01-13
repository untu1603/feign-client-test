package org.test.feignclienttest;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class PostService {


    private final PostFeignClient client;


    public JsonApiResponse<PostAttributes> getPostAsJsonApi(Long id) {
        PostAttributes attr = client.getPostRaw(id);


        JsonApiData<PostAttributes> data = new JsonApiData<>();
        data.setId(id.toString());
        data.setType("post");
        data.setAttributes(attr);


        JsonApiResponse<PostAttributes> res = new JsonApiResponse<>();
        res.setData(data);
        return res;
    }
}
