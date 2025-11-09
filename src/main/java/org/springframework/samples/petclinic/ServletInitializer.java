package org.springframework.samples.petclinic;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import org.springframework.boot.WebApplicationType;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;

public class ServletInitializer extends SpringBootServletInitializer {

	@Override
	protected SpringApplicationBuilder configure(SpringApplicationBuilder application) {
		return application
			.sources(PetClinicApplication.class)
			.web(WebApplicationType.SERVLET)
			.properties(
				"spring.autoconfigure.exclude=org.springframework.boot.autoconfigure.web.servlet.error.ErrorMvcAutoConfiguration",
				"server.error.whitelabel.enabled=false",
				"spring.main.allow-bean-definition-overriding=true"
			);
	}

	@Override
	public void onStartup(ServletContext servletContext) throws ServletException {
		// WebLogic's API lacks removeFilterRegistration → just log existing filters
		for (String name : servletContext.getFilterRegistrations().keySet()) {
			if (name.toLowerCase().contains("errorpage")) {
				System.out.println("WebLogic pre-registered filter detected: " + name);
			}
		}
		super.onStartup(servletContext);
	}
}
