package androidx.navigation;

import androidx.annotation.IdRes;
import defpackage.jq3;
import defpackage.kb;
import defpackage.y31;

/* JADX INFO: loaded from: classes.dex */
public final class NavGraphBuilderKt {
    public static final NavGraph navigation(NavigatorProvider navigatorProvider, @IdRes int i, @IdRes int i2, y31<? super NavGraphBuilder, jq3> y31Var) {
        kb.g(navigatorProvider, "$this$navigation");
        kb.g(y31Var, "builder");
        NavGraphBuilder navGraphBuilder = new NavGraphBuilder(navigatorProvider, i, i2);
        y31Var.invoke(navGraphBuilder);
        return navGraphBuilder.build();
    }

    public static /* synthetic */ NavGraph navigation$default(NavigatorProvider navigatorProvider, int i, int i2, y31 y31Var, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        kb.g(navigatorProvider, "$this$navigation");
        kb.g(y31Var, "builder");
        NavGraphBuilder navGraphBuilder = new NavGraphBuilder(navigatorProvider, i, i2);
        y31Var.invoke(navGraphBuilder);
        return navGraphBuilder.build();
    }

    public static final void navigation(NavGraphBuilder navGraphBuilder, @IdRes int i, @IdRes int i2, y31<? super NavGraphBuilder, jq3> y31Var) {
        kb.g(navGraphBuilder, "$this$navigation");
        kb.g(y31Var, "builder");
        NavGraphBuilder navGraphBuilder2 = new NavGraphBuilder(navGraphBuilder.getProvider(), i, i2);
        y31Var.invoke(navGraphBuilder2);
        navGraphBuilder.destination(navGraphBuilder2);
    }
}
