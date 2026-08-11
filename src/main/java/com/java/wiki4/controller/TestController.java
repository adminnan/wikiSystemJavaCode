package com.java.wiki4.controller;


import com.java.wiki4.domain.Test;
import com.java.wiki4.service.TestService;
import com.java.wiki4.util.RedisUtil;
import jakarta.annotation.Resource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import redis.clients.jedis.JedisPool;
import redis.clients.jedis.JedisPoolConfig;

import java.util.List;

@RestController
public class TestController {


    private static final Logger LOG = LoggerFactory.getLogger(TestController.class);
    @Resource
    private TestService testService;
    @Value("${test.hello:TEST}")
    private String testHello;
    @GetMapping("/hello")
    public String Hello(){
        return "Hello World！"+testHello;
    }
    @PostMapping("/hello/post")
    public String HelloPost(String name){
        return "Hello World！Post，"+name;
    }

    @GetMapping("/test/list")
    public List<Test> list(){
        return testService.list();
    }

    @RequestMapping("/redis/set/{key}/{value}")
    public String set(@PathVariable Long key,@PathVariable String value){
        JedisPoolConfig poolConfig = new JedisPoolConfig();
        poolConfig.setMaxTotal(100);
        poolConfig.setMaxIdle(10);
        JedisPool jedisPool = new JedisPool(poolConfig, "localhost", 6379);
        RedisUtil redisUtil=new RedisUtil(jedisPool);
        redisUtil.set(key.toString(),value);
        LOG.info("key：{},value：{}",key,value);
        return "success";
    }
    @RequestMapping("/redis/get/{key}")
    public Object get(@PathVariable Long key) {
        JedisPoolConfig poolConfig = new JedisPoolConfig();
        poolConfig.setMaxTotal(100);
        poolConfig.setMaxIdle(10);
        JedisPool jedisPool = new JedisPool(poolConfig, "localhost", 6379);
        RedisUtil redisUtil=new RedisUtil(jedisPool);
        Object object=redisUtil.get(key.toString());
        LOG.info("key: {}, value: {}", key, object);
        return object;
    }
}
