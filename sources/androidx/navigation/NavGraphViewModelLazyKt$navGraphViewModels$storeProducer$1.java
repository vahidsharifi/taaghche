package androidx.navigation;

import androidx.lifecycle.ViewModelStore;
import defpackage.ao1;
import defpackage.bq1;
import defpackage.fp1;
import defpackage.kb;
import defpackage.w31;

/* JADX INFO: loaded from: classes.dex */
public final class NavGraphViewModelLazyKt$navGraphViewModels$storeProducer$1 extends fp1 implements w31<ViewModelStore> {
    public final /* synthetic */ bq1 $backStackEntry;
    public final /* synthetic */ ao1 $backStackEntry$metadata;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavGraphViewModelLazyKt$navGraphViewModels$storeProducer$1(bq1 bq1Var, ao1 ao1Var) {
        super(0);
        this.$backStackEntry = bq1Var;
        this.$backStackEntry$metadata = ao1Var;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // defpackage.w31
    public final ViewModelStore invoke() {
        NavBackStackEntry navBackStackEntry = (NavBackStackEntry) this.$backStackEntry.getValue();
        kb.b(navBackStackEntry, "backStackEntry");
        ViewModelStore viewModelStore = navBackStackEntry.getViewModelStore();
        kb.b(viewModelStore, "backStackEntry.viewModelStore");
        return viewModelStore;
    }
}
