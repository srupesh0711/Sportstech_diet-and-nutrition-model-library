package com.sportstech.model.recipe.mobile;

import java.time.Instant;

import com.fasterxml.jackson.annotation.JsonView;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.sportstech.config.jsonview.Views;
import com.sportstech.config.serializer.InstantMillisecondDeserializer;
import com.sportstech.config.serializer.InstantMillisecondSerializer;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "calorie_calculator")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CalorieCalculator {

	@Id
	@Column(name = "id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@JsonView(value = { Views.Base.class })
	private Long id;

	@JsonSerialize(using = InstantMillisecondSerializer.class)
	@JsonDeserialize(using = InstantMillisecondDeserializer.class)
	@Column(name = "date")
	@JsonView(value = { Views.Base.class })
	private Instant date;

	@Column(name = "user_id")
	@JsonView(value = { Views.Base.class })
	private Long userId;

	@Column(name = "gender")
	@JsonView(value = { Views.Base.class })
	private String gender;

	@Column(name = "height")
	@JsonView(value = { Views.Base.class })
	private Double height;

	@Column(name = "weight")
	@JsonView(value = { Views.Base.class })
	private Double weight;

	@Column(name = "age")
	@JsonView(value = { Views.Base.class })
	private Long age;

	@Column(name = "activity_level")
	@JsonView(value = { Views.Base.class })
	private Long activityLevel;

	@Column(name = "bmi")
	@JsonView(value = { Views.Base.class })
	private Double bmi;

	@Column(name = "bmr")
	@JsonView(value = { Views.Base.class })
	private Double bmr;

	@Column(name = "amr")
	@JsonView(value = { Views.Base.class })
	private Double amr;

}
