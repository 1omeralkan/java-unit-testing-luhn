package com.omeralkan.unittestluhnalgorithm;

public class LuhnValidator {

    public boolean gecerliMi(String krediKartiNumarasi) {
        if (krediKartiNumarasi == null || krediKartiNumarasi.trim().isEmpty()) {
            return false;
        }

        krediKartiNumarasi = krediKartiNumarasi.replaceAll("\\s+|-", "");
        int toplam = 0;
        boolean ciftHaneMi = false;

        for (int i = krediKartiNumarasi.length() - 1; i >= 0; i--) {
            char karakter = krediKartiNumarasi.charAt(i);

            if (!Character.isDigit(karakter)) {
                return false;
            }

            int rakam = Character.getNumericValue(karakter);

            if (ciftHaneMi) {
                rakam = rakam * 2;
                if (rakam > 9) {
                    rakam = rakam - 9;
                }
            }

            toplam = toplam + rakam;
            ciftHaneMi = !ciftHaneMi;
        }

        return (toplam % 10 == 0);
    }
}