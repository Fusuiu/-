package com.wtb.javatool.dao;

import com.wtb.javatool.entity.Dish;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface DishMapper {
	/**
	 * 保存菜品实体
	 * @param dish
	 */
	Integer save(Dish dish);
	/**
	 * 查询表中所有菜品数据
	 * @return
	 */
	List<Dish> listAll();
	/**
	 * 根据id删除某个菜品数据
	 * @param id
	 */
	Integer delete(Long id);

	/**
	 * 修改某个菜品数据
	 * @param dish
	 */
	Integer update(Dish dish);
}
