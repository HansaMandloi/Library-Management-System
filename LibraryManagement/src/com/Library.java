package com;

import java.util.ArrayList;
import java.util.List;

public class Library {
	
	private List<Book> books = new ArrayList<Book>();
	private List<Member> members = new ArrayList<Member>();
	
	public void addBook(Book b) {
		books.add(b);
	}
	public void registerMember(Member m) {
		members.add(m);
	}
	
	public void issueBook(int bookId, int memberId) {
		Book book = books.stream().filter(b->b.getId()==bookId && b.isAvailable()).findFirst().orElse(null);
		Member member = members.stream().filter(m->m.getMemberid() == memberId).findFirst().orElse(null);
		if(book != null && member !=null) {
			book.markIssued();
			member.borrowBook(book);
			System.out.println("Book Issued : "+ book);
		}
		else {
			System.out.println("Issue failed (book unavailable or member not found).");
		}
	}
	
	public void returnBook(int bookId, int memberid) {
		Member member = members.stream().filter(m->m.getMemberid() == memberid).findFirst().orElse(null);
		if(member != null) {
			if(member != null) {
				for(Book b : books) {
					if(b.getId() == bookId && !b.isAvailable()) {
						b.markReturned();
						member.returnBook(b);
						System.out.println("Book returned: "+b);
					}
				}
			}
			System.out.println("Returned failed");
		}
	}
	public void showBooks() {
		books.forEach(System.out::println);
		
	}
}
