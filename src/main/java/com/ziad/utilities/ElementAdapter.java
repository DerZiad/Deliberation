package com.ziad.utilities;

import java.lang.reflect.Type;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import com.ziad.models.Element;

public class ElementAdapter implements JsonSerializer<Element> {

	@Override
	public JsonElement serialize(Element src, Type typeOfSrc, JsonSerializationContext context) {
		JsonObject jsonObject = new JsonObject();
		jsonObject.addProperty("id_element", src.getId_element());
		jsonObject.addProperty("id_module", src.getModule().getId_module());
		jsonObject.addProperty("element_label", src.getElement_label());
		jsonObject.addProperty("validation", src.getValidation());
		jsonObject.addProperty("coefficient", src.getCoefficient());
		return jsonObject;
	}

}
