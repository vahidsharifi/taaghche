package androidx.navigation;

import androidx.annotation.IdRes;
import defpackage.jq3;
import defpackage.kb;
import defpackage.y31;

/* JADX INFO: loaded from: classes.dex */
public final class NavControllerKt {
    public static final NavGraph createGraph(NavController navController, @IdRes int i, @IdRes int i2, y31<? super NavGraphBuilder, jq3> y31Var) {
        kb.g(navController, "$this$createGraph");
        kb.g(y31Var, "builder");
        NavigatorProvider navigatorProvider = navController.getNavigatorProvider();
        kb.b(navigatorProvider, "navigatorProvider");
        NavGraphBuilder navGraphBuilder = new NavGraphBuilder(navigatorProvider, i, i2);
        y31Var.invoke(navGraphBuilder);
        return navGraphBuilder.build();
    }

    public static /* synthetic */ NavGraph createGraph$default(NavController navController, int i, int i2, y31 y31Var, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        kb.g(navController, "$this$createGraph");
        kb.g(y31Var, "builder");
        NavigatorProvider navigatorProvider = navController.getNavigatorProvider();
        kb.b(navigatorProvider, "navigatorProvider");
        NavGraphBuilder navGraphBuilder = new NavGraphBuilder(navigatorProvider, i, i2);
        y31Var.invoke(navGraphBuilder);
        return navGraphBuilder.build();
    }
}
