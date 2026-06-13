package androidx.navigation;

import defpackage.jq3;
import defpackage.kb;
import defpackage.y31;

/* JADX INFO: loaded from: classes.dex */
public final class NavOptionsBuilderKt {
    public static final NavOptions navOptions(y31<? super NavOptionsBuilder, jq3> y31Var) {
        kb.g(y31Var, "optionsBuilder");
        NavOptionsBuilder navOptionsBuilder = new NavOptionsBuilder();
        y31Var.invoke(navOptionsBuilder);
        return navOptionsBuilder.build$navigation_common_ktx_release();
    }
}
