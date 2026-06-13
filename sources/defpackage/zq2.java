package defpackage;

import io.realm.m;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public final class zq2 implements Runnable {
    public final /* synthetic */ File a;
    public final /* synthetic */ m b;

    public zq2(File file, m mVar) {
        this.a = file;
        this.b = mVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        File file = this.a;
        if (file != null) {
            ar2.a(this.b.d, file);
        }
    }
}
