package com.example.catalog_service.shared.util;

import java.text.Normalizer;

public final class SlugUtils {

    private SlugUtils() {}

    public static String toSlug(String text) {
        return Normalizer.normalize(text, Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "")
                .toLowerCase()
                .replaceAll("[^a-z0-9]+", "-")
                .replaceAll("^-|-$", "");
    }
}
