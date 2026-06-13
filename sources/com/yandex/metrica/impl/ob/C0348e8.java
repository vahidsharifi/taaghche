package com.yandex.metrica.impl.ob;

import android.net.LocalServerSocket;
import android.net.LocalSocket;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ac.CrashpadServiceHelper;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.e8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@RequiresApi(21)
public class C0348e8 {

    @NonNull
    private final String a;
    private LocalServerSocket b;
    private volatile boolean c;

    @NonNull
    private final C0472j8 d;

    @NonNull
    private final Xm<String> e;

    @Nullable
    private final String f;
    private List<Xm<String>> g;
    private final Thread h;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.e8$a */
    public class a extends Thread {
        public a() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (C0348e8.this.c) {
                try {
                    LocalSocket localSocketAccept = C0348e8.this.b.accept();
                    byte[] bArr = new byte[256];
                    int i = localSocketAccept.getInputStream().read(bArr);
                    localSocketAccept.close();
                    byte[] bArr2 = new byte[i];
                    System.arraycopy(bArr, 0, bArr2, 0, i);
                    C0348e8.a(C0348e8.this, new String(bArr2));
                } catch (Throwable unused) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.e8$b */
    public class b implements Xm<String> {
        @Override // com.yandex.metrica.impl.ob.Xm
        public void b(@NonNull String str) {
            CrashpadServiceHelper.setUpServiceHelper(str);
        }
    }

    public C0348e8(@NonNull String str, @Nullable String str2) {
        this(str, str2, C0472j8.a(), new b());
    }

    @VisibleForTesting
    public C0348e8(@NonNull String str, @Nullable String str2, @NonNull C0472j8 c0472j8, @NonNull Xm<String> xm) {
        this.c = false;
        this.g = new LinkedList();
        this.h = new a();
        this.a = str;
        this.f = str2;
        this.d = c0472j8;
        this.e = xm;
    }

    public void a(@NonNull Xm<String> xm) {
        synchronized (this) {
            this.g.add(xm);
        }
        if (this.c || this.f == null) {
            return;
        }
        synchronized (this) {
            if (!this.c) {
                try {
                    if (this.d.b()) {
                        this.b = new LocalServerSocket(this.a);
                        this.c = true;
                        this.e.b(this.f);
                        this.h.start();
                    }
                } catch (Throwable unused) {
                }
            }
        }
    }

    public synchronized void b(@NonNull Xm<String> xm) {
        this.g.remove(xm);
    }

    public static void a(C0348e8 c0348e8, String str) {
        synchronized (c0348e8) {
            Iterator<Xm<String>> it = c0348e8.g.iterator();
            while (it.hasNext()) {
                it.next().b(str);
            }
        }
    }
}
