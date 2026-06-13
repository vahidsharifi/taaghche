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
import defpackage.dn0;
import ir.mservices.mybook.R;
import ir.mservices.presentation.LProgressWheel;
import ir.mservices.presentation.components.progress.CircularProgressBar;
import ir.taaghche.player.ui.fragments.audioplayer.AudioPlayerFragmentViewModel;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public class vi2 extends qk<zn> implements dn0.a {
    public static final /* synthetic */ int j = 0;
    public final jp b;
    public final ViewBinding c;
    public final AudioPlayerFragmentViewModel d;
    public final dk.a e;
    public final fg1 f;
    public final boolean g;
    public zn h;
    public en0 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vi2(jp jpVar, ViewBinding viewBinding, AudioPlayerFragmentViewModel audioPlayerFragmentViewModel, dk.a aVar, fg1 fg1Var, boolean z) {
        super(viewBinding, aVar);
        kb.f(jpVar, "activeBook");
        kb.f(audioPlayerFragmentViewModel, "viewModel");
        kb.f(fg1Var, "onItemDlCallback");
        this.b = jpVar;
        this.c = viewBinding;
        this.d = audioPlayerFragmentViewModel;
        this.e = aVar;
        this.f = fg1Var;
        this.g = z;
    }

    @Override // dn0.a
    public void N() {
        en0 en0Var = this.i;
        if (en0Var != null) {
            c(en0Var);
        } else {
            kb.m("dlStateSwitcher");
            throw null;
        }
    }

    @Override // dn0.a
    public void X() {
        en0 en0Var = this.i;
        if (en0Var == null) {
            kb.m("dlStateSwitcher");
            throw null;
        }
        c(en0Var);
        fg1 fg1Var = this.f;
        zn znVar = this.h;
        if (znVar != null) {
            fg1Var.L1(znVar.getId());
        } else {
            kb.m("item");
            throw null;
        }
    }

    public void a(zn znVar) {
        this.h = znVar;
        ((AppCompatTextView) this.c.getRoot().findViewById(R.id.txtIndexRowTitle)).setSelected(false);
        if (this.g) {
            zn znVar2 = this.h;
            if (znVar2 == null) {
                kb.m("item");
                throw null;
            }
            if (znVar2.isPlayable()) {
                ((AppCompatImageView) this.c.getRoot().findViewById(R.id.imgIndexRowPlayPause)).setVisibility(4);
                ((AppCompatTextView) this.c.getRoot().findViewById(R.id.txtIndexRowNum)).setVisibility(4);
                AppCompatTextView appCompatTextView = (AppCompatTextView) this.c.getRoot().findViewById(R.id.txtIndexRowTitle);
                zn znVar3 = this.h;
                if (znVar3 == null) {
                    kb.m("item");
                    throw null;
                }
                appCompatTextView.setText(znVar3.getTitle());
                AppCompatTextView appCompatTextView2 = (AppCompatTextView) this.c.getRoot().findViewById(R.id.txtIndexRowDuration);
                zn znVar4 = this.h;
                if (znVar4 == null) {
                    kb.m("item");
                    throw null;
                }
                long duration = znVar4.getDuration();
                String str = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(duration / ((long) 60000)), Long.valueOf((duration / ((long) 1000)) % ((long) 60))}, 2));
                kb.e(str, "format(format, *args)");
                appCompatTextView2.setText(zp3.j(str));
            } else {
                ((AppCompatTextView) this.c.getRoot().findViewById(R.id.txtIndexRowNum)).setVisibility(0);
                AppCompatTextView appCompatTextView3 = (AppCompatTextView) this.c.getRoot().findViewById(R.id.txtIndexRowTitle);
                zn znVar5 = this.h;
                if (znVar5 == null) {
                    kb.m("item");
                    throw null;
                }
                appCompatTextView3.setText(znVar5.getTitle());
                AppCompatTextView appCompatTextView4 = (AppCompatTextView) this.c.getRoot().findViewById(R.id.txtIndexRowNum);
                zn znVar6 = this.h;
                if (znVar6 == null) {
                    kb.m("item");
                    throw null;
                }
                appCompatTextView4.setText(zp3.i(znVar6.getSequenceNo() + 1));
                AppCompatTextView appCompatTextView5 = (AppCompatTextView) this.c.getRoot().findViewById(R.id.txtIndexRowDuration);
                zn znVar7 = this.h;
                if (znVar7 == null) {
                    kb.m("item");
                    throw null;
                }
                long duration2 = znVar7.getDuration();
                String str2 = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(duration2 / ((long) 60000)), Long.valueOf((duration2 / ((long) 1000)) % ((long) 60))}, 2));
                kb.e(str2, "format(format, *args)");
                appCompatTextView5.setText(zp3.j(str2));
            }
        } else {
            AudioPlayerFragmentViewModel audioPlayerFragmentViewModel = this.d;
            CircularProgressBar circularProgressBar = (CircularProgressBar) this.c.getRoot().findViewById(R.id.prgIndexDownloadProgress);
            jp jpVar = this.b;
            zn znVar8 = this.h;
            if (znVar8 == null) {
                kb.m("item");
                throw null;
            }
            en0 en0Var = new en0(audioPlayerFragmentViewModel, this, circularProgressBar, jpVar, znVar8);
            this.i = en0Var;
            this.d.d(en0Var);
            ((AppCompatImageView) this.c.getRoot().findViewById(R.id.imgIndexRowPlayPause)).setVisibility(4);
            ((AppCompatTextView) this.c.getRoot().findViewById(R.id.txtIndexRowNum)).setVisibility(0);
            AppCompatTextView appCompatTextView6 = (AppCompatTextView) this.c.getRoot().findViewById(R.id.txtIndexRowTitle);
            zn znVar9 = this.h;
            if (znVar9 == null) {
                kb.m("item");
                throw null;
            }
            appCompatTextView6.setText(znVar9.getTitle());
            AppCompatTextView appCompatTextView7 = (AppCompatTextView) this.c.getRoot().findViewById(R.id.txtIndexRowNum);
            zn znVar10 = this.h;
            if (znVar10 == null) {
                kb.m("item");
                throw null;
            }
            appCompatTextView7.setText(zp3.i(znVar10.getSequenceNo() + 1));
            AppCompatTextView appCompatTextView8 = (AppCompatTextView) this.c.getRoot().findViewById(R.id.txtIndexRowDuration);
            zn znVar11 = this.h;
            if (znVar11 == null) {
                kb.m("item");
                throw null;
            }
            appCompatTextView8.setText(t81.j(znVar11.getDuration()));
            AppCompatTextView appCompatTextView9 = (AppCompatTextView) this.c.getRoot().findViewById(R.id.txtIndexRowSize);
            zn znVar12 = this.h;
            if (znVar12 == null) {
                kb.m("item");
                throw null;
            }
            appCompatTextView9.setText(t81.g(znVar12.getSize()));
            en0 en0Var2 = this.i;
            if (en0Var2 == null) {
                kb.m("dlStateSwitcher");
                throw null;
            }
            c(en0Var2);
            en0 en0Var3 = this.i;
            if (en0Var3 == null) {
                kb.m("dlStateSwitcher");
                throw null;
            }
            b(en0Var3);
        }
        mc mcVarB = qk3.b();
        kb.e(mcVarB, "getCurrentTheme()");
        d(mcVarB);
    }

    public final void b(en0 en0Var) {
        ((FrameLayout) this.c.getRoot().findViewById(R.id.flIndexRowDownloadContainer)).setOnClickListener(new mn(en0Var, this, 4));
    }

    public final void c(en0 en0Var) {
        if (en0Var.b() instanceof cn0) {
            en0Var.c();
            this.c.getRoot().findViewById(R.id.layoutIndexRowDownloadProgress).setVisibility(0);
            ((AppCompatImageView) this.c.getRoot().findViewById(R.id.imgIndexRowDownload)).setVisibility(8);
            return;
        }
        ((AppCompatImageView) this.c.getRoot().findViewById(R.id.imgIndexRowDownload)).setVisibility(0);
        this.c.getRoot().findViewById(R.id.layoutIndexRowDownloadProgress).setVisibility(8);
        if (en0Var.b() instanceof qm0) {
            ((AppCompatImageView) this.c.getRoot().findViewById(R.id.imgIndexRowDownload)).setImageResource(R.drawable.ic_delete);
        } else if (en0Var.b() instanceof fn0) {
            ((AppCompatImageView) this.c.getRoot().findViewById(R.id.imgIndexRowDownload)).setImageResource(R.drawable.ic_not_downloaded);
        }
        en0Var.a();
    }

    public void d(mc mcVar) {
        Context context = this.c.getRoot().getContext();
        this.c.getRoot().setBackgroundColor(mcVar.w1(context));
        this.c.getRoot().findViewById(R.id.vIndexRowBottomLine).setBackgroundColor(mcVar.r1(context));
        zn znVar = this.h;
        if (znVar == null) {
            kb.m("item");
            throw null;
        }
        if (znVar.isPlayable()) {
            ((LProgressWheel) this.c.getRoot().findViewById(R.id.prgIndexRowLoading)).setBarColor(mcVar.H1(context));
            int iH1 = mcVar.H1(context);
            TextView[] textViewArr = {(AppCompatTextView) this.c.getRoot().findViewById(R.id.txtIndexRowTitle), (AppCompatTextView) this.c.getRoot().findViewById(R.id.txtIndexRowNum)};
            for (int i = 0; i < 2; i++) {
                TextView textView = textViewArr[i];
                if (textView != null) {
                    textView.setTextColor(iH1);
                }
            }
            int iO1 = mcVar.o1(context);
            TextView[] textViewArr2 = {(AppCompatTextView) this.c.getRoot().findViewById(R.id.txtIndexRowDuration)};
            for (int i2 = 0; i2 < 1; i2++) {
                TextView textView2 = textViewArr2[i2];
                if (textView2 != null) {
                    textView2.setTextColor(iO1);
                }
            }
            int iO12 = mcVar.o1(context);
            ImageView[] imageViewArr = {(AppCompatImageView) this.c.getRoot().findViewById(R.id.imgIndexRowTimeOutline)};
            for (int i3 = 0; i3 < 1; i3++) {
                ImageView imageView = imageViewArr[i3];
                if (imageView != null) {
                    imageView.setColorFilter(iO12);
                }
            }
        }
        if (this.g) {
            zn znVar2 = this.h;
            if (znVar2 == null) {
                kb.m("item");
                throw null;
            }
            if (!znVar2.isPlayable()) {
                int iV = mcVar.v(context);
                TextView[] textViewArr3 = {(AppCompatTextView) this.c.getRoot().findViewById(R.id.txtIndexRowNum), (AppCompatTextView) this.c.getRoot().findViewById(R.id.txtIndexRowTitle), (AppCompatTextView) this.c.getRoot().findViewById(R.id.txtIndexRowDuration)};
                for (int i4 = 0; i4 < 3; i4++) {
                    TextView textView3 = textViewArr3[i4];
                    if (textView3 != null) {
                        textView3.setTextColor(iV);
                    }
                }
                int iV2 = mcVar.v(context);
                ImageView[] imageViewArr2 = {(AppCompatImageView) this.c.getRoot().findViewById(R.id.imgIndexRowTimeOutline)};
                for (int i5 = 0; i5 < 1; i5++) {
                    ImageView imageView2 = imageViewArr2[i5];
                    if (imageView2 != null) {
                        imageView2.setColorFilter(iV2);
                    }
                }
            }
        } else {
            int iO13 = mcVar.o1(context);
            TextView[] textViewArr4 = {(AppCompatTextView) this.c.getRoot().findViewById(R.id.txtIndexRowSize)};
            for (int i6 = 0; i6 < 1; i6++) {
                TextView textView4 = textViewArr4[i6];
                if (textView4 != null) {
                    textView4.setTextColor(iO13);
                }
            }
            int iO14 = mcVar.o1(context);
            ImageView[] imageViewArr3 = {(AppCompatImageView) this.c.getRoot().findViewById(R.id.imgIndexRowDownload)};
            for (int i7 = 0; i7 < 1; i7++) {
                ImageView imageView3 = imageViewArr3[i7];
                if (imageView3 != null) {
                    imageView3.setColorFilter(iO14);
                }
            }
            if (Build.VERSION.SDK_INT >= 21) {
                ((FrameLayout) this.c.getRoot().findViewById(R.id.flIndexRowDownloadContainer)).setBackground(mcVar.P(this.c.getRoot().getContext()));
            }
        }
        zn znVar3 = this.h;
        if (znVar3 == null) {
            kb.m("item");
            throw null;
        }
        if (znVar3.getDownloadId() == -123456) {
            int iH12 = mcVar.H1(context);
            TextView[] textViewArr5 = {(AppCompatTextView) this.c.getRoot().findViewById(R.id.txtSampleFullIndexHeaderTitle)};
            for (int i8 = 0; i8 < 1; i8++) {
                TextView textView5 = textViewArr5[i8];
                if (textView5 != null) {
                    textView5.setTextColor(iH12);
                }
            }
        }
    }

    @Override // dn0.a
    public void j() {
        en0 en0Var = this.i;
        if (en0Var != null) {
            c(en0Var);
        } else {
            kb.m("dlStateSwitcher");
            throw null;
        }
    }

    @Override // defpackage.qk, android.view.View.OnClickListener
    public void onClick(View view) {
        kb.f(view, "v");
        zn znVar = this.h;
        if (znVar == null) {
            kb.m("item");
            throw null;
        }
        if (!znVar.isPlayable()) {
            ((AppCompatTextView) this.c.getRoot().findViewById(R.id.txtIndexRowTitle)).setSelected(true);
            return;
        }
        dk.a aVar = this.e;
        if (aVar != null) {
            aVar.i1(getAdapterPosition(), view);
        }
    }

    @Override // dn0.a
    public void p1() {
        en0 en0Var = this.i;
        if (en0Var != null) {
            c(en0Var);
        } else {
            kb.m("dlStateSwitcher");
            throw null;
        }
    }
}
