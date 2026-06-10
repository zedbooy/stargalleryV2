package com.example.stargallery.model;

/**
 * Star — modèle de données représentant une célébrité.
 *
 * Champs :
 *  - name       : nom affiché dans la liste
 *  - category   : domaine (Cinéma, Musique, Sport…)
 *  - imageUrl   : URL distante chargée par Glide
 *  - rating     : note sur 5.0 affichée par RatingBar
 *  - description: courte biographie affichée dans la card
 */
public class Star {

    private final String name;
    private final String category;
    private final String imageUrl;
    private final float  rating;
    private final String description;

    public Star(String name, String category, String imageUrl,
                float rating, String description) {
        this.name        = name;
        this.category    = category;
        this.imageUrl    = imageUrl;
        this.rating      = rating;
        this.description = description;
    }

    public String getName()        { return name; }
    public String getCategory()    { return category; }
    public String getImageUrl()    { return imageUrl; }
    public float  getRating()      { return rating; }
    public String getDescription() { return description; }
}
