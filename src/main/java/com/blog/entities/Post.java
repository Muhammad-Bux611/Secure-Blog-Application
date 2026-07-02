package com.blog.entities;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "posts")
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class Post {

	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private Integer postId;
	@Column(name = "post_title",nullable = false, length = 100)
	private String title;
	@Column(length = 10000)
	private String content;
	private String imageName;
	private Date addDate;
	@ManyToOne
	@JoinColumn(name = "categoryId")
	private Category category;
	@ManyToOne
	@JoinColumn(name = "user_id")
	private Users users;
	@OneToMany(mappedBy = "post",cascade = CascadeType.ALL)
	private Set<Comment> comment = new HashSet<>();
	@Transient
	String	postByCategoryUsingPagination;
	@Transient
	String postByUsersUsingPagination;

}
