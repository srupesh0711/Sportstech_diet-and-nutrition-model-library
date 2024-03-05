package com.sportstech.model.recipe;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.StringUtils;

import com.fasterxml.jackson.annotation.JsonView;
import com.sportstech.config.common.BeanHandler;
import com.sportstech.config.jsonview.Views;
import com.sportstech.config.model.BaseEntity;
import com.sportstech.config.request.Patchable;
import com.sportstech.config.util.AuthUtil;
import com.sportstech.model.common.File;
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
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "recipe_ingredient")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Ingredient implements BaseEntity {

	@Id
	@Column(name = "id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@JsonView(value = { Views.Base.class })
	private Long id;

	@JoinColumn(name = "unit")
	@JsonView(value = { Views.Base.class })
	@Patchable
	private String unit;

	@Column(name = "quantity")
	@JsonView(value = { Views.Base.class })
	@Patchable
	private String quantity;

	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "image_id", referencedColumnName = "id")
	@JsonView(value = { Views.Base.class })
	@Patchable
	private File image;

	@Builder.Default
	@OneToMany(cascade = { CascadeType.ALL }, orphanRemoval = true)
	@JoinTable(name = "ingredient_name_translation", joinColumns = {
			@JoinColumn(name = "ingredient_id") }, inverseJoinColumns = { @JoinColumn(name = "translation_id") })
	@JsonView(value = { Views.Base.class })
	@Patchable
	private List<Translation> ingredientNameTranslations = new ArrayList<>();

	@Transient
	@JsonView(value = { Views.Base.class })
	private String name;

	public String getName() {
		AuthUtil authUtil = BeanHandler.getBean(AuthUtil.class);
		Translation translated = getIngredientNameTranslations().stream()
				.filter(translation -> StringUtils.equals(translation.getLanguage(), authUtil.getLanguage())).findFirst()
				.orElse(new Translation());
		return translated.getText();
	}

}
