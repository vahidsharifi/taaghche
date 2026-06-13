package androidx.lifecycle;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import defpackage.ah0;
import defpackage.bq1;
import defpackage.fp1;
import defpackage.kb;
import defpackage.un1;
import defpackage.w31;
import defpackage.y53;

/* JADX INFO: loaded from: classes.dex */
public final class ViewModelLazy<VM extends ViewModel> implements bq1<VM> {
    private VM cached;
    private final w31<CreationExtras> extrasProducer;
    private final w31<ViewModelProvider.Factory> factoryProducer;
    private final w31<ViewModelStore> storeProducer;
    private final un1<VM> viewModelClass;

    public static final class a extends fp1 implements w31<CreationExtras.Empty> {
        public static final a a = new a();

        public a() {
            super(0);
        }

        @Override // defpackage.w31
        public final CreationExtras.Empty invoke() {
            return CreationExtras.Empty.INSTANCE;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ViewModelLazy(un1<VM> un1Var, w31<? extends ViewModelStore> w31Var, w31<? extends ViewModelProvider.Factory> w31Var2) {
        this(un1Var, w31Var, w31Var2, null, 8, null);
        kb.f(un1Var, "viewModelClass");
        kb.f(w31Var, "storeProducer");
        kb.f(w31Var2, "factoryProducer");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ViewModelLazy(un1<VM> un1Var, w31<? extends ViewModelStore> w31Var, w31<? extends ViewModelProvider.Factory> w31Var2, w31<? extends CreationExtras> w31Var3) {
        kb.f(un1Var, "viewModelClass");
        kb.f(w31Var, "storeProducer");
        kb.f(w31Var2, "factoryProducer");
        kb.f(w31Var3, "extrasProducer");
        this.viewModelClass = un1Var;
        this.storeProducer = w31Var;
        this.factoryProducer = w31Var2;
        this.extrasProducer = w31Var3;
    }

    public boolean isInitialized() {
        return this.cached != null;
    }

    @Override // defpackage.bq1
    public VM getValue() {
        VM vm = this.cached;
        if (vm != null) {
            return vm;
        }
        VM vm2 = (VM) new ViewModelProvider(this.storeProducer.invoke(), this.factoryProducer.invoke(), this.extrasProducer.invoke()).get(y53.e(this.viewModelClass));
        this.cached = vm2;
        return vm2;
    }

    public /* synthetic */ ViewModelLazy(un1 un1Var, w31 w31Var, w31 w31Var2, w31 w31Var3, int i, ah0 ah0Var) {
        this(un1Var, w31Var, w31Var2, (i & 8) != 0 ? a.a : w31Var3);
    }
}
