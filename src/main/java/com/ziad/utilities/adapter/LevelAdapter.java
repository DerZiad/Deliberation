package com.ziad.utilities.adapter;

import java.lang.reflect.Type;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import com.ziad.models.Level;

public class LevelAdapter implements JsonSerializer<Level> {

	@Override
	public JsonElement serialize(Level src, Type typeOfSrc, JsonSerializationContext context) {
		JsonObject json = new JsonObject();
		json.addProperty("id_level", src.getId_level());
		json.addProperty("id_program", src.getProgram().getId_program());
		json.addProperty("level_label", src.getLevel_label());
		json.addProperty("validation", src.getValidation());
		return json;
	}

}
