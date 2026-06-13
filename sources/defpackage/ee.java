package defpackage;

import android.graphics.Bitmap;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes.dex */
public final class ee implements yx1 {
    public final b a = new b();
    public final s71<a, Bitmap> b = new s71<>();

    @VisibleForTesting
    public static class a implements zj2 {
        public final b a;
        public int b;
        public int c;
        public Bitmap.Config d;

        public a(b bVar) {
            this.a = bVar;
        }

        @Override // defpackage.zj2
        public final void a() {
            this.a.h(this);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.b == aVar.b && this.c == aVar.c && this.d == aVar.d;
        }

        public final int hashCode() {
            int i = ((this.b * 31) + this.c) * 31;
            Bitmap.Config config = this.d;
            return i + (config != null ? config.hashCode() : 0);
        }

        public final String toString() {
            return ee.g(this.b, this.c, this.d);
        }
    }

    @VisibleForTesting
    public static class b extends qi {
        @Override // defpackage.qi
        public final zj2 d() {
            return new a(this);
        }
    }

    public static String g(int i, int i2, Bitmap.Config config) {
        return "[" + i + "x" + i2 + "], " + config;
    }

    @Override // defpackage.yx1
    public final void a(Bitmap bitmap) {
        b bVar = this.a;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Bitmap.Config config = bitmap.getConfig();
        a aVar = (a) bVar.e();
        aVar.b = width;
        aVar.c = height;
        aVar.d = config;
        this.b.b(aVar, bitmap);
    }

    @Override // defpackage.yx1
    public final Bitmap b(int i, int i2, Bitmap.Config config) {
        a aVar = (a) this.a.e();
        aVar.b = i;
        aVar.c = i2;
        aVar.d = config;
        return this.b.a(aVar);
    }

    @Override // defpackage.yx1
    public final Bitmap c() {
        return this.b.d();
    }

    @Override // defpackage.yx1
    public final String d(int i, int i2, Bitmap.Config config) {
        return g(i, i2, config);
    }

    @Override // defpackage.yx1
    public final int e(Bitmap bitmap) {
        return ns3.d(bitmap);
    }

    @Override // defpackage.yx1
    public final String f(Bitmap bitmap) {
        return g(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig());
    }

    public final String toString() {
        StringBuilder sbA = p12.a("AttributeStrategy:\n  ");
        sbA.append(this.b);
        return sbA.toString();
    }
}
