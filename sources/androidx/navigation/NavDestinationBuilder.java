package androidx.navigation;

import androidx.annotation.IdRes;
import androidx.navigation.NavDestination;
import defpackage.jq3;
import defpackage.kb;
import defpackage.y31;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@NavDestinationDsl
public class NavDestinationBuilder<D extends NavDestination> {
    private Map<Integer, NavAction> actions;
    private Map<String, NavArgument> arguments;
    private List<NavDeepLink> deepLinks;
    private final int id;
    private CharSequence label;
    private final Navigator<? extends D> navigator;

    public NavDestinationBuilder(Navigator<? extends D> navigator, @IdRes int i) {
        kb.g(navigator, "navigator");
        this.navigator = navigator;
        this.id = i;
        this.arguments = new LinkedHashMap();
        this.deepLinks = new ArrayList();
        this.actions = new LinkedHashMap();
    }

    public final void action(int i, y31<? super NavActionBuilder, jq3> y31Var) {
        kb.g(y31Var, "actionBuilder");
        Map<Integer, NavAction> map = this.actions;
        Integer numValueOf = Integer.valueOf(i);
        NavActionBuilder navActionBuilder = new NavActionBuilder();
        y31Var.invoke(navActionBuilder);
        map.put(numValueOf, navActionBuilder.build$navigation_common_ktx_release());
    }

    public final void argument(String str, y31<? super NavArgumentBuilder, jq3> y31Var) {
        kb.g(str, "name");
        kb.g(y31Var, "argumentBuilder");
        Map<String, NavArgument> map = this.arguments;
        NavArgumentBuilder navArgumentBuilder = new NavArgumentBuilder();
        y31Var.invoke(navArgumentBuilder);
        map.put(str, navArgumentBuilder.build());
    }

    public D build() {
        D d = (D) this.navigator.createDestination();
        d.setId(this.id);
        d.setLabel(this.label);
        for (Map.Entry<String, NavArgument> entry : this.arguments.entrySet()) {
            d.addArgument(entry.getKey(), entry.getValue());
        }
        Iterator<T> it = this.deepLinks.iterator();
        while (it.hasNext()) {
            d.addDeepLink((NavDeepLink) it.next());
        }
        for (Map.Entry<Integer, NavAction> entry2 : this.actions.entrySet()) {
            d.putAction(entry2.getKey().intValue(), entry2.getValue());
        }
        return d;
    }

    public final void deepLink(String str) {
        kb.g(str, "uriPattern");
        this.deepLinks.add(new NavDeepLink(str));
    }

    public final int getId() {
        return this.id;
    }

    public final CharSequence getLabel() {
        return this.label;
    }

    public final Navigator<? extends D> getNavigator() {
        return this.navigator;
    }

    public final void setLabel(CharSequence charSequence) {
        this.label = charSequence;
    }

    public final void deepLink(y31<? super NavDeepLinkDslBuilder, jq3> y31Var) {
        kb.g(y31Var, "navDeepLink");
        List<NavDeepLink> list = this.deepLinks;
        NavDeepLinkDslBuilder navDeepLinkDslBuilder = new NavDeepLinkDslBuilder();
        y31Var.invoke(navDeepLinkDslBuilder);
        list.add(navDeepLinkDslBuilder.build$navigation_common_ktx_release());
    }
}
