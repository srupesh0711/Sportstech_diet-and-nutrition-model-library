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
@Table(name = "recipe_instruction")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Instruction implements BaseEntity {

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
	private File image;

	@Column(name = "video_url")
	@JsonView(value = { Views.Base.class })
	private String videoUrl;

	@Column(name = "order_id")
	@JsonView(value = { Views.Base.class })
	private Long orderId;

	@Column(name = "time_required")
	@JsonView(value = { Views.Base.class })
	private Long timeRequired;

	@Builder.Default
	@OneToMany(cascade = { CascadeType.ALL }, orphanRemoval = true)
	@JoinTable(name = "recipe_instruction_name_translation", joinColumns = {
			@JoinColumn(name = "instruction_id") }, inverseJoinColumns = { @JoinColumn(name = "translation_id") })
	@JsonView(value = { Views.Base.class })
	@Patchable
	private List<Translation> instructionTitleTranslations = new ArrayList<>();

	@Builder.Default
	@OneToMany(cascade = { CascadeType.ALL }, orphanRemoval = true)
	@JoinTable(name = "recipe_instruction_description_translation", joinColumns = {
			@JoinColumn(name = "instruction_id") }, inverseJoinColumns = { @JoinColumn(name = "translation_id") })
	@JsonView(value = { Views.Base.class })
	@Patchable
	private List<Translation> instructionDescriptionTranslations = new ArrayList<>();

	@Transient
	@JsonView(value = { Views.Base.class })
	private String title;

	@Transient
	@JsonView(value = { Views.Base.class })
	private String description;

	public String getTitle() {
		AuthUtil authUtil = BeanHandler.getBean(AuthUtil.class);
		Translation translated = getInstructionTitleTranslations().stream()
				.filter(translation -> StringUtils.equals(translation.getLanguage(), authUtil.getLanguage())).findFirst()
				.orElse(new Translation());
		return translated.getText();
	}

	public String getDescription() {
		AuthUtil authUtil = BeanHandler.getBean(AuthUtil.class);
		Translation translated = getInstructionDescriptionTranslations().stream()
				.filter(translation -> StringUtils.equals(translation.getLanguage(), authUtil.getLanguage())).findFirst()
				.orElse(new Translation());
		return translated.getText();
	}

}
