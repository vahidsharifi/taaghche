package defpackage;

import androidx.annotation.NonNull;
import defpackage.t32;
import java.io.InputStream;
import java.net.URL;

/* JADX INFO: loaded from: classes.dex */
public final class wr3 implements t32<URL, InputStream> {
    public final t32<t61, InputStream> a;

    public static class a implements u32<URL, InputStream> {
        @Override // defpackage.u32
        @NonNull
        public final t32<URL, InputStream> b(a52 a52Var) {
            return new wr3(a52Var.b(t61.class, InputStream.class));
        }

        @Override // defpackage.u32
        public final void teardown() {
        }
    }

    public wr3(t32<t61, InputStream> t32Var) {
        this.a = t32Var;
    }

    @Override // defpackage.t32
    public final /* bridge */ /* synthetic */ boolean a(@NonNull URL url) {
        return true;
    }

    @Override // defpackage.t32
    public final t32.a<InputStream> b(@NonNull URL url, int i, int i2, @NonNull sc2 sc2Var) {
        return this.a.b(new t61(url), i, i2, sc2Var);
    }
}
