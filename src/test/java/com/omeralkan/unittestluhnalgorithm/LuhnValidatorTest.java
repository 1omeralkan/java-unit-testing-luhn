package com.omeralkan.unittestluhnalgorithm;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class LuhnValidatorTest {

    private final LuhnValidator validator = new LuhnValidator();

    @Test
    void testDogruNumara_GercektenGecerliSayilmali() {
        String dogruNumara = "79927398713";
        boolean sonuc = validator.gecerliMi(dogruNumara);
        assertTrue(sonuc, "Doğru numara için TRUE dönmeliydi!");
    }

    @Test
    void testYanlisNumara_GecersizSayilmali() {
        String yanlisNumara = "79927398714";
        boolean sonuc = validator.gecerliMi(yanlisNumara);
        assertFalse(sonuc, "Yanlış numara için FALSE dönmeliydi!");
    }

    @Test
    void testBoslukluVeTireliNumara_GecerliSayilmali() {
        String boslukluNumara = "7992 7398-713";
        boolean sonuc = validator.gecerliMi(boslukluNumara);
        assertTrue(sonuc, "Boşluk ve tireler temizlenip TRUE dönmeliydi!");
    }

    @Test
    void testIcerisindeHarfOlanNumara_GecersizSayilmali() {
        String harfliNumara = "7992739871A";
        boolean sonuc = validator.gecerliMi(harfliNumara);
        assertFalse(sonuc, "İçinde harf olan numara için FALSE dönmeliydi!");
    }

    @Test
    void testBosVeyaNullDeger_GecersizSayilmali() {
        boolean nullSonuc = validator.gecerliMi(null);
        boolean bosSonuc = validator.gecerliMi("   ");
        assertFalse(nullSonuc, "Null değer için FALSE dönmeliydi!");
        assertFalse(bosSonuc, "Sadece boşluk içeren değer için FALSE dönmeliydi!");
    }
}