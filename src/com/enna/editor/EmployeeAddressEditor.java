package com.enna.editor;

import java.beans.PropertyEditorSupport;

import com.enna.beans.EmployeeAddress;

public class EmployeeAddressEditor extends PropertyEditorSupport {
	@Override
	public void setAsText(String text) {
		String[] values=text.split("-");
		EmployeeAddress eaddr=new EmployeeAddress();
		eaddr.setCity(values[0]);
		eaddr.setCountry(values[1]);
		eaddr.setHno(values[2]);
		eaddr.setState(values[3]);
		eaddr.setStreet(values[4]);
		super.setValue(eaddr);
	}
}
