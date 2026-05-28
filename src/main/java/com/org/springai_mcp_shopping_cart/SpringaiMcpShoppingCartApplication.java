package com.org.springai_mcp_shopping_cart;

import com.org.springai_mcp_shopping_cart.tools.ShoppingCartMCPService;
import org.springframework.ai.support.ToolCallbacks;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class SpringaiMcpShoppingCartApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringaiMcpShoppingCartApplication.class, args);
	}

	@Bean
	public List<ToolCallback> shoppingCartToolCallbacks(ShoppingCartMCPService shoppingCartMCPService) {
		return List.of(ToolCallbacks.from(shoppingCartMCPService));
	}

	/*
	*
	*  ToolCallback is a wrapper that allows the AI framework to invoke Java methods as tools.
		User asks AI → "Add item to cart"
		AI detects tool needed
		ToolCallback triggers Java method in service
	*
	*
	* ToolCallbacks.from(shoppingCartMCPService)- This converts  service into tool callbacks.
	* ToolCallbacks.from(...) creates callback wrappers for these methods.
					*When app starts:

				Spring creates ShoppingCartMCPService
				Calls this bean method
				Converts service methods into tool callbacks
				Registers them

				Later:

				User asks chatbot:
				"Add iPhone to cart"

				AI framework:

				Detects matching tool
				Executes callback
				Calls:
	*
	* */

}
