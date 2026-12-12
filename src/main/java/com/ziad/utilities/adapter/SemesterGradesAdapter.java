package com.ziad.utilities.adapter;
import java.lang.reflect.Type;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import com.ziad.models.SemesterGrade;

public class SemesterGradesAdapter implements JsonSerializer<SemesterGrade>{

	@Override
	public JsonElement serialize(SemesterGrade src, Type typeOfSrc, JsonSerializationContext context) {
		JsonObject jsonObject = new JsonObject();
		jsonObject.addProperty("grade",src.getGrade());
		jsonObject.addProperty("state", src.getState());
		jsonObject.addProperty("isValid", src.isValid());
		jsonObject.addProperty("first_name_fr", src.getIdComposed().getStudent().getFirst_name_fr());
		jsonObject.addProperty("last_name_fr", src.getIdComposed().getStudent().getLast_name_fr());
		jsonObject.addProperty("massar_edu", src.getIdComposed().getStudent().getMassar_edu());
		jsonObject.addProperty("module_label", src.getIdComposed().getSemester().getSemester_label());
		return jsonObject;
	}

	

}
