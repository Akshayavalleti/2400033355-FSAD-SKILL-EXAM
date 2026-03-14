package com.klu.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klu.model.Restaurant;
import com.klu.repository.RestaurantRepository;

@Service
public class RestaurantService 
{
    @Autowired
    RestaurantRepository repo;

    public Restaurant addRestaurant(Restaurant r)
    {
        return repo.save(r);
    }

    public List<Restaurant> getRestaurants()
    {
        return repo.findAll();
    }
}