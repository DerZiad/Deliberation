package com.ziad.utilities.adapter;

import java.lang.reflect.Type;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import com.ziad.models.Institution;

public class InstitutionAdapter implements JsonSerializer<Institution>{

	@Override
	public JsonElement serialize(Institution src, Type typeOfSrc, JsonSerializationContext context) {
		JsonObject json = new JsonObject();
		json.addProperty("institution_name", src.getInstitution_name());
		json.addProperty("id_institution", src.getId_institution());
		return json;
	}

}
