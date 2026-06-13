package androidx.fragment.app;

import android.os.Bundle;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import defpackage.jq3;
import defpackage.kb;
import defpackage.m41;
import defpackage.u21;

/* JADX INFO: loaded from: classes.dex */
public final class FragmentKt {
    public static final void clearFragmentResult(Fragment fragment, String str) {
        kb.f(fragment, "<this>");
        kb.f(str, "requestKey");
        fragment.getParentFragmentManager().clearFragmentResult(str);
    }

    public static final void clearFragmentResultListener(Fragment fragment, String str) {
        kb.f(fragment, "<this>");
        kb.f(str, "requestKey");
        fragment.getParentFragmentManager().clearFragmentResultListener(str);
    }

    public static final void setFragmentResult(Fragment fragment, String str, Bundle bundle) {
        kb.f(fragment, "<this>");
        kb.f(str, "requestKey");
        kb.f(bundle, "result");
        fragment.getParentFragmentManager().setFragmentResult(str, bundle);
    }

    public static final void setFragmentResultListener(Fragment fragment, String str, m41<? super String, ? super Bundle, jq3> m41Var) {
        kb.f(fragment, "<this>");
        kb.f(str, "requestKey");
        kb.f(m41Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        fragment.getParentFragmentManager().setFragmentResultListener(str, fragment, new u21(m41Var));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setFragmentResultListener$lambda-0, reason: not valid java name */
    public static final void m10setFragmentResultListener$lambda0(m41 m41Var, String str, Bundle bundle) {
        kb.f(m41Var, "$tmp0");
        kb.f(str, "p0");
        kb.f(bundle, "p1");
        m41Var.mo4invoke(str, bundle);
    }
}
