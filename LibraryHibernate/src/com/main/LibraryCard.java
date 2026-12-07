package com.main;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import com.model.Member;

@Entity
@Table(name="LibraryCard")
public class LibraryCard {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)	
int cardId;
	@Column(unique = true)
String cardNumber;
	@OneToOne(mappedBy = "lb")
	private Member me;
	public Member getMe() {
		return me;
	}
	public void setMe(Member me) {
		this.me = me;
	}
	public LibraryCard() {

	}
public LibraryCard(int cardId, String cardNumber, int validYear) {
		super();
		this.cardId = cardId;
		this.cardNumber = cardNumber;
		this.validYear = validYear;
	}
public int getCardId() {
		return cardId;
	}
	public void setCardId(int cardId) {
		this.cardId = cardId;
	}
	public String getCardNumber() {
		return cardNumber;
	}
	public void setCardNumber(String cardNumber) {
		this.cardNumber = cardNumber;
	}
	public int getValidYear() {
		return validYear;
	}
	public void setValidYear(int validYear) {
		this.validYear = validYear;
	}
int validYear;

}
