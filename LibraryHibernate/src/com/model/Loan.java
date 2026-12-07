package com.model;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
@Entity
@Table(name="Loan")
public class Loan {
@Id
@GeneratedValue(strategy =GenerationType.IDENTITY)
int loanId;
int daysKept;
boolean returned;
@ManyToOne( fetch = FetchType.LAZY)
@JoinColumn(name = "member_id")
Member member;

@ManyToOne(fetch = FetchType.LAZY)
@JoinColumn(name = "book_id")
Book book;
public Book getBook() {
	return book;
}
public void setBook(Book book) {
	this.book = book;
}
public int getLoanId() {
	return loanId;
}
public void setLoanId(int loanId) {
	this.loanId = loanId;
}
public int getDaysKept() {
	return daysKept;
}
public void setDaysKept(int daysKept) {
	this.daysKept = daysKept;
}
public boolean isReturned() {
	return returned;
}
public void setReturned(boolean returned) {
	this.returned = returned;
}
public Member getMember() {
	return member;
}
public void setMember(Member member) {
	this.member = member;
}

	
}
