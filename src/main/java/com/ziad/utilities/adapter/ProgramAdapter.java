package com.ziad.utilities.adapter;

import java.lang.reflect.Type;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import com.ziad.models.Program;

public class ProgramAdapter implements JsonSerializer<Program>{

	@Override
	public JsonElement serialize(Program src, Type typeOfSrc, JsonSerializationContext context) {
		JsonObject json = new JsonObject();
		json.addProperty("id_program", src.getId_program());
		json.addProperty("program_label", src.getProgram_name());
		json.addProperty("id_institution", src.getInstitution().getId_institution());
		return json;
	}

}
