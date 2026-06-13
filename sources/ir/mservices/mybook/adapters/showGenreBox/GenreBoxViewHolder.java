package ir.mservices.mybook.adapters.showGenreBox;

import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import butterknife.ButterKnife;
import butterknife.InjectView;
import butterknife.Optional;
import defpackage.ap;
import defpackage.eu3;
import defpackage.iq;
import defpackage.ma0;
import defpackage.mc;
import defpackage.qd2;
import defpackage.qk2;
import defpackage.qk3;
import defpackage.v51;
import defpackage.w51;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.views.ButtonWithLoading;

/* JADX INFO: loaded from: classes2.dex */
public class GenreBoxViewHolder extends eu3 {
    public MainActivity b;

    @Optional
    @InjectView(R.id.btnIgnore)
    public ButtonWithLoading btnIgnore;

    @Optional
    @InjectView(R.id.btnSelectGenre)
    public ButtonWithLoading btnSelectGenre;
    public View c;

    @Optional
    @InjectView(R.id.guideline4)
    public Guideline guideline;

    @Optional
    @InjectView(R.id.txtTitle)
    public TextView title;

    public interface a {
    }

    public GenreBoxViewHolder(MainActivity mainActivity, View view) {
        this.b = mainActivity;
        this.c = view;
        ButterKnife.inject(this, view);
        mc mcVarB = qk3.b();
        this.title.setTextColor(mcVarB.S(this.c.getContext()));
        this.btnSelectGenre.setBackground(mcVarB.X1(this.b));
        this.btnIgnore.setBackground(mcVarB.U0(this.b));
    }

    @Override // defpackage.eu3
    public final View a() {
        return this.c;
    }

    public final void b(iq iqVar, a aVar) {
        if (iqVar == null || iqVar.getBookData() == null || iqVar.getBookData().overlayContentConfig == null) {
            return;
        }
        iqVar.applyBoxTheme(this.c, qk3.b());
        qd2 qd2Var = iqVar.getBookData().overlayContentConfig;
        this.guideline.setGuidelinePercent(0.5f);
        int i = 0;
        this.btnIgnore.setVisibility(0);
        this.btnSelectGenre.setVisibility(0);
        ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) this.btnSelectGenre.getLayoutParams())).rightMargin = this.b.getResources().getDimensionPixelSize(R.dimen.new_micro_padding);
        if (qd2Var.showIgnoreButton) {
            this.guideline.setGuidelinePercent(0.5f);
            ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) this.btnSelectGenre.getLayoutParams())).rightMargin = this.b.getResources().getDimensionPixelSize(R.dimen.new_micro_padding);
        } else {
            this.btnIgnore.setVisibility(8);
            this.guideline.setGuidelinePercent(1.0f);
            ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) this.btnSelectGenre.getLayoutParams())).rightMargin = this.b.getResources().getDimensionPixelSize(R.dimen.new_large_padding);
            if (ap.p() || ap.q()) {
                this.btnSelectGenre.getLayoutParams().width = qk2.c(350.0f, this.b);
            } else {
                this.btnSelectGenre.getLayoutParams().width = 0;
            }
        }
        if (!ma0.m(qd2Var.ignoreText)) {
            ButtonWithLoading buttonWithLoading = this.btnIgnore;
            String str = qd2Var.ignoreText;
            int dimensionPixelSize = this.b.getResources().getDimensionPixelSize(R.dimen.text_size_small);
            buttonWithLoading.d = str;
            buttonWithLoading.c.setText(str);
            buttonWithLoading.c.setTextSize(0, dimensionPixelSize);
        }
        if (!ma0.m(qd2Var.acceptText)) {
            ButtonWithLoading buttonWithLoading2 = this.btnSelectGenre;
            String str2 = qd2Var.acceptText;
            int dimensionPixelSize2 = this.b.getResources().getDimensionPixelSize(R.dimen.text_size_small);
            buttonWithLoading2.d = str2;
            buttonWithLoading2.c.setText(str2);
            buttonWithLoading2.c.setTextSize(0, dimensionPixelSize2);
        }
        if (!ma0.m(qd2Var.content)) {
            this.title.setText(qd2Var.content);
            this.title.setTextSize(0, this.b.getResources().getDimensionPixelSize(R.dimen.text_size_small));
        }
        this.btnSelectGenre.setTextColorStateList(R.color.button_text_white);
        this.btnIgnore.setTextColorStateList(R.color.button_text_green);
        this.btnIgnore.setOnClickListener(new w51(this, aVar, i));
        this.btnSelectGenre.setOnClickListener(new v51(this, aVar, i));
    }
}
