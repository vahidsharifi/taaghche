package defpackage;

import android.os.Handler;
import com.facebook.GraphRequest;
import com.facebook.g;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class nl2 extends OutputStream implements tw2 {
    public final Map<GraphRequest, g> a = new HashMap();
    public final Handler b;
    public GraphRequest c;
    public g d;
    public int e;

    public nl2(Handler handler) {
        this.b = handler;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.HashMap, java.util.Map<com.facebook.GraphRequest, com.facebook.g>] */
    @Override // defpackage.tw2
    public final void a(GraphRequest graphRequest) {
        this.c = graphRequest;
        this.d = graphRequest != null ? (g) this.a.get(graphRequest) : null;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.HashMap, java.util.Map<com.facebook.GraphRequest, com.facebook.g>] */
    public final void b(long j) {
        if (this.d == null) {
            g gVar = new g(this.b, this.c);
            this.d = gVar;
            this.a.put(this.c, gVar);
        }
        this.d.f += j;
        this.e = (int) (((long) this.e) + j);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) {
        b(bArr.length);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) {
        b(i2);
    }

    @Override // java.io.OutputStream
    public final void write(int i) {
        b(1L);
    }
}
