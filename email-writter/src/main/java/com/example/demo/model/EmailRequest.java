package com.example.demo.model;

public class EmailRequest {
	
	private String tone;
	private String subject;
	private String content;
	
	public String getTone() {
		return tone;
	}

	public String getSubject() {
		return subject;
	}

	public void setSubject(String subject) {
		this.subject = subject;
	}

	public String getContent() {
		return content;
	}

	public void setContent(String content) {
		this.content = content;
	}

	public void setTone(String tone) {
		this.tone = tone;
	}
	
	

}
