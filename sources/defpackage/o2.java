package defpackage;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import defpackage.p2;
import defpackage.vc0;

/* JADX INFO: loaded from: classes2.dex */
public final class o2 implements ViewModelProvider.Factory {
    public final /* synthetic */ Context a;

    public o2(Context context) {
        this.a = context;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    @NonNull
    public final <T extends ViewModel> T create(@NonNull Class<T> cls) {
        return new p2.b(new vc0.d(((vc0.c) ((p2.a) cr0.a(this.a, p2.a.class)).k()).a));
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
        return ou3.b(this, cls, creationExtras);
    }
}
