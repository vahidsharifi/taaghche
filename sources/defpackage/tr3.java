package defpackage;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import androidx.annotation.NonNull;
import com.google.firebase.analytics.FirebaseAnalytics;
import defpackage.t32;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class tr3<Data> implements t32<Uri, Data> {
    public static final Set<String> b = Collections.unmodifiableSet(new HashSet(Arrays.asList(np.COL_BOOK_FILE, "android.resource", FirebaseAnalytics.Param.CONTENT)));
    public final c<Data> a;

    public static final class a implements u32<Uri, AssetFileDescriptor>, c<AssetFileDescriptor> {
        public final ContentResolver a;

        public a(ContentResolver contentResolver) {
            this.a = contentResolver;
        }

        @Override // tr3.c
        public final ed0<AssetFileDescriptor> a(Uri uri) {
            return new od(this.a, uri);
        }

        @Override // defpackage.u32
        public final t32<Uri, AssetFileDescriptor> b(a52 a52Var) {
            return new tr3(this);
        }

        @Override // defpackage.u32
        public final void teardown() {
        }
    }

    public static class b implements u32<Uri, ParcelFileDescriptor>, c<ParcelFileDescriptor> {
        public final ContentResolver a;

        public b(ContentResolver contentResolver) {
            this.a = contentResolver;
        }

        @Override // tr3.c
        public final ed0<ParcelFileDescriptor> a(Uri uri) {
            return new gy0(this.a, uri);
        }

        @Override // defpackage.u32
        @NonNull
        public final t32<Uri, ParcelFileDescriptor> b(a52 a52Var) {
            return new tr3(this);
        }

        @Override // defpackage.u32
        public final void teardown() {
        }
    }

    public interface c<Data> {
        ed0<Data> a(Uri uri);
    }

    public static class d implements u32<Uri, InputStream>, c<InputStream> {
        public final ContentResolver a;

        public d(ContentResolver contentResolver) {
            this.a = contentResolver;
        }

        @Override // tr3.c
        public final ed0<InputStream> a(Uri uri) {
            return new nf3(this.a, uri);
        }

        @Override // defpackage.u32
        @NonNull
        public final t32<Uri, InputStream> b(a52 a52Var) {
            return new tr3(this);
        }

        @Override // defpackage.u32
        public final void teardown() {
        }
    }

    public tr3(c<Data> cVar) {
        this.a = cVar;
    }

    @Override // defpackage.t32
    public final boolean a(@NonNull Uri uri) {
        return b.contains(uri.getScheme());
    }

    @Override // defpackage.t32
    public final t32.a b(@NonNull Uri uri, int i, int i2, @NonNull sc2 sc2Var) {
        Uri uri2 = uri;
        return new t32.a(new ua2(uri2), this.a.a(uri2));
    }
}
