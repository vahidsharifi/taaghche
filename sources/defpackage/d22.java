package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import defpackage.ed0;
import defpackage.t32;
import java.io.File;
import java.io.FileNotFoundException;

/* JADX INFO: loaded from: classes.dex */
public final class d22 implements t32<Uri, File> {
    public final Context a;

    public static final class a implements u32<Uri, File> {
        public final Context a;

        public a(Context context) {
            this.a = context;
        }

        @Override // defpackage.u32
        @NonNull
        public final t32<Uri, File> b(a52 a52Var) {
            return new d22(this.a);
        }

        @Override // defpackage.u32
        public final void teardown() {
        }
    }

    public static class b implements ed0<File> {
        public static final String[] c = {"_data"};
        public final Context a;
        public final Uri b;

        public b(Context context, Uri uri) {
            this.a = context;
            this.b = uri;
        }

        @Override // defpackage.ed0
        @NonNull
        public final Class<File> a() {
            return File.class;
        }

        @Override // defpackage.ed0
        public final void b() {
        }

        @Override // defpackage.ed0
        public final void c(@NonNull vk2 vk2Var, @NonNull ed0.a<? super File> aVar) {
            Cursor cursorQuery = this.a.getContentResolver().query(this.b, c, null, null, null);
            if (cursorQuery != null) {
                try {
                    string = cursorQuery.moveToFirst() ? cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data")) : null;
                } finally {
                    cursorQuery.close();
                }
            }
            if (!TextUtils.isEmpty(string)) {
                aVar.f(new File(string));
                return;
            }
            StringBuilder sbA = p12.a("Failed to find file path for: ");
            sbA.append(this.b);
            aVar.d(new FileNotFoundException(sbA.toString()));
        }

        @Override // defpackage.ed0
        public final void cancel() {
        }

        @Override // defpackage.ed0
        @NonNull
        public final gd0 e() {
            return gd0.LOCAL;
        }
    }

    public d22(Context context) {
        this.a = context;
    }

    @Override // defpackage.t32
    public final boolean a(@NonNull Uri uri) {
        return fp0.u(uri);
    }

    @Override // defpackage.t32
    public final t32.a<File> b(@NonNull Uri uri, int i, int i2, @NonNull sc2 sc2Var) {
        Uri uri2 = uri;
        return new t32.a<>(new ua2(uri2), new b(this.a, uri2));
    }
}
