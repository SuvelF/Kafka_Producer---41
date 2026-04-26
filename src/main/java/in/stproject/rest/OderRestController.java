package in.stproject.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import in.stproject.model.Order;
import in.stproject.service.OrderService;

@RestController
public class OderRestController {

	@Autowired
	private OrderService orderService;
	
	@PostMapping("/order")
	public String createOrder(@RequestBody Order order) {
		String msg = orderService.addMsg(order);
		
		return msg;
	}
	
}
