package com.sportstech.model.recipe;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonView;
import com.sportstech.config.jsonview.Views;
import com.sportstech.config.model.BaseEntity;
import com.sportstech.config.request.Patchable;
import com.sportstech.model.common.Translation;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "recipe_related_video")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RecipeRelatedVideo implements BaseEntity {

	@Id
	@Column(name = "id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@JsonView(value = { Views.Base.class })
	private Long id;

	@Column(name = "video_url")
	@JsonView(value = { Views.Base.class })
	@Patchable
	private String videoUrl;

	@Builder.Default
	@OneToMany(cascade = { CascadeType.ALL }, orphanRemoval = true)
	@JoinTable(name = "recipe_related_video_translation", joinColumns = {
			@JoinColumn(name = "recipe_related_video_id") }, inverseJoinColumns = { @JoinColumn(name = "translation_id") })
	@JsonView(value = { Views.CmsSummarized.class })
	@Patchable
	private List<Translation> recipeRelatedVideoTranslation = new ArrayList<>();

}
