package com.sportstech.model.recipe;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.StringUtils;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonProperty.Access;
import com.fasterxml.jackson.annotation.JsonView;
import com.sportstech.config.common.BeanHandler;
import com.sportstech.config.jsonview.Views;
import com.sportstech.config.request.Patchable;
import com.sportstech.config.util.AuthUtil;
import com.sportstech.model.common.AuditEntity;
import com.sportstech.model.common.Translation;
import com.sportstech.model.library.DietClassification;
import com.sportstech.model.library.MealClassification;
import com.sportstech.model.user.persona.NutritionistPersona;

import jakarta.persistence.CascadeType;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "recipe")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class Recipe extends AuditEntity {

	@Id
	@Column(name = "id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@JsonView(value = { Views.Base.class })
	private Long id;

	@Column(name = "name")
	@JsonView(value = { Views.Base.class })
	@Patchable
	private String name;

	@Column(name = "video_url")
	@JsonView(value = { Views.Base.class })
	@Patchable
	private String videoUrl;

	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "nutrition_id")
	@JsonView(value = { Views.Base.class })
	@Patchable
	private Nutrition nutrition;

	@Column(name = "calorie_level")
	@JsonView(value = { Views.Base.class })
	@Patchable
	private String calorieLevel;

	@Column(name = "nutrition_type")
	@JsonView(value = { Views.Base.class })
	@Patchable
	private String nutritionType;

	@Column(name = "total_prep_time")
	@JsonView(value = { Views.Base.class })
	@Patchable
	private Long totalPrepTime;

	@Column(name = "published")
	@JsonView(value = { Views.Base.class })
	@Patchable
	private boolean published;

	@Column(name = "difficulty")
	@JsonView(value = { Views.Base.class })
	@Patchable
	private String difficulty;

	@Builder.Default
	@Column(name = "rated_by_user_count")
	@JsonView(value = { Views.Base.class })
	@Patchable
	private Long ratedByUserCount = 0l;

	@Builder.Default
	@Column(name = "average_rating")
	@JsonView(value = { Views.Base.class })
	@Patchable
	private Double averageRating = 0d;

	@Builder.Default
	@Column(name = "pinned_by_user_count")
	@JsonView(value = { Views.Base.class })
	@Patchable
	private Long pinnedByUserCount = 0l;

	@Column(name = "page_link")
	@JsonView(value = { Views.Base.class })
	@Patchable
	private String pageLink;

	@Builder.Default
	@OneToMany
	@JoinTable(name = "recipe_diet_classification", joinColumns = {
			@JoinColumn(name = "recipe_id") }, inverseJoinColumns = { @JoinColumn(name = "diet_classification_id") })
	@JsonView(value = { Views.Base.class })
	@Patchable
	private List<DietClassification> dietClassifications = new ArrayList<>();

	@Builder.Default
	@OneToMany
	@JoinTable(name = "recipe_meal_classification", joinColumns = {
			@JoinColumn(name = "recipe_id") }, inverseJoinColumns = { @JoinColumn(name = "meal_classification_id") })
	@JsonView(value = { Views.Base.class })
	@Patchable
	private List<MealClassification> mealClassifications = new ArrayList<>();

	@Builder.Default
	@OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
	@JoinColumn(name = "recipe_id")
	@JsonView(value = { Views.Base.class })
	@Patchable
	private List<Ingredient> recipeIngredients = new ArrayList<>();

	@Builder.Default
	@OneToMany(cascade = { CascadeType.ALL }, orphanRemoval = true)
	@JoinTable(name = "recipe_name_translation", joinColumns = { @JoinColumn(name = "recipe_id") }, inverseJoinColumns = {
			@JoinColumn(name = "translation_id") })
	@JsonView(value = { Views.Base.class })
	@Patchable
	private List<Translation> recipeTitleTranslations = new ArrayList<>();

	@Builder.Default
	@OneToMany(cascade = { CascadeType.ALL }, orphanRemoval = true)
	@JoinTable(name = "recipe_description_translation", joinColumns = {
			@JoinColumn(name = "recipe_id") }, inverseJoinColumns = { @JoinColumn(name = "translation_id") })
	@JsonView(value = { Views.Base.class })
	@Patchable
	private List<Translation> recipeDescriptionTranslations = new ArrayList<>();

	@JsonProperty(access = Access.WRITE_ONLY)
	@Builder.Default
	@ManyToMany
	@JoinTable(name = "recipe_nutritionist", joinColumns = { @JoinColumn(name = "recipe_id") }, inverseJoinColumns = {
			@JoinColumn(name = "nutritionist_id") })
	@JsonView(value = { Views.Base.class })
	@Patchable
	private List<NutritionistPersona> nutritionists = new ArrayList<>();

	@Builder.Default
	@OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
	@JoinColumn(name = "recipe_id")
	@JsonView(value = { Views.Base.class })
	@Patchable
	private List<RecipeImage> imageList = new ArrayList<>();

	@Builder.Default
	@OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
	@JoinColumn(name = "recipe_id")
	@JsonView(value = { Views.Base.class })
	@Patchable
	private List<RecipeRelatedVideo> recipeRelatedVideos = new ArrayList<>();

	@Builder.Default
	@OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
	@JoinColumn(name = "recipe_id")
	@JsonView(value = { Views.Base.class })
	@Patchable
	private List<Instruction> recipeInstructions = new ArrayList<>();

	@Builder.Default
	@ElementCollection(fetch = FetchType.LAZY, targetClass = String.class)
	@CollectionTable(name = "recipe_supported_content_access_type", joinColumns = @JoinColumn(name = "recipe_id"))
	@Column(name = "content_access_type")
	@JsonView(value = { Views.Base.class })
	@Patchable
	private List<String> contentAccessTypes = new ArrayList<>();

	@Builder.Default
	@Column(name = "content_access_level")
	@JsonView(value = { Views.Base.class })
	@Patchable
	private Long contentAccessLevel = 0L;

	@Transient
	@JsonView(value = { Views.Base.class })
	private String title;

	@Transient
	@JsonView(value = { Views.Base.class })
	private String description;

	public String getTitle() {
		AuthUtil authUtil = BeanHandler.getBean(AuthUtil.class);
		Translation translated = getRecipeTitleTranslations().stream()
				.filter(translation -> StringUtils.equals(translation.getLanguage(), authUtil.getLanguage())).findFirst()
				.orElse(new Translation());
		return translated.getText();
	}

	public String getDescription() {
		AuthUtil authUtil = BeanHandler.getBean(AuthUtil.class);
		Translation translated = getRecipeDescriptionTranslations().stream()
				.filter(translation -> StringUtils.equals(translation.getLanguage(), authUtil.getLanguage())).findFirst()
				.orElse(new Translation());
		return translated.getText();
	}

}
