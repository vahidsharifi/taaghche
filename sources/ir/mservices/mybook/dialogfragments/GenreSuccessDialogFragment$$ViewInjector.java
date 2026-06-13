package ir.mservices.mybook.dialogfragments;

import android.widget.LinearLayout;
import butterknife.ButterKnife;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.views.ButtonWithLoading;

/* JADX INFO: loaded from: classes2.dex */
public class GenreSuccessDialogFragment$$ViewInjector {
    public static void inject(ButterKnife.Finder finder, GenreSuccessDialogFragment genreSuccessDialogFragment, Object obj) {
        genreSuccessDialogFragment.extensionLayout = (LinearLayout) finder.findOptionalView(obj, R.id.extensionLayout);
        genreSuccessDialogFragment.txtGenreMessage = (TextView) finder.findOptionalView(obj, R.id.txtGenreMessage);
        genreSuccessDialogFragment.btnSelectGenre = (ButtonWithLoading) finder.findOptionalView(obj, R.id.btnSelectGenre);
    }

    public static void reset(GenreSuccessDialogFragment genreSuccessDialogFragment) {
        genreSuccessDialogFragment.extensionLayout = null;
        genreSuccessDialogFragment.txtGenreMessage = null;
        genreSuccessDialogFragment.btnSelectGenre = null;
    }
}
