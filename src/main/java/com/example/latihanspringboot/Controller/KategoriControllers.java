package com.example.latihanspringboot.Controller;

import com.example.latihanspringboot.Models.Kategori;
import com.example.latihanspringboot.Models.User;
import com.example.latihanspringboot.Repo.KategoriRepo;
import com.example.latihanspringboot.Repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
public class KategoriControllers {

    @Autowired
    private KategoriRepo KategoriRepo;


    @Autowired
    private UserRepo UserRepo;

    @GetMapping("/kategori/list")
    public ResponseEntity<Map<String, Object>> getKategoriList(){
        Map<String, Object> response = new HashMap<>();
        List<Kategori> listKategori = KategoriRepo.findAll();
        response.put("status", "success");
        response.put("data", listKategori);
        return ResponseEntity.ok(response);
    }


    @PostMapping("/kategori/save")
    public ResponseEntity<Map<String, Object>> saveKategori(@RequestBody Kategori kat){
        Map<String, Object> response = new HashMap<>();

        User userPembuat = UserRepo.findById(kat.getCreatedBy()).orElse(null);

        if (userPembuat == null) {
            response.put("status", "error");
            response.put("message", "User dengan ID " + kat.getCreatedBy() + " tidak ditemukan!");
            return ResponseEntity.status(404).body(response);
        }

        kat.setCreatedDate(LocalDate.now());
        KategoriRepo.save(kat);

        response.put("status", "success");
        response.put("message", "Kategori berhasil disimpan");


        Map<String, Object> dataLengkap = new HashMap<>();
        dataLengkap.put("kategori_detail", kat);
        dataLengkap.put("nama_pembuat", userPembuat.getNama());
        dataLengkap.put("email_pembuat", userPembuat.getEmail());

        response.put("data", dataLengkap);

        return ResponseEntity.ok(response);
    }


    @PutMapping("/kategori/update/{id}")
    public ResponseEntity<Map<String, Object>> updateKategori(@PathVariable Long id, @RequestBody Kategori katBaru) {
        Map<String, Object> response = new HashMap<>();

        Kategori katLama = KategoriRepo.findById(id).orElse(null);

        if (katLama != null) {


            if (katBaru.getNamaKategori() != null) {
                katLama.setNamaKategori(katBaru.getNamaKategori());
            }


            if (katBaru.getUpdatedBy() != null) {
                katLama.setUpdatedBy(katBaru.getUpdatedBy());


                if (!UserRepo.existsById(katBaru.getUpdatedBy())) {
                    response.put("status", "error");
                    response.put("message", "User ID updater tidak ditemukan!");
                    return ResponseEntity.status(404).body(response);
                }
            }

            katLama.setUpdatedAt(LocalDate.now());

            KategoriRepo.save(katLama);

            String namaUpdater = "-";
            if (katLama.getUpdatedBy() != null) {
                User updater = UserRepo.findById(katLama.getUpdatedBy()).orElse(null);
                if (updater != null) {
                    namaUpdater = updater.getNama();
                }
            }

            response.put("status", "success");
            response.put("message", "Kategori berhasil diupdate");
            Map<String, Object> dataLengkap = new HashMap<>();
            dataLengkap.put("kategori_detail", katLama);
            dataLengkap.put("nama_updater", namaUpdater);

            response.put("data", dataLengkap);

            return ResponseEntity.ok(response);

        } else {
            response.put("status", "error");
            response.put("message", "Kategori dengan ID " + id + " tidak ditemukan");
            return ResponseEntity.status(404).body(response);
        }
    }

    @DeleteMapping("/kategori/delete/{id}")
    public ResponseEntity<Map<String, Object>> deleteKategori(@PathVariable Long id){
        Map<String, Object> response = new HashMap<>();
        if(KategoriRepo.existsById(id)){
            KategoriRepo.deleteById(id);
            response.put("status", "success");
            return ResponseEntity.ok(response);
        }
        response.put("status", "error");
        return ResponseEntity.status(404).body(response);
    }
}