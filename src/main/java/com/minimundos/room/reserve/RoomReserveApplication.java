package com.minimundos.room.reserve;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
public class RoomReserveApplication {
	public static void main(String[] args) {
		SpringApplication.run(RoomReserveApplication.class, args);
	}
}
