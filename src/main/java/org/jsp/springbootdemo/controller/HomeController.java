package org.jsp.springbootdemo.controller;

import org.jsp.springbootdemo.dto.User;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {
	@RequestMapping(value="/sign in")
	public String signin() {
		System.out.println("please fill your details");
		return "you have successfully signed in";
	}

	@RequestMapping(value = "/home")
	public String home() {
		return "Welcome To Spring Boot Class, HI";
	}

	@RequestMapping(value = "/hello")
	public String hello() {
		return "How Are You";
	}

	@GetMapping(value = "/sum") // @RequestMapping(value = "/sum", method = RequestMethod.GET)
	public String sum(@RequestParam(name = "n1") int n1, @RequestParam(name = "n2") int n2) {
		return n1 + "+" + n2 + "=" + (n1 + n2);
	}

	@GetMapping("/subtraction")
	public String subtraction(@RequestParam int n1, @RequestParam int n2) {
		return n1 + "-" + n2 + "=" + (n1 - n2);
	}

	@GetMapping("/multiplication")
	public String multiplication(@RequestParam int n1, @RequestParam int n2) {
		return n1 + "*" + n2 + "=" + n1 * n2;
	}

	@GetMapping("/quotient")
	public String quotient(@RequestParam int n1, @RequestParam int n2) {
		return n1 + "/" + n2 + "=" + n1 / n2;
	}

	@GetMapping("/remainder")
	public String remainder(@RequestParam int n1, @RequestParam int n2) {
		return n1 + "%" + n2 + "=" + n1 % n2;
	}

	@GetMapping("/lcm")
	public String lcm(@RequestParam int n1, @RequestParam int n2) {
		int lcm, gcd = 1;
		for (int i = 1; i <= n1 && i <= n2; ++i) {
			if (n1 % i == 0 && n2 % i == 0) {
				gcd = i;
			}
		}
		lcm = (n1 * n2) / gcd;
		return "The L.C.M Of " + n1 + " And " + n2 + " is " + lcm;
	}

	@GetMapping("/gcd")
	public String gcd(@RequestParam int n1, @RequestParam int n2) {
		int gcd = 1;
		for (int i = 1; i <= n1 && i <= n2; i++) {
			if (n1 % i == 0 && n2 % i == 0) {
				gcd = i;
			}
		}
		return "The G.C.D Of " + n1 + " And " + n2 + " is " + gcd;
	}

	@PostMapping(value = "/login") // @RequestMapping(value = "/login", method = RequestMethod.POST)
	public String verrify(@RequestParam long phone, @RequestParam String password) {
		if (phone == 6309778846l && password.equals("shiv@143")) {
			return "Log In Is Successfull";
		} else {
			return "Invalid User Or Password";
		}
	}

	@GetMapping(value = "/table/{n}")
	public String table(@PathVariable int n) {
		String table = "";
		for (int i = 1; i <= 10; i++) {
			table = table + (n + "*" + i + "=" + n * i) + "\n";
		}
		return table;
	}

	@PostMapping("/print")
	public String printDetails(@RequestBody User user) {
		System.out.println("user Id:" + user.getId());
		System.out.println("user Name:" + user.getName());
		System.out.println("user Age:" + user.getAge());
		System.out.println("user Phone:" + user.getPhone());
		System.out.println("user Email:" + user.getEmail());
		System.out.println("user Password:" + user.getPassword());
		return "User Details Are Printed";
	}
}
