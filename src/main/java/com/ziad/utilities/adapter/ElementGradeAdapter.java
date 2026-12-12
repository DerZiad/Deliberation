package com.ziad.utilities.adapter;

import java.lang.reflect.Type;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import com.ziad.models.ElementGrade;

public class ElementGradeAdapter implements JsonSerializer<ElementGrade>{

	@Override
	public JsonElement serialize(ElementGrade src, Type typeOfSrc, JsonSerializationContext context) {
		JsonObject jsonObject = new JsonObject();
		jsonObject.addProperty("grade",src.getGrade());
		jsonObject.addProperty("state", src.getState());
		jsonObject.addProperty("isValid", src.isValid());
		jsonObject.addProperty("isAbsent", src.isAbsent());
		jsonObject.addProperty("first_name_fr", src.getIdComposed().getStudent().getFirst_name_fr());
		jsonObject.addProperty("last_name_fr", src.getIdComposed().getStudent().getLast_name_fr());
		jsonObject.addProperty("massar_edu", src.getIdComposed().getStudent().getMassar_edu());
		jsonObject.addProperty("label", src.getIdComposed().getElement().getElement_label());
		return jsonObject;
	}

}
