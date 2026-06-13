package defpackage;

import android.content.ContentResolver;
import android.net.Uri;
import androidx.annotation.NonNull;
import defpackage.ed0;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public abstract class fu1<T> implements ed0<T> {
    public final Uri a;
    public final ContentResolver b;
    public T c;

    public fu1(ContentResolver contentResolver, Uri uri) {
        this.b = contentResolver;
        this.a = uri;
    }

    @Override // defpackage.ed0
    public final void b() {
        T t = this.c;
        if (t != null) {
            try {
                d(t);
            } catch (IOException unused) {
            }
        }
    }

    @Override // defpackage.ed0
    public final void c(@NonNull vk2 vk2Var, @NonNull ed0.a<? super T> aVar) {
        try {
            T tF = f(this.a, this.b);
            this.c = tF;
            aVar.f(tF);
        } catch (FileNotFoundException e) {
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

    public abstract T f(Uri uri, ContentResolver contentResolver);
}
