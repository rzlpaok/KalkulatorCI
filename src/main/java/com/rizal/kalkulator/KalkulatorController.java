
package com.rizal.kalkulator;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class KalkulatorController {

    private final Kalkulator kalkulator = new Kalkulator();

    @GetMapping("/api/hitung")
    public double hitung(
            @RequestParam String operasi,
            @RequestParam int angka1,
            @RequestParam int angka2) {

        return switch (operasi.toLowerCase()) {
            case "tambah" -> kalkulator.tambah(angka1, angka2);
            case "kurang" -> kalkulator.kurang(angka1, angka2);
            case "kali" -> kalkulator.kali(angka1, angka2);
            case "bagi" -> kalkulator.bagi(angka1, angka2);
            default -> throw new IllegalArgumentException("Operasi tidak valid");
        };
    }
}
