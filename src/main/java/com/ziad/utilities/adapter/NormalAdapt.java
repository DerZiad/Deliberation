package com.ziad.utilities.adapter;

import java.lang.reflect.Type;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import com.ziad.models.GradeNorm;

public class NormalAdapt implements JsonSerializer<GradeNorm> {

	@Override
	public JsonElement serialize(GradeNorm src, Type typeOfSrc, JsonSerializationContext context) {
		JsonObject grade = new JsonObject();
		grade.addProperty("idElement", src.getElement().getId());
		grade.addProperty("idStudent", src.getIdStudent());
		
		grade.addProperty("element_label", src.getElement().getName());
		grade.addProperty("element_type", src.getElement().getType());
		
		grade.addProperty("first_name_fr", src.getStudent().getFirst_name_fr());
		grade.addProperty("last_name_fr", src.getStudent().getLast_name_fr());
		
		grade.addProperty("validation", src.getValidation());
		grade.addProperty("state", src.getState());
		grade.addProperty("valid", src.isValid());
		grade.addProperty("grade", src.getGrade());
		
		return grade;
	}

}
