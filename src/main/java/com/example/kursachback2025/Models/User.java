package com.example.kursachback2025.Models;

import com.example.kursachback2025.Utils.UtilClasses.Roles;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Cascade;
import org.hibernate.annotations.ColumnDefault;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.io.Serializable;
import java.util.Collection;
import java.util.List;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "user")
public class User implements Serializable,UserDetails {


	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private long id;

	@Column(name = "login",nullable = false,unique = true)
	private String login;

	@JoinColumn(name = "person_info_id",referencedColumnName = "id",nullable = false)
	@OneToOne(fetch = FetchType.EAGER,cascade = CascadeType.ALL)
	private PersonInfo info;

	@Column(name = "password_hash",nullable = false)
	private String passwordHash;

	@ColumnDefault("0")
	@Column(name = "role",nullable = false)
	private Roles role;



	@Override
	public boolean isAccountNonExpired() {
		return true;
	}

	@Override
	public boolean isAccountNonLocked() {
		return true;
	}

	@Override
	public boolean isCredentialsNonExpired() {
		return true;
	}

	@Override
	public boolean isEnabled() {
		return true;
	}

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		return List.of(new SimpleGrantedAuthority(role.toString()));
	}

	@Override
	public String getPassword() {
		return this.passwordHash;
	}

	@Override
	public String getUsername() {
		return this.login;
	}

	public long getId() {
		return this.id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public void setLogin(String login) {
		this.login = login;
	}

	public PersonInfo getInfo() {
		return this.info;
	}

	public void setInfo(PersonInfo info) {
		this.info = info;
	}


	public void setPassword(String passwordHash) {
		this.passwordHash = passwordHash;
	}



}



