package com.yunus.ogrencikayit.repository;

import com.yunus.ogrencikayit.model.Ogrenci;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OgrenciRepository extends JpaRepository<Ogrenci, Long> {
}