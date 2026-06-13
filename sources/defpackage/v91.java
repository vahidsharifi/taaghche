package defpackage;

import androidx.annotation.NonNull;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class v91 implements ViewModelProvider.Factory {
    public final Set<String> a;
    public final ViewModelProvider.Factory b;
    public final u91 c;

    public interface a {
        Map<String, ul2<ViewModel>> a();
    }

    public v91(@NonNull Set set, @NonNull ViewModelProvider.Factory factory, @NonNull mu3 mu3Var) {
        this.a = set;
        this.b = factory;
        this.c = new u91(mu3Var);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    @NonNull
    public final <T extends ViewModel> T create(@NonNull Class<T> cls, @NonNull CreationExtras creationExtras) {
        return this.a.contains(cls.getName()) ? (T) this.c.create(cls, creationExtras) : (T) this.b.create(cls, creationExtras);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    @NonNull
    public final <T extends ViewModel> T create(@NonNull Class<T> cls) {
        if (this.a.contains(cls.getName())) {
            return (T) this.c.create(cls);
        }
        return (T) this.b.create(cls);
    }
}
