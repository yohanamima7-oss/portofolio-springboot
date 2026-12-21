package com.portofolio.model;

import jakarta.validation.constraints.NotBlank;

public record Project(Long id,
                      @NotBlank(message = "judul wajib diisi") String judul,
                      @NotBlank(message = "deskripsi wajib diisi") String deskripsi,
                      @NotBlank(message = "teknologi wajib diisi") String teknologi) {
}
