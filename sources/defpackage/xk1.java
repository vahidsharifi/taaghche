package defpackage;

import android.os.Build;
import android.widget.FrameLayout;
import androidx.lifecycle.Observer;
import com.google.firebase.messaging.Constants;
import defpackage.zx2;
import ir.mservices.mybook.slider.IntroSliderActivity;
import ir.mservices.presentation.databinding.NoConnectionLayoutBinding;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class xk1 implements Observer {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xk1(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.a) {
            case 0:
                bl1 bl1Var = (bl1) this.b;
                Boolean bool = (Boolean) obj;
                int i = bl1.A;
                kb.f(bl1Var, "this$0");
                kb.e(bool, Constants.IPC_BUNDLE_KEY_SEND_ERROR);
                if (bool.booleanValue()) {
                    bl1Var.R2();
                    FrameLayout frameLayout = bl1Var.s;
                    if (frameLayout != null) {
                        NoConnectionLayoutBinding noConnectionLayoutBinding = bl1Var.y;
                        if (noConnectionLayoutBinding == null) {
                            kb.m("noConnectionBinding");
                            throw null;
                        }
                        frameLayout.addView(noConnectionLayoutBinding.getRoot());
                    }
                    mc mcVarB = qk3.b();
                    kb.e(mcVarB, "getCurrentTheme()");
                    bl1Var.N2(mcVarB);
                    return;
                }
                return;
            default:
                IntroSliderActivity introSliderActivity = (IntroSliderActivity) this.b;
                zx2 zx2Var = (zx2) obj;
                int i2 = IntroSliderActivity.l;
                kb.f(introSliderActivity, "this$0");
                if (zx2Var instanceof zx2.c) {
                    introSliderActivity.N().d(new z61((String) ((zx2.c) zx2Var).a));
                    return;
                }
                if (zx2Var instanceof zx2.b) {
                    introSliderActivity.N().d(new wv1(((zx2.b) zx2Var).a));
                    return;
                }
                if (!(zx2Var instanceof zx2.a) || ((zx2.a) zx2Var).a) {
                    return;
                }
                if (Build.VERSION.SDK_INT >= 17) {
                    introSliderActivity.isDestroyed();
                    return;
                } else {
                    introSliderActivity.isFinishing();
                    return;
                }
        }
    }
}
