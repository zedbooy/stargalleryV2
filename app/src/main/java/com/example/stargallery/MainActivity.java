package com.example.stargallery;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;

import com.example.stargallery.adapter.StarAdapter;
import com.example.stargallery.model.Star;

import java.util.ArrayList;
import java.util.List;

/**
 * MainActivity — écran principal de la galerie de stars.
 *
 * Responsabilités :
 *  1. Initialiser les données (liste de stars avec images Picsum)
 *  2. Connecter RecyclerView + StarAdapter
 *  3. Brancher la SearchView sur le filtre de l'adapter
 */
public class MainActivity extends AppCompatActivity {

    private StarAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // ── RecyclerView ────────────────────────────────────────────────────
        RecyclerView recyclerView = findViewById(R.id.recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setHasFixedSize(true);

        // ── Données ──────────────────────────────────────────────────────────
        adapter = new StarAdapter(this, buildStarList());
        recyclerView.setAdapter(adapter);
    }

    // ── Menu avec SearchView ────────────────────────────────────────────────

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_search, menu);

        MenuItem searchItem = menu.findItem(R.id.action_search);
        SearchView searchView = (SearchView) searchItem.getActionView();
        searchView.setQueryHint("Rechercher une star…");

        // Chaque modification dans la barre déclenche le filtre
        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                adapter.getFilter().filter(query);
                return true;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                adapter.getFilter().filter(newText);
                return true;
            }
        });

        // Quand on ferme la recherche → afficher toute la liste
        searchView.setOnCloseListener(() -> {
            adapter.getFilter().filter("");
            return false;
        });

        return true;
    }

    // ── Données statiques ───────────────────────────────────────────────────

    /**
     * Retourne une liste de 12 célébrités avec des photos via picsum.photos.
     * Chaque seed différent produit une image distincte et stable.
     */
    private List<Star> buildStarList() {
        List<Star> list = new ArrayList<>();

        list.add(new Star(
                "Meryl Streep", "Cinéma",
                "https://picsum.photos/seed/meryl/200/200",
                4.9f,
                "Actrice américaine, triple oscarisée, considérée comme l'une des plus grandes actrices de sa génération."));

        list.add(new Star(
                "Lionel Messi", "Sport",
                "https://picsum.photos/seed/messi/200/200",
                5.0f,
                "Footballeur argentin, octuple Ballon d'Or et champion du monde 2022 avec l'Argentine."));

        list.add(new Star(
                "Beyoncé", "Musique",
                "https://picsum.photos/seed/beyonce/200/200",
                4.8f,
                "Chanteuse, auteure-compositrice et productrice américaine, l'une des artistes les plus primées de l'histoire."));

        list.add(new Star(
                "Leonardo DiCaprio", "Cinéma",
                "https://picsum.photos/seed/dicaprio/200/200",
                4.7f,
                "Acteur et producteur américain, oscarisé pour The Revenant et engagé dans la lutte contre le changement climatique."));

        list.add(new Star(
                "Serena Williams", "Sport",
                "https://picsum.photos/seed/serena/200/200",
                4.9f,
                "Joueuse de tennis américaine, 23 titres du Grand Chelem, considérée comme la meilleure joueuse de l'ère Open."));

        list.add(new Star(
                "Freddie Mercury", "Musique",
                "https://picsum.photos/seed/freddie/200/200",
                5.0f,
                "Chanteur et compositeur britannique, cofondateur de Queen, reconnu comme l'un des plus grands performeurs de l'histoire du rock."));

        list.add(new Star(
                "Oprah Winfrey", "Médias",
                "https://picsum.photos/seed/oprah/200/200",
                4.8f,
                "Animatrice de télévision, productrice et philanthrope américaine, pionnière des talk-shows et icône culturelle mondiale."));

        list.add(new Star(
                "Cristiano Ronaldo", "Sport",
                "https://picsum.photos/seed/ronaldo/200/200",
                4.8f,
                "Footballeur portugais, quintuple Ballon d'Or et meilleur buteur de l'histoire du football international."));

        list.add(new Star(
                "Adele", "Musique",
                "https://picsum.photos/seed/adele99/200/200",
                4.7f,
                "Chanteuse et auteure-compositrice britannique, connue pour ses ballades émouvantes et sa voix puissante."));

        list.add(new Star(
                "Chadwick Boseman", "Cinéma",
                "https://picsum.photos/seed/chadwick/200/200",
                4.9f,
                "Acteur américain inoubliable, incarnant des icônes comme Black Panther et Jackie Robinson, décédé en 2020."));

        list.add(new Star(
                "Simone Biles", "Sport",
                "https://picsum.photos/seed/simone/200/200",
                5.0f,
                "Gymnaste américaine, la plus titrée de l'histoire de la gymnastique artistique avec plus de 30 médailles mondiales."));

        list.add(new Star(
                "David Bowie", "Musique",
                "https://picsum.photos/seed/bowie/200/200",
                5.0f,
                "Musicien et acteur britannique, pionnier du glam rock, personnage caméléon ayant révolutionné la scène musicale mondiale."));

        return list;
    }
}
