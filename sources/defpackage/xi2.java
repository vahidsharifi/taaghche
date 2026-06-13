package defpackage;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.viewbinding.ViewBinding;
import defpackage.dk;
import ir.mservices.mybook.R;
import ir.mservices.presentation.LProgressWheel;
import ir.mservices.presentation.components.progress.CircularProgressBar;
import ir.taaghche.player.ui.fragments.audioplayer.AudioPlayerFragmentViewModel;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class xi2 extends vi2 {
    public final jp k;
    public final ViewBinding l;
    public final AudioPlayerFragmentViewModel m;
    public final a n;
    public final fg1 o;
    public final boolean p;
    public zn q;
    public en0 r;

    public interface a extends dk.a {
        void V0(ImageView imageView);

        void o0(ImageView imageView, LProgressWheel lProgressWheel);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xi2(jp jpVar, ViewBinding viewBinding, AudioPlayerFragmentViewModel audioPlayerFragmentViewModel, a aVar, fg1 fg1Var, boolean z) {
        super(jpVar, viewBinding, audioPlayerFragmentViewModel, aVar, fg1Var, z);
        kb.f(jpVar, "activeBook");
        kb.f(audioPlayerFragmentViewModel, "viewModel");
        kb.f(fg1Var, "onItemDlCallback");
        this.k = jpVar;
        this.l = viewBinding;
        this.m = audioPlayerFragmentViewModel;
        this.n = aVar;
        this.o = fg1Var;
        this.p = z;
    }

    @Override // defpackage.vi2, dn0.a
    public final void N() {
        en0 en0Var = this.r;
        if (en0Var != null) {
            c(en0Var);
        } else {
            kb.m("mDlStateSwitcher");
            throw null;
        }
    }

    @Override // defpackage.vi2, dn0.a
    public final void X() {
        en0 en0Var = this.r;
        if (en0Var == null) {
            kb.m("mDlStateSwitcher");
            throw null;
        }
        c(en0Var);
        fg1 fg1Var = this.o;
        zn znVar = this.q;
        if (znVar != null) {
            fg1Var.L1(znVar.getId());
        } else {
            kb.m("mItem");
            throw null;
        }
    }

    @Override // defpackage.vi2
    public final void a(zn znVar) {
        this.q = znVar;
        ((AppCompatTextView) this.l.getRoot().findViewById(R.id.txtIndexRowTitle)).setSelected(true);
        if (this.p) {
            zn znVar2 = this.q;
            if (znVar2 == null) {
                kb.m("mItem");
                throw null;
            }
            if (znVar2.isPlayable()) {
                ((AppCompatImageView) this.l.getRoot().findViewById(R.id.imgIndexRowPlayPause)).setVisibility(0);
                ((AppCompatTextView) this.l.getRoot().findViewById(R.id.txtIndexRowNum)).setVisibility(4);
                AppCompatTextView appCompatTextView = (AppCompatTextView) this.l.getRoot().findViewById(R.id.txtIndexRowTitle);
                zn znVar3 = this.q;
                if (znVar3 == null) {
                    kb.m("mItem");
                    throw null;
                }
                appCompatTextView.setText(znVar3.getTitle());
                AppCompatTextView appCompatTextView2 = (AppCompatTextView) this.l.getRoot().findViewById(R.id.txtIndexRowDuration);
                zn znVar4 = this.q;
                if (znVar4 == null) {
                    kb.m("mItem");
                    throw null;
                }
                long duration = znVar4.getDuration();
                String str = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(duration / ((long) 60000)), Long.valueOf((duration / ((long) 1000)) % ((long) 60))}, 2));
                kb.e(str, "format(format, *args)");
                appCompatTextView2.setText(zp3.j(str));
            } else {
                ((AppCompatTextView) this.l.getRoot().findViewById(R.id.txtIndexRowNum)).setVisibility(4);
                AppCompatTextView appCompatTextView3 = (AppCompatTextView) this.l.getRoot().findViewById(R.id.txtIndexRowTitle);
                zn znVar5 = this.q;
                if (znVar5 == null) {
                    kb.m("mItem");
                    throw null;
                }
                appCompatTextView3.setText(znVar5.getTitle());
                AppCompatTextView appCompatTextView4 = (AppCompatTextView) this.l.getRoot().findViewById(R.id.txtIndexRowDuration);
                zn znVar6 = this.q;
                if (znVar6 == null) {
                    kb.m("mItem");
                    throw null;
                }
                long duration2 = znVar6.getDuration();
                String str2 = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(duration2 / ((long) 60000)), Long.valueOf((duration2 / ((long) 1000)) % ((long) 60))}, 2));
                kb.e(str2, "format(format, *args)");
                appCompatTextView4.setText(zp3.j(str2));
            }
        } else {
            AudioPlayerFragmentViewModel audioPlayerFragmentViewModel = this.m;
            CircularProgressBar circularProgressBar = (CircularProgressBar) this.l.getRoot().findViewById(R.id.prgIndexDownloadProgress);
            jp jpVar = this.k;
            zn znVar7 = this.q;
            if (znVar7 == null) {
                kb.m("mItem");
                throw null;
            }
            en0 en0Var = new en0(audioPlayerFragmentViewModel, this, circularProgressBar, jpVar, znVar7);
            this.r = en0Var;
            this.m.d(en0Var);
            ((AppCompatImageView) this.l.getRoot().findViewById(R.id.imgIndexRowPlayPause)).setVisibility(0);
            ((AppCompatTextView) this.l.getRoot().findViewById(R.id.txtIndexRowNum)).setVisibility(4);
            AppCompatTextView appCompatTextView5 = (AppCompatTextView) this.l.getRoot().findViewById(R.id.txtIndexRowTitle);
            zn znVar8 = this.q;
            if (znVar8 == null) {
                kb.m("mItem");
                throw null;
            }
            appCompatTextView5.setText(znVar8.getTitle());
            AppCompatTextView appCompatTextView6 = (AppCompatTextView) this.l.getRoot().findViewById(R.id.txtIndexRowDuration);
            zn znVar9 = this.q;
            if (znVar9 == null) {
                kb.m("mItem");
                throw null;
            }
            appCompatTextView6.setText(t81.j(znVar9.getDuration()));
            AppCompatTextView appCompatTextView7 = (AppCompatTextView) this.l.getRoot().findViewById(R.id.txtIndexRowSize);
            zn znVar10 = this.q;
            if (znVar10 == null) {
                kb.m("mItem");
                throw null;
            }
            appCompatTextView7.setText(t81.g(znVar10.getSize()));
            en0 en0Var2 = this.r;
            if (en0Var2 == null) {
                kb.m("mDlStateSwitcher");
                throw null;
            }
            c(en0Var2);
            en0 en0Var3 = this.r;
            if (en0Var3 == null) {
                kb.m("mDlStateSwitcher");
                throw null;
            }
            b(en0Var3);
        }
        mc mcVarB = qk3.b();
        kb.e(mcVarB, "getCurrentTheme()");
        d(mcVarB);
        a aVar = this.n;
        if (aVar != null) {
            AppCompatImageView appCompatImageView = (AppCompatImageView) this.l.getRoot().findViewById(R.id.imgIndexRowPlayPause);
            kb.e(appCompatImageView, "binding.root.imgIndexRowPlayPause");
            LProgressWheel lProgressWheel = (LProgressWheel) this.l.getRoot().findViewById(R.id.prgIndexRowLoading);
            kb.e(lProgressWheel, "binding.root.prgIndexRowLoading");
            aVar.o0(appCompatImageView, lProgressWheel);
        }
    }

    @Override // defpackage.vi2
    public final void d(mc mcVar) {
        Context context = this.l.getRoot().getContext();
        this.l.getRoot().setBackgroundColor(mcVar.l0(context));
        this.l.getRoot().findViewById(R.id.vIndexRowBottomLine).setBackgroundColor(mcVar.r1(context));
        zn znVar = this.q;
        if (znVar == null) {
            kb.m("mItem");
            throw null;
        }
        int i = 0;
        if (znVar.isPlayable()) {
            ((LProgressWheel) this.l.getRoot().findViewById(R.id.prgIndexRowLoading)).setBarColor(mcVar.H1(context));
            int iH1 = mcVar.H1(context);
            TextView[] textViewArr = {(AppCompatTextView) this.l.getRoot().findViewById(R.id.txtIndexRowTitle)};
            for (int i2 = 0; i2 < 1; i2++) {
                TextView textView = textViewArr[i2];
                if (textView != null) {
                    textView.setTextColor(iH1);
                }
            }
            int iY = mcVar.Y(context);
            ImageView[] imageViewArr = {(AppCompatImageView) this.l.getRoot().findViewById(R.id.imgIndexRowPlayPause)};
            for (int i3 = 0; i3 < 1; i3++) {
                ImageView imageView = imageViewArr[i3];
                if (imageView != null) {
                    imageView.setColorFilter(iY);
                }
            }
        }
        if (!this.p) {
            int iO1 = mcVar.o1(context);
            TextView[] textViewArr2 = {(AppCompatTextView) this.l.getRoot().findViewById(R.id.txtIndexRowDuration), (AppCompatTextView) this.l.getRoot().findViewById(R.id.txtIndexRowSize)};
            for (int i4 = 0; i4 < 2; i4++) {
                TextView textView2 = textViewArr2[i4];
                if (textView2 != null) {
                    textView2.setTextColor(iO1);
                }
            }
            int iO12 = mcVar.o1(context);
            ImageView[] imageViewArr2 = {(AppCompatImageView) this.l.getRoot().findViewById(R.id.imgIndexRowTimeOutline), (AppCompatImageView) this.l.getRoot().findViewById(R.id.imgIndexRowDownload)};
            while (i < 2) {
                ImageView imageView2 = imageViewArr2[i];
                if (imageView2 != null) {
                    imageView2.setColorFilter(iO12);
                }
                i++;
            }
            if (Build.VERSION.SDK_INT >= 21) {
                ((FrameLayout) this.l.getRoot().findViewById(R.id.flIndexRowDownloadContainer)).setBackground(mcVar.P(this.l.getRoot().getContext()));
                return;
            }
            return;
        }
        zn znVar2 = this.q;
        if (znVar2 == null) {
            kb.m("mItem");
            throw null;
        }
        if (znVar2.isPlayable()) {
            int iO13 = mcVar.o1(context);
            TextView[] textViewArr3 = {(AppCompatTextView) this.l.getRoot().findViewById(R.id.txtIndexRowDuration)};
            for (int i5 = 0; i5 < 1; i5++) {
                TextView textView3 = textViewArr3[i5];
                if (textView3 != null) {
                    textView3.setTextColor(iO13);
                }
            }
            int iO14 = mcVar.o1(context);
            ImageView[] imageViewArr3 = {(AppCompatImageView) this.l.getRoot().findViewById(R.id.imgIndexRowTimeOutline)};
            while (i < 1) {
                ImageView imageView3 = imageViewArr3[i];
                if (imageView3 != null) {
                    imageView3.setColorFilter(iO14);
                }
                i++;
            }
            return;
        }
        int iV = mcVar.v(context);
        TextView[] textViewArr4 = {(AppCompatTextView) this.l.getRoot().findViewById(R.id.txtIndexRowDuration), (AppCompatTextView) this.l.getRoot().findViewById(R.id.txtIndexRowTitle)};
        for (int i6 = 0; i6 < 2; i6++) {
            TextView textView4 = textViewArr4[i6];
            if (textView4 != null) {
                textView4.setTextColor(iV);
            }
        }
        int iV2 = mcVar.v(context);
        ImageView[] imageViewArr4 = {(AppCompatImageView) this.l.getRoot().findViewById(R.id.imgIndexRowTimeOutline)};
        while (i < 1) {
            ImageView imageView4 = imageViewArr4[i];
            if (imageView4 != null) {
                imageView4.setColorFilter(iV2);
            }
            i++;
        }
    }

    @Override // defpackage.vi2, dn0.a
    public final void j() {
        en0 en0Var = this.r;
        if (en0Var != null) {
            c(en0Var);
        } else {
            kb.m("mDlStateSwitcher");
            throw null;
        }
    }

    @Override // defpackage.vi2, defpackage.qk, android.view.View.OnClickListener
    public final void onClick(View view) {
        kb.f(view, "v");
        zn znVar = this.q;
        if (znVar == null) {
            kb.m("mItem");
            throw null;
        }
        if (!znVar.isPlayable()) {
            ((AppCompatTextView) this.l.getRoot().findViewById(R.id.txtIndexRowTitle)).setSelected(false);
            return;
        }
        a aVar = this.n;
        if (aVar != null) {
            AppCompatImageView appCompatImageView = (AppCompatImageView) this.l.getRoot().findViewById(R.id.imgIndexRowPlayPause);
            kb.e(appCompatImageView, "binding.root.imgIndexRowPlayPause");
            aVar.V0(appCompatImageView);
        }
    }

    @Override // defpackage.vi2, dn0.a
    public final void p1() {
        en0 en0Var = this.r;
        if (en0Var != null) {
            c(en0Var);
        } else {
            kb.m("mDlStateSwitcher");
            throw null;
        }
    }
}
