package defpackage;

import android.content.res.AssetManager;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import androidx.annotation.NonNull;
import defpackage.t32;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class rd<Data> implements t32<Uri, Data> {
    public final AssetManager a;
    public final a<Data> b;

    public interface a<Data> {
        ed0<Data> a(AssetManager assetManager, String str);
    }

    public static class b implements u32<Uri, ParcelFileDescriptor>, a<ParcelFileDescriptor> {
        public final AssetManager a;

        public b(AssetManager assetManager) {
            this.a = assetManager;
        }

        @Override // rd.a
        public final ed0<ParcelFileDescriptor> a(AssetManager assetManager, String str) {
            return new fy0(assetManager, str);
        }

        @Override // defpackage.u32
        @NonNull
        public final t32<Uri, ParcelFileDescriptor> b(a52 a52Var) {
            return new rd(this.a, this);
        }

        @Override // defpackage.u32
        public final void teardown() {
        }
    }

    public static class c implements u32<Uri, InputStream>, a<InputStream> {
        public final AssetManager a;

        public c(AssetManager assetManager) {
            this.a = assetManager;
        }

        @Override // rd.a
        public final ed0<InputStream> a(AssetManager assetManager, String str) {
            return new jf3(assetManager, str);
        }

        @Override // defpackage.u32
        @NonNull
        public final t32<Uri, InputStream> b(a52 a52Var) {
            return new rd(this.a, this);
        }

        @Override // defpackage.u32
        public final void teardown() {
        }
    }

    public rd(AssetManager assetManager, a<Data> aVar) {
        this.a = assetManager;
        this.b = aVar;
    }

    @Override // defpackage.t32
    public final boolean a(@NonNull Uri uri) {
        Uri uri2 = uri;
        return np.COL_BOOK_FILE.equals(uri2.getScheme()) && !uri2.getPathSegments().isEmpty() && "android_asset".equals(uri2.getPathSegments().get(0));
    }

    @Override // defpackage.t32
    public final t32.a b(@NonNull Uri uri, int i, int i2, @NonNull sc2 sc2Var) {
        Uri uri2 = uri;
        return new t32.a(new ua2(uri2), this.b.a(this.a, uri2.toString().substring(22)));
    }
}
