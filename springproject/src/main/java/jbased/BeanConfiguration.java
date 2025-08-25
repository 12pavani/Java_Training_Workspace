package jbased;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfiguration {
	@Bean
	public Account getAccount() {
		Account acn = new Account();
		acn.setAcno(123456);
		acn.setCustName("Pavani");
		acn.setBalance(12000);
//		return new Account();
		return acn;
	}
}
