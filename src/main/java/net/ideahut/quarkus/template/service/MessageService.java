package net.ideahut.quarkus.template.service;

import java.util.List;

import net.ideahut.quarkus.message.MessageHandler;
import net.ideahut.quarkus.object.Option;
import tools.jackson.databind.JsonNode;

public interface MessageService extends MessageHandler {
	
	List<Option> getActiveLanguages();
	String getDefaultLanguage();
	
	JsonNode getResource(String type);
	
}
