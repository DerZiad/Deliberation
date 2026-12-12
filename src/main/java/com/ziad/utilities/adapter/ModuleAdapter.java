package com.ziad.utilities.adapter;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import com.ziad.models.CourseModule;
import java.lang.reflect.Type;

public class ModuleAdapter implements JsonSerializer<CourseModule>{
    @Override
    public JsonElement serialize(CourseModule module, Type type, JsonSerializationContext jsc) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("id_program", module.getSemester().getLevel().getProgram().getId_program());
        jsonObject.addProperty("id_module", module.getId_module());
        jsonObject.addProperty("id_semester", module.getSemester().getId_semester());
        jsonObject.addProperty("module_label", module.getModule_label());
        jsonObject.addProperty("validation", module.getValidation());
        jsonObject.addProperty("coefficient", module.getCoefficient());
        jsonObject.addProperty("eliminatory", module.getEliminatory());
        return jsonObject;      
    }
}