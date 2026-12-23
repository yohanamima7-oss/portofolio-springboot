package com.portofolio.model;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

/** level = tingkat penguasaan 0-100 */
public record Skill(Long id,
                    @NotBlank(message = "nama wajib diisi") String nama,
                    @Min(value = 0, message = "level minimal 0")
                    @Max(value = 100, message = "level maksimal 100") int level) {
}