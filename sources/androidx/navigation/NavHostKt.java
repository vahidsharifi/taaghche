package androidx.navigation;

import androidx.annotation.IdRes;
import defpackage.jq3;
import defpackage.kb;
import defpackage.y31;

/* JADX INFO: loaded from: classes.dex */
public final class NavHostKt {
    public static final NavGraph createGraph(NavHost navHost, @IdRes int i, @IdRes int i2, y31<? super NavGraphBuilder, jq3> y31Var) {
        kb.g(navHost, "$this$createGraph");
        kb.g(y31Var, "builder");
        NavController navController = navHost.getNavController();
        kb.b(navController, "navController");
        NavigatorProvider navigatorProvider = navController.getNavigatorProvider();
        kb.b(navigatorProvider, "navigatorProvider");
        NavGraphBuilder navGraphBuilder = new NavGraphBuilder(navigatorProvider, i, i2);
        y31Var.invoke(navGraphBuilder);
        return navGraphBuilder.build();
    }

    public static /* synthetic */ NavGraph createGraph$default(NavHost navHost, int i, int i2, y31 y31Var, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        kb.g(navHost, "$this$createGraph");
        kb.g(y31Var, "builder");
        NavController navController = navHost.getNavController();
        kb.b(navController, "navController");
        NavigatorProvider navigatorProvider = navController.getNavigatorProvider();
        kb.b(navigatorProvider, "navigatorProvider");
        NavGraphBuilder navGraphBuilder = new NavGraphBuilder(navigatorProvider, i, i2);
        y31Var.invoke(navGraphBuilder);
        return navGraphBuilder.build();
    }
}
