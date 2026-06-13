package androidx.navigation;

import androidx.annotation.IdRes;
import androidx.annotation.MainThread;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import defpackage.ao1;
import defpackage.bq1;
import defpackage.fp1;
import defpackage.kb;
import defpackage.t81;
import defpackage.w31;

/* JADX INFO: loaded from: classes.dex */
public final class NavGraphViewModelLazyKt {

    /* JADX INFO: renamed from: androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$1, reason: invalid class name */
    public static final class AnonymousClass1 extends fp1 implements w31<ViewModelProvider.Factory> {
        public final /* synthetic */ bq1 $backStackEntry;
        public final /* synthetic */ ao1 $backStackEntry$metadata;
        public final /* synthetic */ w31 $factoryProducer;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(w31 w31Var, bq1 bq1Var, ao1 ao1Var) {
            super(0);
            this.$factoryProducer = w31Var;
            this.$backStackEntry = bq1Var;
            this.$backStackEntry$metadata = ao1Var;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.w31
        public final ViewModelProvider.Factory invoke() {
            ViewModelProvider.Factory factory;
            w31 w31Var = this.$factoryProducer;
            if (w31Var != null && (factory = (ViewModelProvider.Factory) w31Var.invoke()) != null) {
                return factory;
            }
            NavBackStackEntry navBackStackEntry = (NavBackStackEntry) this.$backStackEntry.getValue();
            kb.b(navBackStackEntry, "backStackEntry");
            ViewModelProvider.Factory defaultViewModelProviderFactory = navBackStackEntry.getDefaultViewModelProviderFactory();
            kb.b(defaultViewModelProviderFactory, "backStackEntry.defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    @MainThread
    public static final /* synthetic */ <VM extends ViewModel> bq1<VM> navGraphViewModels(Fragment fragment, @IdRes int i, w31<? extends ViewModelProvider.Factory> w31Var) {
        kb.g(fragment, "$this$navGraphViewModels");
        new NavGraphViewModelLazyKt$navGraphViewModels$storeProducer$1(t81.o(new NavGraphViewModelLazyKt$navGraphViewModels$backStackEntry$2(fragment, i)), null);
        kb.j();
        throw null;
    }

    public static /* synthetic */ bq1 navGraphViewModels$default(Fragment fragment, int i, w31 w31Var, int i2, Object obj) {
        kb.g(fragment, "$this$navGraphViewModels");
        new NavGraphViewModelLazyKt$navGraphViewModels$storeProducer$1(t81.o(new NavGraphViewModelLazyKt$navGraphViewModels$backStackEntry$2(fragment, i)), null);
        kb.j();
        throw null;
    }
}
