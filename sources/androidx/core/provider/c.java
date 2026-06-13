package androidx.core.provider;

import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.core.provider.FontsContractCompat;
import androidx.core.provider.f;
import defpackage.lu;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    @NonNull
    public final FontsContractCompat.FontRequestCallback a;

    @NonNull
    public final Handler b;

    public c(@NonNull FontsContractCompat.FontRequestCallback fontRequestCallback, @NonNull Handler handler) {
        this.a = fontRequestCallback;
        this.b = handler;
    }

    public final void a(@NonNull f.d dVar) {
        int i = dVar.b;
        if (!(i == 0)) {
            this.b.post(new b(this.a, i));
        } else {
            this.b.post(new a(this.a, dVar.a));
        }
    }

    public c(@NonNull FontsContractCompat.FontRequestCallback fontRequestCallback) {
        this.a = fontRequestCallback;
        this.b = lu.b();
    }
}
