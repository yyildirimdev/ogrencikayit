package com.yunus.ogrencikayit.controller;

import com.yunus.ogrencikayit.model.Ogrenci;
import com.yunus.ogrencikayit.service.OgrenciService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ogrenciler")
public class OgrenciController {

    private final OgrenciService ogrenciService;

    public OgrenciController(OgrenciService ogrenciService) {
        this.ogrenciService = ogrenciService;
    }

    @PostMapping
    public Ogrenci kaydet(@RequestBody Ogrenci ogrenci) {
        return ogrenciService.kaydet(ogrenci);
    }

    @GetMapping
    public List<Ogrenci> hepsiniGetir() {
        return ogrenciService.hepsiniGetir();
    }

    @DeleteMapping("/{id}")
    public void sil(@PathVariable Long id) {
        ogrenciService.sil(id);
    }
}