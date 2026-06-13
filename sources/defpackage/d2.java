package defpackage;

import android.content.Context;
import com.facebook.c;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class d2 implements Runnable {
    public final /* synthetic */ long a;
    public final /* synthetic */ String b;
    public final /* synthetic */ Context c;

    public d2(long j, String str, Context context) {
        this.a = j;
        this.b = str;
        this.c = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (b2.e == null) {
            b2.e = new y83(Long.valueOf(this.a), null);
            z83.a(this.b, b2.g, this.c);
        } else if (b2.e.b != null) {
            long jLongValue = this.a - b2.e.b.longValue();
            HashSet<uv1> hashSet = c.a;
            at3.d();
            if (jLongValue > (vx0.b(c.c) == null ? 60 : r0.b) * 1000) {
                z83.b(this.b, b2.e, b2.g);
                z83.a(this.b, b2.g, this.c);
                b2.e = new y83(Long.valueOf(this.a), null);
            } else if (jLongValue > 1000) {
                b2.e.c++;
            }
        }
        b2.e.b = Long.valueOf(this.a);
        b2.e.a();
    }
}
