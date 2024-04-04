package com.sportstech.model.recipe.view;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.apache.commons.lang3.StringUtils;

import com.fasterxml.jackson.annotation.JsonIgnore;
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
import com.sportstech.model.recipe.Ingredient;
import com.sportstech.model.recipe.Instruction;
import com.sportstech.model.recipe.Nutrition;
import com.sportstech.model.recipe.RecipeImage;
import com.sportstech.model.recipe.RecipeRelatedVideo;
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
@Table(name = "recipe_view")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class RecipeView extends AuditEntity {

	@Id
	@Column(name = "id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@JsonView(value = { Views.Base.class })
	private Long id;

	@Column(name = "name")
	@JsonView(value = { Views.Base.class })
	private String name;

	@Column(name = "video_url")
	@JsonView(value = { Views.Base.class })
	private String videoUrl;

	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "nutrition_id")
	@JsonView(value = { Views.Base.class })
	private Nutrition nutrition;

	@Column(name = "calorie_level")
	@JsonView(value = { Views.Base.class })
	private String calorieLevel;

	@Column(name = "nutrition_type")
	@JsonView(value = { Views.Base.class })
	private String nutritionType;

	@Column(name = "total_prep_time")
	@JsonView(value = { Views.Base.class })
	private Long totalPrepTime;

	@Column(name = "published")
	@JsonView(value = { Views.Base.class })
	private boolean published;

	@Column(name = "difficulty")
	@JsonView(value = { Views.Base.class })
	private String difficulty;

	@Column(name = "rated_by_user_count")
	@JsonView(value = { Views.Base.class })
	private Long ratedByUserCount;

	@Column(name = "average_rating")
	@JsonView(value = { Views.Base.class })
	private Double averageRating;

	@Column(name = "pinned_by_user_count")
	@JsonView(value = { Views.Base.class })
	private Long pinnedByUserCount;

	@Column(name = "page_link")
	@JsonView(value = { Views.Base.class })
	private String pageLink;

	@Column(name = "pinned_by")
	@JsonView(value = { Views.Base.class })
	private String pinnedBy;

	@Column(name = "rated_by")
	@JsonView(value = { Views.Base.class })
	private String ratedBy;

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

	@JsonIgnore
	@Column(name = "meal_categories")
	private String mealCategories;

	@JsonIgnore
	@Column(name = "diet_categories")
	private String dietCategories;

	@Builder.Default
	@Column(name = "content_access_level")
	private Long contentAccessLevel = 0L;

	@Transient
	@JsonView(value = { Views.Base.class })
	private String title;

	@Transient
	@JsonView(value = { Views.Base.class })
	private String description;

	@Transient
	@JsonView(value = { Views.Base.class })
	private boolean pinned;

	@Transient
	@JsonView(value = { Views.Base.class })
	private boolean rated;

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

	public boolean getPinned() {
		if (getPinnedBy() != null) {
			List<String> pinnedByList = new ArrayList<String>(Arrays.asList(getPinnedBy().split(", ")));
			if (pinnedByList.contains(AuthUtil.getUserPrincipal().getUserId().toString())) {
				pinned = true;
			}
		}
		return pinned;
	}

	public boolean getRated() {
		if (getRatedBy() != null) {
			List<String> ratedByList = new ArrayList<String>(Arrays.asList(getRatedBy().split(", ")));
			if (ratedByList.contains(AuthUtil.getUserPrincipal().getUserId().toString())) {
				rated = true;
			}
		}

		return rated;
	}

}
