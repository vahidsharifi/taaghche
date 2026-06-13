package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.impl.ob.Td;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;

/* JADX INFO: loaded from: classes2.dex */
class Wh implements Td.a {
    public final /* synthetic */ Hi a;
    public final /* synthetic */ File b;
    public final /* synthetic */ C0433hi c;
    public final /* synthetic */ Xh d;

    public Wh(Xh xh, Hi hi, File file, C0433hi c0433hi) {
        this.d = xh;
        this.a = hi;
        this.b = file;
        this.c = c0433hi;
    }

    @Override // com.yandex.metrica.impl.ob.Td.a
    public void a(@NonNull String str, @NonNull byte[] bArr) {
        FileOutputStream fileOutputStream;
        Xh.a(this.d, this.a.i);
        Xh.c(this.d);
        this.d.e.b(str);
        Xh xh = this.d;
        File file = this.b;
        xh.getClass();
        try {
            fileOutputStream = new FileOutputStream(file);
            try {
                fileOutputStream.write(bArr);
                fileOutputStream.flush();
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            fileOutputStream = null;
        }
        U2.a((Closeable) fileOutputStream);
        this.c.a(this.b);
    }

    @Override // com.yandex.metrica.impl.ob.Td.a
    @Nullable
    public String b() {
        return this.d.e.b();
    }

    @Override // com.yandex.metrica.impl.ob.Td.a
    public void c() {
        Xh.a(this.d, this.a.h);
        Xh.c(this.d);
    }

    @Override // com.yandex.metrica.impl.ob.Td.a
    public void a() {
        Xh.a(this.d, this.a.i);
        Xh.c(this.d);
        this.c.a(this.b);
    }
}
