package com.yandex.metrica.impl.ob;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.C0837y;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class C implements C0837y.b {

    @NonNull
    private final List<Y1<C0663r0>> a;

    @Nullable
    private volatile C0663r0 b;

    @NonNull
    private final C0837y c;

    @NonNull
    private final InterfaceExecutorC0786vn d;

    public class a implements Y1<C0663r0> {
        public final /* synthetic */ String a;

        public a(C c, String str) {
            this.a = str;
        }

        @Override // com.yandex.metrica.impl.ob.Y1
        public void b(@NonNull C0663r0 c0663r0) {
            c0663r0.b(this.a);
        }
    }

    public C(@NonNull InterfaceExecutorC0786vn interfaceExecutorC0786vn) {
        this(interfaceExecutorC0786vn, Y.g().b());
    }

    public void a() {
        this.c.a(this, C0837y.a.CREATED);
    }

    @VisibleForTesting
    public C(@NonNull InterfaceExecutorC0786vn interfaceExecutorC0786vn, @NonNull C0837y c0837y) {
        this.a = new ArrayList();
        this.b = null;
        this.d = interfaceExecutorC0786vn;
        this.c = c0837y;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001c A[LOOP:0: B:9:0x0016->B:11:0x001c, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(@androidx.annotation.NonNull com.yandex.metrica.impl.ob.C0663r0 r3) {
        /*
            r2 = this;
            monitor-enter(r2)
            r2.b = r3     // Catch: java.lang.Throwable -> L2a
            monitor-enter(r2)     // Catch: java.lang.Throwable -> L2a
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L27
            java.util.List<com.yandex.metrica.impl.ob.Y1<com.yandex.metrica.impl.ob.r0>> r1 = r2.a     // Catch: java.lang.Throwable -> L27
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L27
            java.util.List<com.yandex.metrica.impl.ob.Y1<com.yandex.metrica.impl.ob.r0>> r1 = r2.a     // Catch: java.lang.Throwable -> L27
            r1.clear()     // Catch: java.lang.Throwable -> L27
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L2a
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L2a
            java.util.Iterator r0 = r0.iterator()
        L16:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L26
            java.lang.Object r1 = r0.next()
            com.yandex.metrica.impl.ob.Y1 r1 = (com.yandex.metrica.impl.ob.Y1) r1
            r1.b(r3)
            goto L16
        L26:
            return
        L27:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L2a
            throw r3     // Catch: java.lang.Throwable -> L2a
        L2a:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L2a
            goto L2e
        L2d:
            throw r3
        L2e:
            goto L2d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yandex.metrica.impl.ob.C.a(com.yandex.metrica.impl.ob.r0):void");
    }

    @Override // com.yandex.metrica.impl.ob.C0837y.b
    @MainThread
    public void a(@NonNull Activity activity, @NonNull C0837y.a aVar) {
        Intent intent;
        if (activity != null) {
            try {
                intent = activity.getIntent();
            } catch (Throwable unused) {
                intent = null;
            }
        } else {
            intent = null;
        }
        String dataString = intent != null ? intent.getDataString() : null;
        if (TextUtils.isEmpty(dataString)) {
            return;
        }
        a aVar2 = new a(this, dataString);
        synchronized (this) {
            C0663r0 c0663r0 = this.b;
            if (c0663r0 == null) {
                this.a.add(aVar2);
            } else {
                ((C0761un) this.d).execute(new B(this, aVar2, c0663r0));
            }
        }
    }
}
