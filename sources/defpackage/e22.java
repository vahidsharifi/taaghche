package defpackage;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.NonNull;
import com.google.android.exoplayer2.util.MimeTypes;
import defpackage.bl3;
import defpackage.t32;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class e22 implements t32<Uri, InputStream> {
    public final Context a;

    public static class a implements u32<Uri, InputStream> {
        public final Context a;

        public a(Context context) {
            this.a = context;
        }

        @Override // defpackage.u32
        @NonNull
        public final t32<Uri, InputStream> b(a52 a52Var) {
            return new e22(this.a);
        }

        @Override // defpackage.u32
        public final void teardown() {
        }
    }

    public e22(Context context) {
        this.a = context.getApplicationContext();
    }

    @Override // defpackage.t32
    public final boolean a(@NonNull Uri uri) {
        Uri uri2 = uri;
        return fp0.u(uri2) && !uri2.getPathSegments().contains(MimeTypes.BASE_TYPE_VIDEO);
    }

    @Override // defpackage.t32
    public final t32.a<InputStream> b(@NonNull Uri uri, int i, int i2, @NonNull sc2 sc2Var) {
        Uri uri2 = uri;
        if (!(i != Integer.MIN_VALUE && i2 != Integer.MIN_VALUE && i <= 512 && i2 <= 384)) {
            return null;
        }
        ua2 ua2Var = new ua2(uri2);
        Context context = this.a;
        return new t32.a<>(ua2Var, bl3.d(context, uri2, new bl3.a(context.getContentResolver())));
    }
}
