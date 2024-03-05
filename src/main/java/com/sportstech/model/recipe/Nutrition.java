package com.sportstech.model.recipe;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.StringUtils;

import com.fasterxml.jackson.annotation.JsonView;
import com.sportstech.config.common.BeanHandler;
import com.sportstech.config.jsonview.Views;
import com.sportstech.config.request.Patchable;
import com.sportstech.config.util.AuthUtil;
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
import jakarta.persistence.Transient;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "recipe_nutrition")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Nutrition {

	@Id
	@Column(name = "id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@JsonView(value = { Views.Base.class })
	private Long id;

	@Column(name = "calorie")
	@JsonView(value = { Views.Base.class })
	@Patchable
	private Long calorie;

	@Column(name = "protein")
	@JsonView(value = { Views.Base.class })
	@Patchable
	private Long protein;

	@Column(name = "carbohydrates")
	@JsonView(value = { Views.Base.class })
	@Patchable
	private Long carbohydrates;

	@Column(name = "fat")
	@JsonView(value = { Views.Base.class })
	@Patchable
	private Long fat;

	@Column(name = "dietary_fibre")
	@JsonView(value = { Views.Base.class })
	@Patchable
	private Long dietaryFibre;

	@Builder.Default
	@OneToMany(cascade = { CascadeType.ALL })
	@JoinTable(name = "nutrition_info_translation", joinColumns = {
			@JoinColumn(name = "nutrition_id") }, inverseJoinColumns = { @JoinColumn(name = "translation_id") })
	@JsonView(value = { Views.Base.class })
	@Patchable
	private List<Translation> nutritionInfoTranslation = new ArrayList<Translation>();

	@Transient
	@JsonView(value = { Views.Base.class })
	private String info;

	public String getInfo() {
		AuthUtil authUtil = BeanHandler.getBean(AuthUtil.class);
		Translation translated = getNutritionInfoTranslation().stream()
				.filter(translation -> StringUtils.equals(translation.getLanguage(), authUtil.getLanguage())).findFirst()
				.orElse(new Translation());
		return translated.getText();
	}

}
