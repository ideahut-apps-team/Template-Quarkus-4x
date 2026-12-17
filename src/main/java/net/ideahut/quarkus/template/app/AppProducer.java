package net.ideahut.quarkus.template.app;

import org.eclipse.microprofile.config.Config;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Produces;
import net.ideahut.quarkus.helper.FrameworkHelper;

class AppProducer {
	
	/*
	 * Solusi agar AppProperties tidak perlu ditambahkan annotation @ConfigMapping dan @ConfigGroup di Quarkus 4+
	 */
	@ApplicationScoped
	@Produces
	AppProperties appProperties(Config config) {
		return FrameworkHelper.createConfigBean(AppProperties.class, "config", config);
	}
	
}
