package com.ziad.utilities.adapter;

import java.io.IOException;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.ziad.models.Student;

public class StudentAdapter extends TypeAdapter<Student>{

	@Override
	public void write(JsonWriter out, Student value) throws IOException {
		out.beginObject();
	    out.name("massar").value(value.getMassar_edu());
	    out.name("first_name_fr").value(value.getFirst_name_fr());
	    out.name("last_name_fr").value(value.getLast_name_fr());
	    out.endObject();
			
	}

	@Override
	public Student read(JsonReader in) throws IOException {
		// TODO Auto-generated method stub
		return null;
	}


}
