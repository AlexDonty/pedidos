package com.example.pedidos;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.function.Predicate;

@SpringBootTest
class PedidosApplicationTests {

	@Test
	void contextLoads2() {

		Predicate<String> predicate = s -> s.length() >5;
		boolean r = predicate.test("Java");
		System.out.println(r);
		Assertions.assertFalse(r);
	}

}
