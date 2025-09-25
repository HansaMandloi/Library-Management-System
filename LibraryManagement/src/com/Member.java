package com;

import java.util.ArrayList;
import java.util.List;

public class Member {
	private int memberId;
	private String name;
	private List<Book> borrowed = new ArrayList<Book>();
	public Member(int memberId, String name) {
		super();
		this.memberId = memberId;
		this.name = name;
	}
	
	public int getMemberid() {
		return memberId;
	}
	public void borrowBook(Book b) {
		borrowed.add(b);
	}
	public void returnBook(Book b) {
		borrowed.remove(b);
	}
}
