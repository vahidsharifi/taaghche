package defpackage;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes3.dex */
public class pf {
    public mc a;
    public ViewBinding b;
    public FragmentActivity c;
    public Context d;
    public boolean e;

    public final mc a() {
        mc mcVar = this.a;
        if (mcVar != null) {
            return mcVar;
        }
        kb.m("appTheme");
        throw null;
    }

    public final ViewBinding b() {
        ViewBinding viewBinding = this.b;
        if (viewBinding != null) {
            return viewBinding;
        }
        kb.m("binding");
        throw null;
    }

    public void c(ViewBinding viewBinding, FragmentActivity fragmentActivity, boolean z) {
        this.b = viewBinding;
        this.c = fragmentActivity;
        this.e = z;
        mc mcVarB = qk3.b();
        kb.e(mcVarB, "getCurrentTheme()");
        this.a = mcVarB;
        Context context = viewBinding.getRoot().getContext();
        kb.e(context, "binding.root.context");
        this.d = context;
    }
}
