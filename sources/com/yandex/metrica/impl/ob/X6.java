package com.yandex.metrica.impl.ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@RequiresApi(21)
public class X6 implements W6 {

    @NonNull
    private final List<Xm<String>> a;

    @NonNull
    private final C0348e8 b;

    @NonNull
    private final Xm<String> c;

    public class a implements Xm<String> {
        public a() {
        }

        @Override // com.yandex.metrica.impl.ob.Xm
        public void b(@NonNull String str) {
            X6.a(X6.this, str);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public X6(@NonNull Context context) {
        String str;
        String strA = C0439i.a(context);
        File noBackupFilesDir = U2.a(21) ? context.getNoBackupFilesDir() : context.getFilesDir();
        if (noBackupFilesDir == null) {
            str = null;
        } else {
            str = noBackupFilesDir.getAbsolutePath() + "/appmetrica_native_crashes";
        }
        this(new C0348e8(strA, str));
    }

    @Override // com.yandex.metrica.impl.ob.W6
    public synchronized void a(@NonNull Xm<String> xm) {
        this.a.add(xm);
    }

    @Override // com.yandex.metrica.impl.ob.W6
    public synchronized void b(@NonNull Xm<String> xm) {
        this.a.remove(xm);
    }

    @Override // com.yandex.metrica.impl.ob.F2
    public void a() {
        this.b.a(this.c);
    }

    @Override // com.yandex.metrica.impl.ob.F2
    public void b() {
        this.b.b(this.c);
    }

    public static void a(X6 x6, String str) {
        ArrayList arrayList;
        synchronized (x6) {
            arrayList = new ArrayList(x6.a);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((Xm) it.next()).b(str);
        }
    }

    @VisibleForTesting
    public X6(@NonNull C0348e8 c0348e8) {
        this.a = new ArrayList();
        this.c = new a();
        this.b = c0348e8;
    }
}
