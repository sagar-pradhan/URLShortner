package com.start.urlshortner.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.start.urlshortner.model.Url;

public interface UrlRepository extends JpaRepository<Url, Long> {

}
