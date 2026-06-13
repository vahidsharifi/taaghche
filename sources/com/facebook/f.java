package com.facebook;

import android.os.Handler;
import com.facebook.e;
import defpackage.at3;
import defpackage.tw2;
import defpackage.uv1;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class f extends FilterOutputStream implements tw2 {
    public final Map<GraphRequest, g> a;
    public final e b;
    public final long c;
    public long d;
    public long e;
    public long f;
    public g g;

    public class a implements Runnable {
        public final /* synthetic */ e.b a;

        public a(e.b bVar) {
            this.a = bVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            e.b bVar = this.a;
            e eVar = f.this.b;
            bVar.b();
        }
    }

    public f(OutputStream outputStream, e eVar, Map<GraphRequest, g> map, long j) {
        super(outputStream);
        this.b = eVar;
        this.a = map;
        this.f = j;
        HashSet<uv1> hashSet = c.a;
        at3.d();
        this.c = c.h.get();
    }

    @Override // defpackage.tw2
    public final void a(GraphRequest graphRequest) {
        this.g = graphRequest != null ? this.a.get(graphRequest) : null;
    }

    public final void b(long j) {
        g gVar = this.g;
        if (gVar != null) {
            long j2 = gVar.d + j;
            gVar.d = j2;
            if (j2 >= gVar.e + gVar.c || j2 >= gVar.f) {
                gVar.a();
            }
        }
        long j3 = this.d + j;
        this.d = j3;
        if (j3 >= this.e + this.c || j3 >= this.f) {
            g();
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        super.close();
        Iterator<g> it = this.a.values().iterator();
        while (it.hasNext()) {
            it.next().a();
        }
        g();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.ArrayList, java.util.List<com.facebook.e$a>] */
    public final void g() {
        if (this.d > this.e) {
            for (e.a aVar : this.b.d) {
                if (aVar instanceof e.b) {
                    Handler handler = this.b.a;
                    e.b bVar = (e.b) aVar;
                    if (handler == null) {
                        bVar.b();
                    } else {
                        handler.post(new a(bVar));
                    }
                }
            }
            this.e = this.d;
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr) throws IOException {
        ((FilterOutputStream) this).out.write(bArr);
        b(bArr.length);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) throws IOException {
        ((FilterOutputStream) this).out.write(bArr, i, i2);
        b(i2);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(int i) throws IOException {
        ((FilterOutputStream) this).out.write(i);
        b(1L);
    }
}
