package defpackage;

import android.content.res.AssetManager;
import androidx.annotation.NonNull;
import defpackage.ed0;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public abstract class qd<T> implements ed0<T> {
    public final String a;
    public final AssetManager b;
    public T c;

    public qd(AssetManager assetManager, String str) {
        this.b = assetManager;
        this.a = str;
    }

    @Override // defpackage.ed0
    public final void b() {
        T t = this.c;
        if (t == null) {
            return;
        }
        try {
            d(t);
        } catch (IOException unused) {
        }
    }

    @Override // defpackage.ed0
    public final void c(@NonNull vk2 vk2Var, @NonNull ed0.a<? super T> aVar) {
        try {
            T tF = f(this.b, this.a);
            this.c = tF;
            aVar.f(tF);
        } catch (IOException e) {
            aVar.d(e);
        }
    }

    @Override // defpackage.ed0
    public final void cancel() {
    }

    public abstract void d(T t);

    @Override // defpackage.ed0
    @NonNull
    public final gd0 e() {
        return gd0.LOCAL;
    }

    public abstract T f(AssetManager assetManager, String str);
}
