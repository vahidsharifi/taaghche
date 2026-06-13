package com.facebook;

import android.os.Handler;
import com.facebook.GraphRequest;
import defpackage.at3;
import defpackage.uv1;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class g {
    public final GraphRequest a;
    public final Handler b;
    public final long c;
    public long d;
    public long e;
    public long f;

    public class a implements Runnable {
        public final /* synthetic */ GraphRequest.e a;
        public final /* synthetic */ long b;
        public final /* synthetic */ long c;

        public a(GraphRequest.e eVar, long j, long j2) {
            this.a = eVar;
            this.b = j;
            this.c = j2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.b();
        }
    }

    public g(Handler handler, GraphRequest graphRequest) {
        this.a = graphRequest;
        this.b = handler;
        HashSet<uv1> hashSet = c.a;
        at3.d();
        this.c = c.h.get();
    }

    public final void a() {
        long j = this.d;
        if (j > this.e) {
            GraphRequest.c cVar = this.a.f;
            long j2 = this.f;
            if (j2 <= 0 || !(cVar instanceof GraphRequest.e)) {
                return;
            }
            GraphRequest.e eVar = (GraphRequest.e) cVar;
            Handler handler = this.b;
            if (handler == null) {
                eVar.b();
            } else {
                handler.post(new a(eVar, j, j2));
            }
            this.e = this.d;
        }
    }
}
