package androidx.navigation;

import androidx.annotation.IdRes;
import defpackage.kb;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@NavDestinationDsl
public class NavGraphBuilder extends NavDestinationBuilder<NavGraph> {
    private final List<NavDestination> destinations;
    private final NavigatorProvider provider;
    private int startDestination;

    /* JADX WARN: Illegal instructions before constructor call */
    public NavGraphBuilder(NavigatorProvider navigatorProvider, @IdRes int i, @IdRes int i2) {
        kb.g(navigatorProvider, "provider");
        Navigator navigator = navigatorProvider.getNavigator((Class<Navigator>) NavGraphNavigator.class);
        kb.b(navigator, "getNavigator(clazz.java)");
        super(navigator, i);
        this.provider = navigatorProvider;
        this.startDestination = i2;
        this.destinations = new ArrayList();
    }

    public final void addDestination(NavDestination navDestination) {
        kb.g(navDestination, "destination");
        this.destinations.add(navDestination);
    }

    public final <D extends NavDestination> void destination(NavDestinationBuilder<? extends D> navDestinationBuilder) {
        kb.g(navDestinationBuilder, "navDestination");
        this.destinations.add(navDestinationBuilder.build());
    }

    public final NavigatorProvider getProvider() {
        return this.provider;
    }

    public final void unaryPlus(NavDestination navDestination) {
        kb.g(navDestination, "$this$unaryPlus");
        addDestination(navDestination);
    }

    @Override // androidx.navigation.NavDestinationBuilder
    public NavGraph build() {
        NavGraph navGraph = (NavGraph) super.build();
        navGraph.addDestinations(this.destinations);
        int i = this.startDestination;
        if (i == 0) {
            throw new IllegalStateException("You must set a startDestination");
        }
        navGraph.setStartDestination(i);
        return navGraph;
    }
}
