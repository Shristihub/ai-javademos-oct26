package com.restaurantapp.dao;

import java.time.LocalDateTime;
import java.util.List;

import com.restaurantapp.model.Restaurant;

public class RestaurantDaoImpl implements IRestaurantDao {

	@Override
	public void addRestaurant(Restaurant restaurant) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void updateRestaurant(int restaurantId, double cost) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public Restaurant findById(int restaurantId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void deleteRestaurant(int restaurantId) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<Restaurant> findAllRestaurants() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Restaurant> findByCuisineLesserCost(String cuisine, double cost) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Restaurant> findByTypeLesserCost(String type, double cost) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Restaurant> findByTime(LocalDateTime availabiltyTime) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Restaurant> findByRatingsAndType(String type, int ratings) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Restaurant> findByCity(String city) {
		// TODO Auto-generated method stub
		return null;
	}

	

}
