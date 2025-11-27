package com.example.HelloWorld;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class HelloWorldApplication {

	/**
	 * SpringApplication主要做了以下事情---
	 * 1.推断应用的类型是普通的项目还是web项目
	 * 2.查找并加载所有可用初始化器，设置到initializers属性中
	 * 3.找出所有的应用程序监听器，设置到listeners属性中
	 * 4.推断并设置main方法的定义类，找到运行的主类。
	 */
	public static void main(String[] args) {
		SpringApplication.run(HelloWorldApplication.class, args);
	}

}
