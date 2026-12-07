package com.model;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.*;

import com.main.LibraryCard;

@Entity
@Table(name = "Members")
public class Member {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "member_id")
    private Integer memberId;

    @Column(name = "full_name", nullable = false)
    private String fullName;

    @Column(name = "city")
    private String city;

    @Column(name = "joined_year")
    private int joinedYear;
   
    @OneToOne(
    	    cascade = CascadeType.ALL,
    	    fetch = FetchType.LAZY
    	)
    @JoinColumn(name="cardId")
    private LibraryCard lb;
    
    @OneToMany(mappedBy = "member")
   private List<Loan> loan = new ArrayList<Loan>();
    

    public List<Loan> getLoan() {
		return loan;
	}

	public void setLoan(List<Loan> loan) {
		this.loan = loan;
	}

	public LibraryCard getLb() {
		return lb;
	}
  
	public void setLb(LibraryCard lb) {
		this.lb = lb;
	}

	public void setMemberId(Integer memberId) {
		this.memberId = memberId;
	}

	public Member() {
    }

    public Member(String fullName, String city, int joinedYear) {
        this.fullName = fullName;
        this.city = city;
        this.joinedYear = joinedYear;
    }

    public Integer getMemberId() {
        return memberId;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public int getJoinedYear() {
        return joinedYear;
    }

    public void setJoinedYear(int joinedYear) {
        this.joinedYear = joinedYear;
    }
}