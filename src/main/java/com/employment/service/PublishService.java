package com.employment.service;

import com.employment.emptity.Publish;

import java.util.List;

public interface PublishService {
    List<Publish> findAll();

    List<Publish> findByConditions(Integer userId, Integer positionId);

    int save(Publish publish);

    int delete(Integer userId, Integer positionId);
}