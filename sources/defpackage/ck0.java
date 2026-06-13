package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import ir.mservices.mybook.R;
import ir.mservices.mybook.databinding.ViewReadingTimeDeskButtonBinding;
import ir.mservices.mybook.readingtime.viewmodel.ReadingDeskViewModel;
import ir.mservices.presentation.components.progress.CircularProgressBar;
import ir.taaghche.player.ui.activity.AudioPlayerActivity;

/* JADX INFO: loaded from: classes2.dex */
public final class ck0 extends qk<jp> {
    public static final /* synthetic */ int z = 0;
    public final ViewBinding b;
    public final ReadingDeskViewModel c;
    public final AudioPlayerActivity d;
    public final oj0 e;
    public final oo2 f;
    public final FrameLayout g;
    public final FrameLayout h;
    public final String i;
    public jp j;
    public xj0 k;
    public zj0 l;
    public p62<nm> m;
    public nj0 n;
    public um1 o;
    public boolean p;
    public pk2 q;
    public rm0 r;
    public xx2 s;
    public g60 y;

    @ie0(c = "ir.mservices.mybook.readingtime.ui.viewholder.DeskBookViewHolder$updateReadingPercent$1", f = "DeskBookViewHolder.kt", l = {}, m = "invokeSuspend")
    public static final class a extends xh3 implements y31<x90<? super jq3>, Object> {
        public final /* synthetic */ float b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(float f, x90<? super a> x90Var) {
            super(1, x90Var);
            this.b = f;
        }

        @Override // defpackage.zi
        public final x90<jq3> create(x90<?> x90Var) {
            return ck0.this.new a(this.b, x90Var);
        }

        @Override // defpackage.y31
        public final Object invoke(x90<? super jq3> x90Var) throws Throwable {
            a aVar = (a) create(x90Var);
            jq3 jq3Var = jq3.a;
            aVar.invokeSuspend(jq3Var);
            return jq3Var;
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) throws Throwable {
            jk2.r(obj);
            CircularProgressBar circularProgressBar = (CircularProgressBar) ck0.this.b.getRoot().findViewById(R.id.prgDeskBookProgress);
            kb.e(circularProgressBar, "viewBinding.root.prgDeskBookProgress");
            CircularProgressBar.g(circularProgressBar, this.b, new Long(500L), 12);
            return jq3.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ck0(ViewBinding viewBinding, ReadingDeskViewModel readingDeskViewModel, AudioPlayerActivity audioPlayerActivity, oj0 oj0Var, oo2 oo2Var) {
        super(viewBinding, null);
        kb.f(readingDeskViewModel, "viewModel");
        kb.f(audioPlayerActivity, "activity");
        kb.f(oj0Var, "bookActionsCallback");
        kb.f(oo2Var, "rateDialogCallback");
        this.b = viewBinding;
        this.c = readingDeskViewModel;
        this.d = audioPlayerActivity;
        this.e = oj0Var;
        this.f = oo2Var;
        FrameLayout root = ViewReadingTimeDeskButtonBinding.inflate(LayoutInflater.from(viewBinding.getRoot().getContext())).getRoot();
        kb.e(root, "inflate(LayoutInflater.f…nding.root.context)).root");
        this.g = root;
        FrameLayout root2 = ViewReadingTimeDeskButtonBinding.inflate(LayoutInflater.from(viewBinding.getRoot().getContext())).getRoot();
        kb.e(root2, "inflate(LayoutInflater.f…nding.root.context)).root");
        this.h = root2;
        String string = viewBinding.getRoot().getContext().getResources().getString(R.string.network_error);
        kb.e(string, "viewBinding.root.context…g(R.string.network_error)");
        this.i = string;
        this.q = audioPlayerActivity.f;
        this.r = audioPlayerActivity.c;
        this.s = audioPlayerActivity.g;
        this.y = audioPlayerActivity.e;
    }

    public final void a(View view) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        int dimension = (int) this.b.getRoot().getResources().getDimension(R.dimen.desk_cover_horizontal_margin);
        int dimension2 = (int) this.b.getRoot().getResources().getDimension(R.dimen.desk_cover_vertical_margin);
        layoutParams.setMargins(dimension, dimension2, dimension, dimension2);
        layoutParams.gravity = 17;
        view.setLayoutParams(layoutParams);
        ((FrameLayout) this.b.getRoot().findViewById(R.id.flDeskBookCoverContainer)).removeAllViews();
        ((FrameLayout) this.b.getRoot().findViewById(R.id.flDeskBookCoverContainer)).addView(view);
    }

    public final void b(View... viewArr) {
        for (View view : viewArr) {
            if (view.getParent() == null) {
                ConstraintLayout constraintLayout = (ConstraintLayout) this.b.getRoot().findViewById(R.id.clDeskBookContainer);
                kb.d(constraintLayout, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
                constraintLayout.addView(view);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:201:0x0388  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(defpackage.jp r20) {
        /*
            Method dump skipped, instruction units count: 1425
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ck0.c(jp):void");
    }

    public final void d(boolean z2) {
        this.p = z2;
        g();
        if (!z2) {
            e(true);
            f(this.h);
            return;
        }
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-1, -2);
        layoutParams.bottomToBottom = 0;
        layoutParams.topToBottom = R.id.flDeskBookCoverContainer;
        ((AppCompatTextView) this.h.findViewById(R.id.txtReadingDeskButtonText)).setText(this.b.getRoot().getContext().getResources().getString(R.string.extend_inifity_subscription));
        Context context = this.b.getRoot().getContext();
        kb.e(context, "viewBinding.root.context");
        int iE = vs3.e(context, 8);
        Context context2 = this.b.getRoot().getContext();
        kb.e(context2, "viewBinding.root.context");
        int iE2 = vs3.e(context2, 8);
        Context context3 = this.b.getRoot().getContext();
        kb.e(context3, "viewBinding.root.context");
        layoutParams.setMargins(iE, 0, iE2, vs3.e(context3, 8));
        this.h.setLayoutParams(layoutParams);
        e(false);
        b(this.h);
        ConstraintLayout constraintLayout = (ConstraintLayout) this.h.findViewById(R.id.clReadingDeskButtonContainer);
        if (constraintLayout != null) {
            constraintLayout.setOnClickListener(new lz0(this, 7));
        }
    }

    public final void e(boolean z2) {
        if (z2) {
            ((AppCompatTextView) this.b.getRoot().findViewById(R.id.txtDeskBookLastReadingTime)).setVisibility(0);
            ((AppCompatTextView) this.b.getRoot().findViewById(R.id.txtDeskBookLastReadingText)).setVisibility(0);
        } else {
            ((AppCompatTextView) this.b.getRoot().findViewById(R.id.txtDeskBookLastReadingTime)).setVisibility(8);
            ((AppCompatTextView) this.b.getRoot().findViewById(R.id.txtDeskBookLastReadingText)).setVisibility(8);
        }
    }

    public final void f(View... viewArr) {
        for (View view : viewArr) {
            if (view.getParent() != null) {
                ConstraintLayout constraintLayout = (ConstraintLayout) this.b.getRoot().findViewById(R.id.clDeskBookContainer);
                kb.d(constraintLayout, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
                constraintLayout.removeView(view);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0087  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void g() {
        /*
            Method dump skipped, instruction units count: 336
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ck0.g():void");
    }
}
