package com.yunus.ogrencikayit.service;

import com.yunus.ogrencikayit.model.Ogrenci;
import com.yunus.ogrencikayit.repository.OgrenciRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OgrenciService {

    private final OgrenciRepository ogrenciRepository;

    public OgrenciService(OgrenciRepository ogrenciRepository) {
        this.ogrenciRepository = ogrenciRepository;
    }

    public Ogrenci kaydet(Ogrenci ogrenci) {
        return ogrenciRepository.save(ogrenci);
    }

    public List<Ogrenci> hepsiniGetir() {
        return ogrenciRepository.findAll();
    }

    public void sil(Long id) {
        ogrenciRepository.deleteById(id);
    }
}