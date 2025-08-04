package com.wtb.javatool.service;

import com.wtb.javatool.entity.Dish;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public interface IDishService {

    /**
     * 添加菜品
     *
     * @param dish
     */
     Integer save(Dish dish);

    /**
     * 修改菜品
     * @param dish
     */
    Integer update(Dish dish);

    /**
     * 列出所有菜品
     *
     * @return
     */
    List<Dish> listAll();

    /**
     * 根据ID删除某个 菜品
     *
     * @return
     */
    Integer delete(Long id);
}