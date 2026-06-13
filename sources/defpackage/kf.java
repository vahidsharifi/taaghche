package defpackage;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentFactory;
import defpackage.ii2;
import defpackage.oh2;
import defpackage.xh2;

/* JADX INFO: loaded from: classes3.dex */
public final class kf extends FragmentFactory {
    public static final a a = new a();
    public static int b = 1;

    public static final class a {
    }

    @Override // androidx.fragment.app.FragmentFactory
    public final Fragment instantiate(ClassLoader classLoader, String str) {
        kb.f(classLoader, "classLoader");
        kb.f(str, "className");
        if (kb.a(str, oh2.class.getSimpleName())) {
            b = 1;
            oh2.a aVar = oh2.H;
            oh2 oh2Var = new oh2();
            oh2Var.setArguments(new Bundle());
            return oh2Var;
        }
        if (kb.a(str, ii2.class.getSimpleName())) {
            b = 2;
            ii2.a aVar2 = ii2.K;
            ii2 ii2Var = new ii2();
            ii2Var.setArguments(new Bundle());
            return ii2Var;
        }
        if (!kb.a(str, xh2.class.getSimpleName())) {
            Fragment fragmentInstantiate = super.instantiate(classLoader, str);
            kb.e(fragmentInstantiate, "super.instantiate(classLoader, className)");
            return fragmentInstantiate;
        }
        b = 3;
        xh2.a aVar3 = xh2.D;
        xh2 xh2Var = new xh2();
        xh2Var.setArguments(new Bundle());
        return xh2Var;
    }
}
