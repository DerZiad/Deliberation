package com.ziad.utilities.adapter;

import com.ziad.models.Semester;

import java.lang.reflect.Type;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;

public class SemesterAdapter implements JsonSerializer<Semester>{

	@Override
	public JsonElement serialize(Semester src, Type typeOfSrc, JsonSerializationContext context) {
		JsonObject jsonObject = new JsonObject();
		jsonObject.addProperty("id_program", src.getLevel().getProgram().getId_program());
        jsonObject.addProperty("id_semester", src.getId_semester());
        jsonObject.addProperty("id_level", src.getLevel().getId_level());
        jsonObject.addProperty("semester_label", src.getSemester_label());
        jsonObject.addProperty("validation", src.getValidation());
        jsonObject.addProperty("order", src.getOrder());
        return jsonObject;    
	}

}
