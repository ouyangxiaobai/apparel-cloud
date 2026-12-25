package com.example.feign;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;

/**
 * User: 服装企业云盘
 * Date: 2019/4/12 09:51
 * Desc: RestTemplate方式请求http
 */
@Service
public class MockService {
    private static final String url = "";
    @Autowired
    private RestTemplate restTemplate;

    public String getData(String path){
        return restTemplate.getForObject(url + path, String.class);
    }
}
