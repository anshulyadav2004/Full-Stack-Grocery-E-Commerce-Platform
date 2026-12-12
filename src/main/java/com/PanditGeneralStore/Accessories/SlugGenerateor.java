package com.PanditGeneralStore.Accessories;

public class SlugGenerateor {

    public static String generateSlug(String name) {

        return name.toLowerCase()
                .trim()
                .replaceAll("[^a-z0-9]+", "-")
                .replaceAll("^-|-$", "");
    }
}
