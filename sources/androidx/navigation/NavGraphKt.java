package androidx.navigation;

import androidx.annotation.IdRes;
import defpackage.kb;

/* JADX INFO: loaded from: classes.dex */
public final class NavGraphKt {
    public static final boolean contains(NavGraph navGraph, @IdRes int i) {
        kb.g(navGraph, "$this$contains");
        return navGraph.findNode(i) != null;
    }

    public static final NavDestination get(NavGraph navGraph, @IdRes int i) {
        kb.g(navGraph, "$this$get");
        NavDestination navDestinationFindNode = navGraph.findNode(i);
        if (navDestinationFindNode != null) {
            return navDestinationFindNode;
        }
        throw new IllegalArgumentException("No destination for " + i + " was found in " + navGraph);
    }

    public static final void minusAssign(NavGraph navGraph, NavDestination navDestination) {
        kb.g(navGraph, "$this$minusAssign");
        kb.g(navDestination, "node");
        navGraph.remove(navDestination);
    }

    public static final void plusAssign(NavGraph navGraph, NavDestination navDestination) {
        kb.g(navGraph, "$this$plusAssign");
        kb.g(navDestination, "node");
        navGraph.addDestination(navDestination);
    }

    public static final void plusAssign(NavGraph navGraph, NavGraph navGraph2) {
        kb.g(navGraph, "$this$plusAssign");
        kb.g(navGraph2, "other");
        navGraph.addAll(navGraph2);
    }
}
