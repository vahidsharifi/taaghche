package ir.mservices.mybook.viewholder;

import android.view.View;
import android.widget.LinearLayout;
import butterknife.ButterKnife;
import butterknife.InjectView;
import butterknife.Optional;
import defpackage.ap;
import defpackage.cp;
import defpackage.eu3;
import defpackage.f8;
import defpackage.mc;
import defpackage.qk3;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.presentation.BookCoverImageView;
import ir.mservices.presentation.TextView;

/* JADX INFO: loaded from: classes2.dex */
public class CellViewHolder extends eu3 implements f8 {
    public View b;

    @Optional
    @InjectView(R.id.bookCoverAuthor)
    public TextView bookCoverAuthor;

    @Optional
    @InjectView(R.id.bookCoverImageView)
    public BookCoverImageView bookCoverImageView;

    @Optional
    @InjectView(R.id.bookCoverTitle)
    public TextView bookCoverTitle;
    public MainActivity c;
    public String d;

    public CellViewHolder(View view, MainActivity mainActivity) {
        ButterKnife.inject(this, view);
        this.c = mainActivity;
        this.b = view;
        mc mcVarB = qk3.b();
        this.bookCoverTitle.setTextColor(mcVarB.A(this.c));
        this.bookCoverAuthor.setTextColor(mcVarB.I1(this.c));
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.bookCoverImageView.getLayoutParams();
        layoutParams.width = ap.i();
        cp cpVar = ap.g;
        layoutParams.height = cpVar == null ? 0 : cpVar.j;
    }

    @Override // defpackage.f8
    public final void J0() {
        this.bookCoverImageView.setVisibility(0);
    }

    @Override // defpackage.eu3
    public final View a() {
        return this.b;
    }

    @Override // defpackage.f8
    public final void a0() {
        this.bookCoverImageView.setVisibility(4);
    }
}
