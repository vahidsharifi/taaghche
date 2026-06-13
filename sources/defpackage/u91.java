package defpackage;

import androidx.annotation.NonNull;
import androidx.lifecycle.AbstractSavedStateViewModelFactory;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import defpackage.v91;
import defpackage.vc0;
import java.io.Closeable;

/* JADX INFO: loaded from: classes2.dex */
public final class u91 extends AbstractSavedStateViewModelFactory {
    public final /* synthetic */ mu3 a;

    public u91(mu3 mu3Var) {
        this.a = mu3Var;
    }

    @Override // androidx.lifecycle.AbstractSavedStateViewModelFactory
    @NonNull
    public final <T extends ViewModel> T create(@NonNull String str, @NonNull Class<T> cls, @NonNull SavedStateHandle savedStateHandle) {
        final gy2 gy2Var = new gy2();
        vc0.k kVar = (vc0.k) this.a;
        kVar.getClass();
        savedStateHandle.getClass();
        kVar.c = savedStateHandle;
        kVar.d = gy2Var;
        ul2<ViewModel> ul2Var = ((v91.a) je0.p(new vc0.l(kVar.a, kVar.b), v91.a.class)).a().get(cls.getName());
        if (ul2Var != null) {
            T t = (T) ul2Var.get();
            t.addCloseable(new Closeable() { // from class: t91
                @Override // java.io.Closeable, java.lang.AutoCloseable
                public final void close() {
                    gy2Var.a();
                }
            });
            return t;
        }
        StringBuilder sbA = p12.a("Expected the @HiltViewModel-annotated class '");
        sbA.append(cls.getName());
        sbA.append("' to be available in the multi-binding of @HiltViewModelMap but none was found.");
        throw new IllegalStateException(sbA.toString());
    }
}
