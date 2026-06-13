package ir.mservices.mybook.adapters.showGenreBox;

import androidx.constraintlayout.widget.Guideline;
import butterknife.ButterKnife;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.views.ButtonWithLoading;

/* JADX INFO: loaded from: classes2.dex */
public class GenreBoxViewHolder$$ViewInjector {
    public static void inject(ButterKnife.Finder finder, GenreBoxViewHolder genreBoxViewHolder, Object obj) {
        genreBoxViewHolder.title = (TextView) finder.findOptionalView(obj, R.id.txtTitle);
        genreBoxViewHolder.btnSelectGenre = (ButtonWithLoading) finder.findOptionalView(obj, R.id.btnSelectGenre);
        genreBoxViewHolder.btnIgnore = (ButtonWithLoading) finder.findOptionalView(obj, R.id.btnIgnore);
        genreBoxViewHolder.guideline = (Guideline) finder.findOptionalView(obj, R.id.guideline4);
    }

    public static void reset(GenreBoxViewHolder genreBoxViewHolder) {
        genreBoxViewHolder.title = null;
        genreBoxViewHolder.btnSelectGenre = null;
        genreBoxViewHolder.btnIgnore = null;
        genreBoxViewHolder.guideline = null;
    }
}
