package in.stproject.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import in.stproject.constants.AppConstants;
import in.stproject.model.Order;

@Service
public class OrderService {

	@Autowired
	private KafkaTemplate<String, Order> kafkaTemplate;
	
	public String addMsg(Order order) {
		
		// Public Message to kafka topic
		kafkaTemplate.send(AppConstants.TOPIC, order);
		
		return "Msg published to Kafka topic";
		
	}
	
}
