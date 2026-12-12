package com.ziad.utilities.adapter;

import java.lang.reflect.Type;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import com.ziad.models.AcademicYear;

public class AcademicYearAdapter implements JsonSerializer<AcademicYear>{

	@Override
	public JsonElement serialize(AcademicYear src, Type typeOfSrc, JsonSerializationContext context) {
		JsonObject json_object = new JsonObject();
		json_object.addProperty("academic_year", src.getAcademic_year());
		json_object.addProperty("id_academic_year", src.getId_academic_year());		
		return json_object;
	}

}
