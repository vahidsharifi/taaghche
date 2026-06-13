package androidx.navigation.fragment;

import androidx.annotation.IdRes;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavDestinationBuilder;
import androidx.navigation.NavDestinationDsl;
import androidx.navigation.fragment.FragmentNavigator;
import defpackage.kb;
import defpackage.un1;
import defpackage.y53;

/* JADX INFO: loaded from: classes.dex */
@NavDestinationDsl
public final class FragmentNavigatorDestinationBuilder extends NavDestinationBuilder<FragmentNavigator.Destination> {
    private final un1<? extends Fragment> fragmentClass;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FragmentNavigatorDestinationBuilder(FragmentNavigator fragmentNavigator, @IdRes int i, un1<? extends Fragment> un1Var) {
        super(fragmentNavigator, i);
        kb.g(fragmentNavigator, "navigator");
        kb.g(un1Var, "fragmentClass");
        this.fragmentClass = un1Var;
    }

    @Override // androidx.navigation.NavDestinationBuilder
    public FragmentNavigator.Destination build() {
        FragmentNavigator.Destination destination = (FragmentNavigator.Destination) super.build();
        destination.setClassName(y53.e(this.fragmentClass).getName());
        return destination;
    }
}
