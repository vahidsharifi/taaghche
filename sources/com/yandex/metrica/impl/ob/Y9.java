package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class Y9<T> implements Z9<T> {

    @NonNull
    private final Z9<T> a;

    @NonNull
    private final C0438hn b;

    public Y9(@NonNull Z9<T> z9, @NonNull C0438hn c0438hn) {
        this.a = z9;
        this.b = c0438hn;
    }

    @Override // com.yandex.metrica.impl.ob.Z9
    @NonNull
    public byte[] a(@NonNull T t) {
        try {
            return this.b.a(this.a.a(t));
        } catch (Throwable unused) {
            return new byte[0];
        }
    }

    @Override // com.yandex.metrica.impl.ob.Z9
    @NonNull
    public T a(@NonNull byte[] bArr) throws IOException {
        try {
            C0438hn c0438hn = this.b;
            c0438hn.getClass();
            return this.a.a(c0438hn.a(bArr, 0, bArr.length));
        } catch (Throwable th) {
            throw new IOException(th);
        }
    }

    @Override // com.yandex.metrica.impl.ob.Z9
    @NonNull
    public T a() {
        return this.a.a();
    }
}
