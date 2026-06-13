package com.yandex.metrica.impl.ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.tg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0729tg {
    private final Map<String, C0704sg> a = new HashMap();

    @NonNull
    private final C0804wg b;

    @NonNull
    private final InterfaceExecutorC0786vn c;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.tg$a */
    public class a implements Runnable {
        public final /* synthetic */ Context a;

        public a(Context context) {
            this.a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0804wg c0804wg = C0729tg.this.b;
            Context context = this.a;
            c0804wg.getClass();
            C0517l3.a(context);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.tg$b */
    public static class b {
        private static final C0729tg a = new C0729tg(Y.g().c(), new C0804wg());
    }

    @VisibleForTesting
    public C0729tg(@NonNull InterfaceExecutorC0786vn interfaceExecutorC0786vn, @NonNull C0804wg c0804wg) {
        this.c = interfaceExecutorC0786vn;
        this.b = c0804wg;
    }

    @NonNull
    private C0704sg b(@NonNull Context context, @NonNull String str) {
        this.b.getClass();
        if (C0517l3.k() == null) {
            ((C0761un) this.c).execute(new a(context));
        }
        C0704sg c0704sg = new C0704sg(this.c, context, str);
        this.a.put(str, c0704sg);
        return c0704sg;
    }

    @NonNull
    public static C0729tg a() {
        return b.a;
    }

    @NonNull
    public C0704sg a(@NonNull Context context, @NonNull String str) {
        C0704sg c0704sg = this.a.get(str);
        if (c0704sg == null) {
            synchronized (this.a) {
                c0704sg = this.a.get(str);
                if (c0704sg == null) {
                    C0704sg c0704sgB = b(context, str);
                    c0704sgB.d(str);
                    c0704sg = c0704sgB;
                }
            }
        }
        return c0704sg;
    }

    @NonNull
    public C0704sg a(@NonNull Context context, @NonNull com.yandex.metrica.a aVar) {
        C0704sg c0704sg = this.a.get(aVar.apiKey);
        if (c0704sg == null) {
            synchronized (this.a) {
                c0704sg = this.a.get(aVar.apiKey);
                if (c0704sg == null) {
                    C0704sg c0704sgB = b(context, aVar.apiKey);
                    c0704sgB.a(aVar);
                    c0704sg = c0704sgB;
                }
            }
        }
        return c0704sg;
    }
}
