package androidx.lifecycle.viewmodel;

import androidx.lifecycle.ViewModel;
import defpackage.kb;
import defpackage.y31;

/* JADX INFO: loaded from: classes.dex */
public final class ViewModelInitializer<T extends ViewModel> {
    private final Class<T> clazz;
    private final y31<CreationExtras, T> initializer;

    /* JADX WARN: Multi-variable type inference failed */
    public ViewModelInitializer(Class<T> cls, y31<? super CreationExtras, ? extends T> y31Var) {
        kb.f(cls, "clazz");
        kb.f(y31Var, "initializer");
        this.clazz = cls;
        this.initializer = y31Var;
    }

    public final Class<T> getClazz$lifecycle_viewmodel_release() {
        return this.clazz;
    }

    public final y31<CreationExtras, T> getInitializer$lifecycle_viewmodel_release() {
        return this.initializer;
    }
}
