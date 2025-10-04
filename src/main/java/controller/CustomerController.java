package controller;

import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import model.Customer;

@RestController
public class CustomerController {

	final private List<Customer> customers = List.of(
			Customer.builder().id("001").name("Le Thanh Nhan").email("ltnhan@gmail.com").build(),
			Customer.builder().id("002").name("Nhan Le").email("nhanle@gmail.com").build());

	@GetMapping("/hello")
	public ResponseEntity<String> hello() {
		return ResponseEntity.ok("hello is Guest");
	}

	@GetMapping("/customer/all")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<List<Customer>> getCustomerList() {
		return ResponseEntity.ok(this.customers);
	}

	@GetMapping("/customer/{id}")
	@PreAuthorize("hasRole('USER')")
	public ResponseEntity<Customer> getCustomerById(@PathVariable("id") String id) {
		Optional<Customer> found = this.customers.stream().filter(c -> c.getId().equals(id)).findFirst();
		return found.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
	}
}
