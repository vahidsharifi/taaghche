package androidx.lifecycle.viewmodel;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import defpackage.jq3;
import defpackage.kb;
import defpackage.y31;

/* JADX INFO: loaded from: classes.dex */
public final class InitializerViewModelFactoryKt {
    public static final /* synthetic */ <VM extends ViewModel> void initializer(InitializerViewModelFactoryBuilder initializerViewModelFactoryBuilder, y31<? super CreationExtras, ? extends VM> y31Var) {
        kb.f(initializerViewModelFactoryBuilder, "<this>");
        kb.f(y31Var, "initializer");
        kb.j();
        throw null;
    }

    public static final ViewModelProvider.Factory viewModelFactory(y31<? super InitializerViewModelFactoryBuilder, jq3> y31Var) {
        kb.f(y31Var, "builder");
        InitializerViewModelFactoryBuilder initializerViewModelFactoryBuilder = new InitializerViewModelFactoryBuilder();
        y31Var.invoke(initializerViewModelFactoryBuilder);
        return initializerViewModelFactoryBuilder.build();
    }
}
