package com.praktikum.testing.util;

import com.praktikum.testing.model.Buku;
import com.praktikum.testing.model.Anggota;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Test Validasi Utils")
public class ValidationUtilsTest {

    @Test
    @DisplayName("Email valid harus mengembalikan true")
    void testEmailValid() {
        assertTrue(ValidationUtils.isValidEmail("mahasiswa@univ.ac.id"));
        assertTrue(ValidationUtils.isValidEmail("test@email.com"));
        assertTrue(ValidationUtils.isValidEmail("email3300@main.org"));
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " ", "email-invalid.com", "email8", "@domain.com", "email@840main.com"})
    @DisplayName("Email tidak valid harus mengembalikan false")
    void testEmailTidakValid(String emailTidakValid) {
        assertFalse(ValidationUtils.isValidEmail(emailTidakValid));
    }

    @Test
    @DisplayName("Email null harus mengembalikan false")
    void testEmailNull() {
        assertFalse(ValidationUtils.isValidEmail(null));
    }

    @Test
    @DisplayName("Phone telepon valid harus mengembalikan true")
    void testPhoneTeleponValid() {
        assertTrue(ValidationUtils.isValidNomorTelepon("08123456789"));
        assertTrue(ValidationUtils.isValidNomorTelepon("462123456789"));
        assertTrue(ValidationUtils.isValidNomorTelepon("0832-3456-7890"));
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " ", "123456789", "07123456789", "081234", "+267121456789"})
    @DisplayName("Phone telepon tidak valid harus mengembalikan false")
    void testPhoneTeleponTidakValid(String teleponTidakValid) {
        assertFalse(ValidationUtils.isValidNomorTelepon(teleponTidakValid));
    }

    @Test
    @DisplayName("ISBN valid harus mengembalikan true")
    void testISBNValid() {
        assertTrue(ValidationUtils.isValidISBN("1234567890"));
        assertTrue(ValidationUtils.isValidISBN("1234567891233"));
        assertTrue(ValidationUtils.isValidISBN("123-456-789-0"));
    }

    @Test
    @DisplayName("Buku valid harus mengembalikan true")
    void testBukuValid() {
        Buku buku = new Buku("1234567890", "Pemrograman Java", "John Doe", 5, 150000.0);
        assertTrue(ValidationUtils.isValidBuku(buku));
    }

    @Test
    @DisplayName("Buku dengan data tidak valid harus mengembalikan false")
    void testBukuTidakValid() {
        // buku null
        assertFalse(ValidationUtils.isValidBuku(null));

        // ISBN tidak valid
        Buku bukuIsbnTidakValid = new Buku("123", "Judul", "Pengarang", 5, 100000.0);
        assertFalse(ValidationUtils.isValidBuku(bukuIsbnTidakValid));

        // Jumlah total negatif
        Buku bukuJumlahNegatif = new Buku("1234567890", "Judul", "Pengarang", -1, 100000.0);
        assertFalse(ValidationUtils.isValidBuku(bukuJumlahNegatif));

        // Harga negatif
        Buku bukuHargaNegatif = new Buku("1234567890", "Judul", "Pengarang", 5, -100000.0);
        assertFalse(ValidationUtils.isValidBuku(bukuHargaNegatif));
    }

    @Test
    @DisplayName("Anggota valid harus mengembalikan true")
    void testAnggotaValid() {
        Anggota anggota = new Anggota("AD01", "John Doe", "john@univ.ac.id", "08123456789", Anggota.TipeAnggota.MAHASISWA);
        assertTrue(ValidationUtils.isValidAnggota(anggota));
    }

    @Test
    @DisplayName("String valid harus mengembalikan true")
    void testStringValid() {
        assertTrue(ValidationUtils.isValidString("teks"));
        assertTrue(ValidationUtils.isValidString(" teks dengan spasi "));
        assertFalse(ValidationUtils.isValidString(""));
        assertFalse(ValidationUtils.isValidString(" "));
        assertFalse(ValidationUtils.isValidString(null));
    }

    @Test
    @DisplayName("Angka positif dan non-negatif harus valid")
    void testValidationAngka() {
        assertTrue(ValidationUtils.isAngkaPositif(1));
        assertTrue(ValidationUtils.isAngkaPositif(10));
        assertFalse(ValidationUtils.isAngkaPositif(0));
        assertFalse(ValidationUtils.isAngkaPositif(-1));

        assertTrue(ValidationUtils.isAngkaNonNegatif(0));
        assertTrue(ValidationUtils.isAngkaNonNegatif(1));
        assertFalse(ValidationUtils.isAngkaNonNegatif(-1));
    }
}
