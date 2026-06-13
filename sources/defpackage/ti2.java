package defpackage;

import android.content.Context;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.google.android.material.appbar.AppBarLayout;
import ir.mservices.mybook.R;
import ir.mservices.presentation.BookCoverImageView;

/* JADX INFO: loaded from: classes3.dex */
public final class ti2 implements AppBarLayout.g {
    public e31 a;
    public Context b;
    public float c;
    public float d;

    @Override // com.google.android.material.appbar.AppBarLayout.b
    public final void a(AppBarLayout appBarLayout, int i) {
        kb.f(appBarLayout, "appBarLayout");
        Context context = this.b;
        if (context == null) {
            kb.m("context");
            throw null;
        }
        if (context.getResources().getConfiguration().orientation != 2) {
            float fAbs = Math.abs(i / appBarLayout.getTotalScrollRange());
            float f = this.d;
            float f2 = this.c;
            float f3 = f / f2;
            float f4 = f2 - f;
            float f5 = 1;
            float f6 = f5 - fAbs;
            float f7 = ((f3 - (f3 * f6)) + f5) - fAbs;
            e31 e31Var = this.a;
            if (e31Var == null) {
                kb.m("binding");
                throw null;
            }
            AppCompatTextView appCompatTextView = (AppCompatTextView) e31Var.a.findViewById(R.id.txtIndexBookTitle);
            if (appCompatTextView != null) {
                Context context2 = appCompatTextView.getContext();
                kb.e(context2, "context");
                if (context2.getResources().getBoolean(R.bool.isTablet)) {
                    appCompatTextView.setTranslationX(appBarLayout.getTotalScrollRange() * fAbs * (-0.4f));
                    appCompatTextView.setTranslationY(appBarLayout.getTotalScrollRange() * fAbs * 0.97f);
                } else {
                    appCompatTextView.setTranslationX(appBarLayout.getTotalScrollRange() * fAbs * (-0.45f));
                    appCompatTextView.setTranslationY(appBarLayout.getTotalScrollRange() * fAbs * 0.95f);
                }
            }
            e31 e31Var2 = this.a;
            if (e31Var2 == null) {
                kb.m("binding");
                throw null;
            }
            View viewFindViewById = e31Var2.a.findViewById(R.id.layoutIndexMetadataContainer);
            if (viewFindViewById != null) {
                if (viewFindViewById.getVisibility() != 0) {
                    viewFindViewById.setVisibility(0);
                }
                viewFindViewById.setAlpha(f6);
            }
            e31 e31Var3 = this.a;
            if (e31Var3 == null) {
                kb.m("binding");
                throw null;
            }
            BookCoverImageView bookCoverImageView = (BookCoverImageView) e31Var3.a.findViewById(R.id.imgIndexCover);
            if (bookCoverImageView != null) {
                Context context3 = bookCoverImageView.getContext();
                kb.e(context3, "context");
                if (context3.getResources().getBoolean(R.bool.isTablet)) {
                    float f8 = f4 * f7 * fAbs * 1.3f;
                    bookCoverImageView.setTranslationX(f8);
                    bookCoverImageView.setTranslationY(f8);
                } else {
                    float f9 = f4 * f7 * fAbs * 1.4f;
                    bookCoverImageView.setTranslationX(f9);
                    bookCoverImageView.setTranslationY(f9);
                }
                bookCoverImageView.setScaleX(f7);
                bookCoverImageView.setScaleY(f7);
            }
            e31 e31Var4 = this.a;
            if (e31Var4 == null) {
                kb.m("binding");
                throw null;
            }
            AppCompatImageView appCompatImageView = (AppCompatImageView) e31Var4.a.findViewById(R.id.imgIndexBack);
            if (appCompatImageView != null) {
                appCompatImageView.setTranslationY(appBarLayout.getTotalScrollRange() * fAbs);
            }
        }
    }
}
