package defpackage;

import androidx.annotation.Nullable;
import com.google.auto.value.AutoValue;
import defpackage.vg;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@AutoValue
public abstract class vt0 {

    @AutoValue.Builder
    public static abstract class a {
        public final a a(String str, int i) {
            d().put(str, String.valueOf(i));
            return this;
        }

        public final a b(String str, String str2) {
            d().put(str, str2);
            return this;
        }

        public abstract vt0 c();

        public abstract Map<String, String> d();
    }

    public final String a(String str) {
        String str2 = b().get(str);
        return str2 == null ? "" : str2;
    }

    public abstract Map<String, String> b();

    @Nullable
    public abstract Integer c();

    public abstract kq0 d();

    public abstract long e();

    public final int f(String str) {
        String str2 = b().get(str);
        if (str2 == null) {
            return 0;
        }
        return Integer.valueOf(str2).intValue();
    }

    public abstract String g();

    public abstract long h();

    public final a i() {
        vg.b bVar = new vg.b();
        bVar.g(g());
        bVar.b = c();
        bVar.e(d());
        bVar.f(e());
        bVar.h(h());
        bVar.f = new HashMap(b());
        return bVar;
    }
}
