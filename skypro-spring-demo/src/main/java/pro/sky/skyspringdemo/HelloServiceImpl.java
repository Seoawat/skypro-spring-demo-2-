package pro.sky.skyspringdemo;

import org.springframework.stereotype.Service;

@Service
public class HelloServiceImpl implements HelloService {

    @Override
    public String hello() {
        return "Hello from service!";
    }

    @Override
    public String answerHello(String name) {
        return "Hello, " + name + "!";
    }
}
