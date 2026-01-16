package com.enna.editor;

import java.beans.PropertyEditorSupport;

public class IntEditor extends PropertyEditorSupport {
	@Override
	public void setAsText(String text) {
		int i=Integer.parseInt(text);
		super.setValue(i*100);
	}
}
