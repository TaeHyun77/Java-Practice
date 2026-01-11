package com.example.javaPractice;

import com.example.javaPractice.threadlocal.CustomThread;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class JavaPracticeApplication {

	public static void main(String[] args) {
		// SpringApplication.run(JavaPracticeApplication.class, args);

		for (int number = 0; number <= 5; number++) {
			CustomThread ct = new CustomThread(number);
			ct.start(); // run은 start()로 실행
		}
	}
}
