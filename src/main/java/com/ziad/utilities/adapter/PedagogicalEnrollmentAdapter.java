package com.ziad.utilities.adapter;

import java.lang.reflect.Type;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import com.ziad.models.PedagogicalEnrollment;

public class PedagogicalEnrollmentAdapter implements JsonSerializer<PedagogicalEnrollment>{

	@Override
	public JsonElement serialize(PedagogicalEnrollment src, Type typeOfSrc, JsonSerializationContext context) {
		JsonObject json_object = new JsonObject();
		json_object.addProperty("id_student",src.getId_pedagogical_enrollment().getStudent().getId_student());
		json_object.addProperty("id_element", src.getId_pedagogical_enrollment().getElement().getId_element());
		json_object.addProperty("id_academic_year", src.getAcademic_year().getId_academic_year());
		json_object.addProperty("massar", src.getId_pedagogical_enrollment().getStudent().getMassar_edu());
		json_object.addProperty("student_name", src.getId_pedagogical_enrollment().getStudent().getFirst_name_fr());
		json_object.addProperty("student_firstname", src.getId_pedagogical_enrollment().getStudent().getFirst_name_fr());
		json_object.addProperty("element_label", src.getId_pedagogical_enrollment().getElement().getElement_label());
		json_object.addProperty("valid", src.isValid());
		json_object.addProperty("enrollment_type", src.getEnrollment_type().name());
		json_object.addProperty("year", src.getAcademic_year().getAcademic_year());
		return json_object;
	}

}
