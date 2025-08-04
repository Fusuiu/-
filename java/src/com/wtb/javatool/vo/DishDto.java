package com.wtb.javatool.vo;

import com.wtb.javatool.entity.Dish;
import io.swagger.annotations.ApiModel;
import lombok.Data;
import lombok.ToString;

import java.math.BigDecimal;

@Data
@ToString
@ApiModel(value = "DishDto",description="菜品dto")
public class DishDto extends Dish {

	/**
	 * 
	 */
	private static final long serialVersionUID = 7992875521541792694L;

	public DishDto(String name, BigDecimal price, String description) {
		super(name, price, description);
	}
	
	public DishDto() {
		super();
	}
}
