package defpackage;

import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.webkit.ProxyConfig;
import defpackage.t32;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class sf1 implements t32<Uri, InputStream> {
    public static final Set<String> b = Collections.unmodifiableSet(new HashSet(Arrays.asList(ProxyConfig.MATCH_HTTP, "https")));
    public final t32<t61, InputStream> a;

    public static class a implements u32<Uri, InputStream> {
        @Override // defpackage.u32
        @NonNull
        public final t32<Uri, InputStream> b(a52 a52Var) {
            return new sf1(a52Var.b(t61.class, InputStream.class));
        }

        @Override // defpackage.u32
        public final void teardown() {
        }
    }

    public sf1(t32<t61, InputStream> t32Var) {
        this.a = t32Var;
    }

    @Override // defpackage.t32
    public final boolean a(@NonNull Uri uri) {
        return b.contains(uri.getScheme());
    }

    @Override // defpackage.t32
    public final t32.a<InputStream> b(@NonNull Uri uri, int i, int i2, @NonNull sc2 sc2Var) {
        return this.a.b(new t61(uri.toString()), i, i2, sc2Var);
    }
}
