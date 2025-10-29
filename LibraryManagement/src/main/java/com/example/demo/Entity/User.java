package com.example.demo.Entity;

import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "library_user")
public class User {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int uId;
	private String name;
	private String mobileNo;
	private String address;

	@ManyToMany(cascade = CascadeType.ALL)
	@JoinTable(name = "user_book", joinColumns = @JoinColumn(referencedColumnName = "uId"), inverseJoinColumns = @JoinColumn(referencedColumnName = "bId"))

	private Set<Book> book;

}
