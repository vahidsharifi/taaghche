package defpackage;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"ViewConstructor"})
public final class z82 extends FrameLayout implements ViewBinding {
    public final y82 a;
    public final x82 b;
    public Context c;
    public bp d;
    public final om e;
    public final g60 f;
    public final pk2 g;
    public final int h;

    public z82(Context context, bp bpVar, g60 g60Var, pk2 pk2Var, om omVar) {
        super(context);
        this.c = context;
        this.d = bpVar;
        this.f = g60Var;
        this.g = pk2Var;
        this.e = omVar;
        this.h = 1;
        setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
        setClipToPadding(false);
        x82 x82Var = new x82(context);
        this.b = x82Var;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(bpVar.d(), bpVar.b());
        layoutParams.gravity = 49;
        x82Var.setLayoutParams(layoutParams);
        addView(x82Var, 0);
        y82 y82Var = new y82(getContext());
        this.a = y82Var;
        y82Var.u();
        y82Var.o0.setVisibility(8);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(bpVar.d(), bpVar.d());
        layoutParams2.gravity = 49;
        y82Var.setLayoutParams(layoutParams2);
        addView(y82Var, 0);
        qk3.b();
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public View getRoot() {
        return getView();
    }

    public View getView() {
        return this;
    }

    public void setBook(jp jpVar) {
        jpVar.matchWithFilter(2);
        if (ma0.m(jpVar.getRefId())) {
            jpVar.setRefId("Library");
        }
        boolean z = wv2.l() && this.f.d().subscriptionRemainingTime > 0;
        boolean zAreAudioFilesDownloaded = jpVar.isAudioBook() ? jpVar.areAudioFilesDownloaded() : jpVar.matchWithFilter(1);
        if (jpVar.isAudioBook()) {
            this.b.setVisibility(8);
            this.a.setVisibility(0);
            y82 y82Var = this.a;
            StringBuilder sbA = p12.a("کتاب صوتی ");
            sbA.append(jpVar.getTitle());
            y82Var.setContentDescription(sbA.toString());
            this.a.y(this.e.b(jpVar.isAudioBook(), jpVar.getId(), jpVar.getCoverUri()), jpVar.isShowOverlay());
        } else {
            this.b.setVisibility(0);
            this.a.setVisibility(8);
            x82 x82Var = this.b;
            StringBuilder sbA2 = p12.a("کتاب متنی ");
            sbA2.append(jpVar.getTitle());
            x82Var.setContentDescription(sbA2.toString());
            this.b.W.y(this.e.b(jpVar.isAudioBook(), jpVar.getId(), jpVar.getCoverUri()), jpVar.isShowOverlay());
        }
        this.a.s();
        this.b.W.s();
        boolean z2 = this.g.d() == jpVar.getId();
        if (jpVar.isAudioBook()) {
            if (!jpVar.isBorrowed()) {
                this.a.w();
                return;
            } else if (this.h == 6) {
                this.a.F(z, z2 && jpVar.hasAudioFileOnLocal());
                return;
            } else {
                this.a.D(z, z2 && jpVar.hasAudioFileOnLocal());
                return;
            }
        }
        if (!jpVar.isBorrowed()) {
            this.b.z();
        } else if (this.h == 6) {
            this.b.W.F(z, z2 && zAreAudioFilesDownloaded);
        } else {
            this.b.W.D(z, z2 && zAreAudioFilesDownloaded);
        }
    }
}
