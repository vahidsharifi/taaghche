package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.card.MaterialCardView;
import defpackage.dk;
import ir.mservices.mybook.R;
import ir.mservices.mybook.databinding.ItemReadingDeskBookBinding;
import ir.mservices.mybook.databinding.ItemReadingDeskBookShimmerBinding;
import ir.mservices.mybook.databinding.ItemReadingDeskFooterBinding;
import ir.mservices.mybook.readingtime.viewmodel.ReadingDeskViewModel;
import ir.taaghche.player.ui.activity.AudioPlayerActivity;

/* JADX INFO: loaded from: classes2.dex */
public final class nk0 extends dk<jp> {
    public final AudioPlayerActivity c;
    public final ReadingDeskViewModel d;
    public final dk.a e;
    public final oj0 f;
    public final oo2 g;
    public boolean h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nk0(AudioPlayerActivity audioPlayerActivity, ReadingDeskViewModel readingDeskViewModel, dk.a aVar, oj0 oj0Var, oo2 oo2Var) {
        super(aVar);
        kb.f(audioPlayerActivity, "activity");
        kb.f(readingDeskViewModel, "viewModel");
        kb.f(aVar, "onFooterClick");
        kb.f(oj0Var, "actionsCallback");
        kb.f(oo2Var, "rateDialogCallback");
        this.c = audioPlayerActivity;
        this.d = readingDeskViewModel;
        this.e = aVar;
        this.f = oj0Var;
        this.g = oo2Var;
    }

    @Override // defpackage.dk
    public final void b(RecyclerView.ViewHolder viewHolder, int i) {
        kb.d(viewHolder, "null cannot be cast to non-null type ir.mservices.mybook.readingtime.ui.viewholder.DeskShimmerViewHolder");
        ((ok0) viewHolder).a(getItem(i));
    }

    @Override // defpackage.dk
    public final void c(RecyclerView.ViewHolder viewHolder, int i) {
        kb.d(viewHolder, "null cannot be cast to non-null type ir.mservices.mybook.readingtime.ui.viewholder.DeskShimmerViewHolder");
        ((ok0) viewHolder).a(getItem(i));
    }

    @Override // defpackage.dk
    public final void d(RecyclerView.ViewHolder viewHolder, int i) {
        kb.d(viewHolder, "null cannot be cast to non-null type ir.mservices.mybook.readingtime.ui.viewholder.DeskBookFooterViewHolder");
        vj0 vj0Var = (vj0) viewHolder;
        kb.f(getItem(i), "item");
        String string = vj0Var.b.getRoot().getContext().getResources().getString(R.string.reading_desk_rest_books_num, zp3.b(vj0Var.c.c() - 20));
        kb.e(string, "viewBinding.root.context…r(moreBooksNum)\n        )");
        ((AppCompatTextView) vj0Var.b.getRoot().findViewById(R.id.readingDeskMoreBookNum)).setText(string);
        ((MaterialCardView) vj0Var.b.getRoot().findViewById(R.id.cvDeskBookMoreContainer)).setOnClickListener(new jp0(vj0Var, 3));
        mc mcVarB = qk3.b();
        kb.e(mcVarB, "getCurrentTheme()");
        Context context = vj0Var.b.getRoot().getContext();
        ((AppCompatImageView) vj0Var.b.getRoot().findViewById(R.id.imgReadingDeskAllBooksIcon)).setImageResource(mcVarB.q2());
        ((MaterialCardView) vj0Var.b.getRoot().findViewById(R.id.cvDeskBookMoreContainer)).setStrokeWidth(2);
        ((MaterialCardView) vj0Var.b.getRoot().findViewById(R.id.cvDeskBookMoreContainer)).setStrokeColor(mcVarB.l0(context));
        ((MaterialCardView) vj0Var.b.getRoot().findViewById(R.id.cvDeskBookMoreContainer)).setCardBackgroundColor(mcVarB.w1(context));
        ((ConstraintLayout) vj0Var.b.getRoot().findViewById(R.id.clDeskBookMoreContainer)).setBackgroundColor(mcVarB.w1(context));
        int iO1 = mcVarB.o1(context);
        AppCompatTextView appCompatTextView = (AppCompatTextView) vj0Var.b.getRoot().findViewById(R.id.readingDeskMoreBookNum);
        kb.e(appCompatTextView, "viewBinding.root.readingDeskMoreBookNum");
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) vj0Var.b.getRoot().findViewById(R.id.readingDeskMoreBookText);
        kb.e(appCompatTextView2, "viewBinding.root.readingDeskMoreBookText");
        TextView[] textViewArr = {appCompatTextView, appCompatTextView2};
        for (int i2 = 0; i2 < 2; i2++) {
            textViewArr[i2].setTextColor(iO1);
        }
        int iH1 = mcVarB.H1(context);
        AppCompatTextView appCompatTextView3 = (AppCompatTextView) vj0Var.b.getRoot().findViewById(R.id.txtReadingDeskSeeMore);
        kb.e(appCompatTextView3, "viewBinding.root.txtReadingDeskSeeMore");
        TextView[] textViewArr2 = {appCompatTextView3};
        for (int i3 = 0; i3 < 1; i3++) {
            textViewArr2[i3].setTextColor(iH1);
        }
        int iH12 = mcVarB.H1(context);
        AppCompatImageView appCompatImageView = (AppCompatImageView) vj0Var.b.getRoot().findViewById(R.id.imgReadingDeskMoreIcon);
        kb.e(appCompatImageView, "viewBinding.root.imgReadingDeskMoreIcon");
        ImageView[] imageViewArr = {appCompatImageView};
        for (int i4 = 0; i4 < 1; i4++) {
            imageViewArr[i4].setColorFilter(iH12);
        }
    }

    @Override // defpackage.dk
    public final void e(RecyclerView.ViewHolder viewHolder, int i) {
        if (this.h) {
            kb.d(viewHolder, "null cannot be cast to non-null type ir.mservices.mybook.readingtime.ui.viewholder.DeskShimmerViewHolder");
            ((ok0) viewHolder).a(getItem(i));
        } else {
            kb.d(viewHolder, "null cannot be cast to non-null type ir.mservices.mybook.readingtime.ui.viewholder.DeskBookViewHolder");
            ((ck0) viewHolder).c(getItem(i));
        }
    }

    @Override // defpackage.dk
    public final void f(RecyclerView.ViewHolder viewHolder, int i) {
        kb.d(viewHolder, "null cannot be cast to non-null type ir.mservices.mybook.readingtime.ui.viewholder.DeskBookViewHolder");
        ((ck0) viewHolder).c(getItem(i));
    }

    @Override // defpackage.dk
    public final qk i(ViewGroup viewGroup) {
        kb.f(viewGroup, "parent");
        ItemReadingDeskBookShimmerBinding itemReadingDeskBookShimmerBindingInflate = ItemReadingDeskBookShimmerBinding.inflate(LayoutInflater.from(viewGroup.getContext()));
        kb.e(itemReadingDeskBookShimmerBindingInflate, "inflate(LayoutInflater.from(parent.context))");
        ConstraintLayout root = itemReadingDeskBookShimmerBindingInflate.getRoot();
        Context context = viewGroup.getContext();
        kb.e(context, "parent.context");
        root.setLayoutParams(q(0, (int) ((16 * context.getResources().getDisplayMetrics().density) + 0.5f)));
        return new ok0(itemReadingDeskBookShimmerBindingInflate);
    }

    @Override // defpackage.dk
    public final qk<jp> j(ViewGroup viewGroup, dk.a aVar) {
        kb.f(viewGroup, "parent");
        ItemReadingDeskBookShimmerBinding itemReadingDeskBookShimmerBindingInflate = ItemReadingDeskBookShimmerBinding.inflate(LayoutInflater.from(viewGroup.getContext()));
        kb.e(itemReadingDeskBookShimmerBindingInflate, "inflate(LayoutInflater.from(parent.context))");
        return new ok0(itemReadingDeskBookShimmerBindingInflate);
    }

    @Override // defpackage.dk
    public final qk k(ViewGroup viewGroup) {
        kb.f(viewGroup, "parent");
        ItemReadingDeskFooterBinding itemReadingDeskFooterBindingInflate = ItemReadingDeskFooterBinding.inflate(LayoutInflater.from(viewGroup.getContext()));
        kb.e(itemReadingDeskFooterBindingInflate, "inflate(LayoutInflater.from(parent.context))");
        ConstraintLayout root = itemReadingDeskFooterBindingInflate.getRoot();
        Context context = viewGroup.getContext();
        kb.e(context, "parent.context");
        root.setLayoutParams(q((int) ((16 * context.getResources().getDisplayMetrics().density) + 0.5f), 0));
        return new vj0(itemReadingDeskFooterBindingInflate, this.d, this.e);
    }

    @Override // defpackage.dk
    public final qk l(ViewGroup viewGroup) {
        kb.f(viewGroup, "parent");
        ItemReadingDeskBookBinding itemReadingDeskBookBindingInflate = ItemReadingDeskBookBinding.inflate(LayoutInflater.from(viewGroup.getContext()));
        kb.e(itemReadingDeskBookBindingInflate, "inflate(LayoutInflater.from(parent.context))");
        ConstraintLayout root = itemReadingDeskBookBindingInflate.getRoot();
        Context context = viewGroup.getContext();
        kb.e(context, "parent.context");
        root.setLayoutParams(q(0, (int) ((16 * context.getResources().getDisplayMetrics().density) + 0.5f)));
        return new ck0(itemReadingDeskBookBindingInflate, this.d, this.c, this.f, this.g);
    }

    @Override // defpackage.dk
    public final qk<jp> m(ViewGroup viewGroup, dk.a aVar) {
        kb.f(viewGroup, "parent");
        ItemReadingDeskBookBinding itemReadingDeskBookBindingInflate = ItemReadingDeskBookBinding.inflate(LayoutInflater.from(viewGroup.getContext()));
        kb.e(itemReadingDeskBookBindingInflate, "inflate(LayoutInflater.from(parent.context))");
        return new ck0(itemReadingDeskBookBindingInflate, this.d, this.c, this.f, this.g);
    }

    @Override // defpackage.dk
    public final int n(int i) {
        if (i == 0 && this.h) {
            return 5;
        }
        if (i == 0 && !this.h) {
            return 0;
        }
        if (i == 20) {
            return 2;
        }
        return this.h ? 4 : 1;
    }

    public final ViewGroup.LayoutParams q(int i, int i2) {
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
        marginLayoutParams.setMargins(i, 0, i2, 0);
        return marginLayoutParams;
    }
}
