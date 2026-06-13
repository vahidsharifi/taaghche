package com.yandex.metrica.impl.ob;

import android.app.Activity;
import android.content.Context;
import com.yandex.metrica.IReporter;
import com.yandex.metrica.impl.ob.C0837y;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.i0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0440i0 {
    private Context a;
    private final C0837y.b b;
    private final C0837y c;
    private final IReporter d;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.i0$a */
    public static final class a implements C0837y.b {
        public a() {
        }

        @Override // com.yandex.metrica.impl.ob.C0837y.b
        public final void a(Activity activity, C0837y.a aVar) {
            int iOrdinal = aVar.ordinal();
            if (iOrdinal == 1) {
                C0440i0.this.d.resumeSession();
            } else {
                if (iOrdinal != 2) {
                    return;
                }
                C0440i0.this.d.pauseSession();
            }
        }
    }

    public C0440i0(C0837y c0837y) {
        this(c0837y, null, 2);
    }

    public C0440i0(C0837y c0837y, IReporter iReporter) {
        this.c = c0837y;
        this.d = iReporter;
        this.b = new a();
    }

    public final synchronized void a(Context context) {
        if (this.a == null) {
            Context applicationContext = context.getApplicationContext();
            this.c.a(applicationContext);
            this.c.a(this.b, C0837y.a.RESUMED, C0837y.a.PAUSED);
            this.a = applicationContext;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C0440i0(C0837y c0837y, IReporter iReporter, int i) {
        W0 w0A;
        if ((i & 2) != 0) {
            w0A = Rh.a();
            defpackage.kb.e(w0A, "YandexMetricaSelfReportFacade.getReporter()");
        } else {
            w0A = null;
        }
        this(c0837y, w0A);
    }
}
