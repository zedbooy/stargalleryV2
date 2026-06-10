package com.example.stargallery.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.RatingBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.request.RequestOptions;
import com.example.stargallery.R;
import com.example.stargallery.model.Star;

import java.util.ArrayList;
import java.util.List;

import de.hdodenhof.circleimageview.CircleImageView;

/**
 * StarAdapter — adaptateur RecyclerView avec :
 *   - Pattern ViewHolder (performances optimisées)
 *   - Chargement d'images distantes via Glide (cercle + placeholder)
 *   - Animation d'introduction slide-in sur chaque item
 *   - Filtrage dynamique via Filterable (SearchView)
 */
public class StarAdapter extends RecyclerView.Adapter<StarAdapter.StarViewHolder>
        implements Filterable {

    private final Context    context;
    private final List<Star> allStars;       // liste complète (référence de filtre)
    private       List<Star> filteredStars;  // liste affichée (peut être filtrée)

    // Mémorise la dernière position animée pour n'animer que les nouveaux items
    private int lastAnimatedPosition = -1;

    // ──────────────────────────────────────────────────────────────────────────
    // Constructeur
    // ──────────────────────────────────────────────────────────────────────────

    public StarAdapter(Context context, List<Star> stars) {
        this.context       = context;
        this.allStars      = new ArrayList<>(stars);
        this.filteredStars = new ArrayList<>(stars);
    }

    // ──────────────────────────────────────────────────────────────────────────
    // ViewHolder — pattern qui évite les findViewById répétés
    // ──────────────────────────────────────────────────────────────────────────

    public static class StarViewHolder extends RecyclerView.ViewHolder {
        final CircleImageView imgStar;
        final TextView        tvName;
        final TextView        tvCategory;
        final TextView        tvDescription;
        final RatingBar       ratingBar;

        public StarViewHolder(@NonNull View itemView) {
            super(itemView);
            imgStar       = itemView.findViewById(R.id.img_star);
            tvName        = itemView.findViewById(R.id.tv_star_name);
            tvCategory    = itemView.findViewById(R.id.tv_star_category);
            tvDescription = itemView.findViewById(R.id.tv_star_description);
            ratingBar     = itemView.findViewById(R.id.rating_bar);
        }
    }

    // ──────────────────────────────────────────────────────────────────────────
    // Cycle de vie RecyclerView
    // ──────────────────────────────────────────────────────────────────────────

    @NonNull
    @Override
    public StarViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_star, parent, false);
        return new StarViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull StarViewHolder holder, int position) {
        Star star = filteredStars.get(position);

        // ── Données textuelles ──────────────────────────────────────────────
        holder.tvName.setText(star.getName());
        holder.tvCategory.setText(star.getCategory());
        holder.tvDescription.setText(star.getDescription());
        holder.ratingBar.setRating(star.getRating());

        // ── Image circulaire via Glide ──────────────────────────────────────
        Glide.with(context)
                .load(star.getImageUrl())
                .apply(new RequestOptions()
                        .placeholder(R.drawable.ic_star_placeholder)
                        .error(R.drawable.ic_star_placeholder)
                        .circleCrop())
                .into(holder.imgStar);

        // ── Animation slide-in (une seule fois par item) ────────────────────
        if (position > lastAnimatedPosition) {
            Animation anim = AnimationUtils.loadAnimation(context, R.anim.item_slide_in);
            holder.itemView.startAnimation(anim);
            lastAnimatedPosition = position;
        }
    }

    @Override
    public int getItemCount() {
        return filteredStars.size();
    }

    // ──────────────────────────────────────────────────────────────────────────
    // Filtrage via SearchView
    // ──────────────────────────────────────────────────────────────────────────

    @Override
    public Filter getFilter() {
        return new Filter() {

            /** Appelé en arrière-plan : calcule les résultats filtrés */
            @Override
            protected FilterResults performFiltering(CharSequence constraint) {
                List<Star> result = new ArrayList<>();

                if (constraint == null || constraint.toString().trim().isEmpty()) {
                    result.addAll(allStars);
                } else {
                    String query = constraint.toString().toLowerCase().trim();
                    for (Star s : allStars) {
                        // Filtrer sur le nom ET la catégorie
                        if (s.getName().toLowerCase().contains(query)
                                || s.getCategory().toLowerCase().contains(query)) {
                            result.add(s);
                        }
                    }
                }

                FilterResults filterResults = new FilterResults();
                filterResults.values = result;
                return filterResults;
            }

            /** Appelé sur le thread UI : met à jour la liste affichée */
            @Override
            @SuppressWarnings("unchecked")
            protected void publishResults(CharSequence constraint, FilterResults results) {
                filteredStars.clear();
                filteredStars.addAll((List<Star>) results.values);
                lastAnimatedPosition = -1; // Réanimer les nouveaux résultats
                notifyDataSetChanged();
            }
        };
    }
}
