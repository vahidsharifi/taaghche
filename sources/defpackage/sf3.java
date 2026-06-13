package defpackage;

import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import defpackage.t32;
import java.io.File;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class sf3<Data> implements t32<String, Data> {
    public final t32<Uri, Data> a;

    public static final class a implements u32<String, AssetFileDescriptor> {
        @Override // defpackage.u32
        public final t32<String, AssetFileDescriptor> b(@NonNull a52 a52Var) {
            return new sf3(a52Var.b(Uri.class, AssetFileDescriptor.class));
        }

        @Override // defpackage.u32
        public final void teardown() {
        }
    }

    public static class b implements u32<String, ParcelFileDescriptor> {
        @Override // defpackage.u32
        @NonNull
        public final t32<String, ParcelFileDescriptor> b(@NonNull a52 a52Var) {
            return new sf3(a52Var.b(Uri.class, ParcelFileDescriptor.class));
        }

        @Override // defpackage.u32
        public final void teardown() {
        }
    }

    public static class c implements u32<String, InputStream> {
        @Override // defpackage.u32
        @NonNull
        public final t32<String, InputStream> b(@NonNull a52 a52Var) {
            return new sf3(a52Var.b(Uri.class, InputStream.class));
        }

        @Override // defpackage.u32
        public final void teardown() {
        }
    }

    public sf3(t32<Uri, Data> t32Var) {
        this.a = t32Var;
    }

    @Override // defpackage.t32
    public final /* bridge */ /* synthetic */ boolean a(@NonNull String str) {
        return true;
    }

    @Override // defpackage.t32
    public final t32.a b(@NonNull String str, int i, int i2, @NonNull sc2 sc2Var) {
        Uri uriFromFile;
        String str2 = str;
        if (TextUtils.isEmpty(str2)) {
            uriFromFile = null;
        } else if (str2.charAt(0) == '/') {
            uriFromFile = Uri.fromFile(new File(str2));
        } else {
            Uri uri = Uri.parse(str2);
            uriFromFile = uri.getScheme() == null ? Uri.fromFile(new File(str2)) : uri;
        }
        if (uriFromFile == null || !this.a.a(uriFromFile)) {
            return null;
        }
        return this.a.b(uriFromFile, i, i2, sc2Var);
    }
}
