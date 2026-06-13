package androidx.navigation;

import defpackage.kb;
import defpackage.un1;
import defpackage.y53;

/* JADX INFO: loaded from: classes.dex */
public final class NavigatorProviderKt {
    public static final <T extends Navigator<? extends NavDestination>> T get(NavigatorProvider navigatorProvider, String str) {
        kb.g(navigatorProvider, "$this$get");
        kb.g(str, "name");
        T t = (T) navigatorProvider.getNavigator(str);
        kb.b(t, "getNavigator(name)");
        return t;
    }

    public static final void plusAssign(NavigatorProvider navigatorProvider, Navigator<? extends NavDestination> navigator) {
        kb.g(navigatorProvider, "$this$plusAssign");
        kb.g(navigator, "navigator");
        navigatorProvider.addNavigator(navigator);
    }

    public static final Navigator<? extends NavDestination> set(NavigatorProvider navigatorProvider, String str, Navigator<? extends NavDestination> navigator) {
        kb.g(navigatorProvider, "$this$set");
        kb.g(str, "name");
        kb.g(navigator, "navigator");
        return navigatorProvider.addNavigator(str, navigator);
    }

    public static final <T extends Navigator<? extends NavDestination>> T get(NavigatorProvider navigatorProvider, un1<T> un1Var) {
        kb.g(navigatorProvider, "$this$get");
        kb.g(un1Var, "clazz");
        T t = (T) navigatorProvider.getNavigator(y53.e(un1Var));
        kb.b(t, "getNavigator(clazz.java)");
        return t;
    }
}
