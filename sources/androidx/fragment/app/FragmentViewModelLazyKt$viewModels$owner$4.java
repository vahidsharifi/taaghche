package androidx.fragment.app;

import androidx.lifecycle.ViewModelStoreOwner;
import defpackage.fp1;
import defpackage.w31;

/* JADX INFO: loaded from: classes.dex */
public final class FragmentViewModelLazyKt$viewModels$owner$4 extends fp1 implements w31<ViewModelStoreOwner> {
    public final /* synthetic */ w31<ViewModelStoreOwner> $ownerProducer;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FragmentViewModelLazyKt$viewModels$owner$4(w31<? extends ViewModelStoreOwner> w31Var) {
        super(0);
        this.$ownerProducer = w31Var;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // defpackage.w31
    public final ViewModelStoreOwner invoke() {
        return this.$ownerProducer.invoke();
    }
}
