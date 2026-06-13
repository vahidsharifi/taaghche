package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import defpackage.ed0;
import defpackage.t32;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi(29)
public final class vm2<DataT> implements t32<Uri, DataT> {
    public final Context a;
    public final t32<File, DataT> b;
    public final t32<Uri, DataT> c;
    public final Class<DataT> d;

    public static abstract class a<DataT> implements u32<Uri, DataT> {
        public final Context a;
        public final Class<DataT> b;

        public a(Context context, Class<DataT> cls) {
            this.a = context;
            this.b = cls;
        }

        @Override // defpackage.u32
        @NonNull
        public final t32<Uri, DataT> b(@NonNull a52 a52Var) {
            return new vm2(this.a, a52Var.b(File.class, this.b), a52Var.b(Uri.class, this.b), this.b);
        }

        @Override // defpackage.u32
        public final void teardown() {
        }
    }

    @RequiresApi(29)
    public static final class b extends a<ParcelFileDescriptor> {
        public b(Context context) {
            super(context, ParcelFileDescriptor.class);
        }
    }

    @RequiresApi(29)
    public static final class c extends a<InputStream> {
        public c(Context context) {
            super(context, InputStream.class);
        }
    }

    public static final class d<DataT> implements ed0<DataT> {
        public static final String[] k = {"_data"};
        public final Context a;
        public final t32<File, DataT> b;
        public final t32<Uri, DataT> c;
        public final Uri d;
        public final int e;
        public final int f;
        public final sc2 g;
        public final Class<DataT> h;
        public volatile boolean i;

        @Nullable
        public volatile ed0<DataT> j;

        public d(Context context, t32<File, DataT> t32Var, t32<Uri, DataT> t32Var2, Uri uri, int i, int i2, sc2 sc2Var, Class<DataT> cls) {
            this.a = context.getApplicationContext();
            this.b = t32Var;
            this.c = t32Var2;
            this.d = uri;
            this.e = i;
            this.f = i2;
            this.g = sc2Var;
            this.h = cls;
        }

        @Override // defpackage.ed0
        @NonNull
        public final Class<DataT> a() {
            return this.h;
        }

        @Override // defpackage.ed0
        public final void b() {
            ed0<DataT> ed0Var = this.j;
            if (ed0Var != null) {
                ed0Var.b();
            }
        }

        @Override // defpackage.ed0
        public final void c(@NonNull vk2 vk2Var, @NonNull ed0.a<? super DataT> aVar) throws Throwable {
            try {
                ed0<DataT> ed0VarD = d();
                if (ed0VarD == null) {
                    aVar.d(new IllegalArgumentException("Failed to build fetcher for: " + this.d));
                    return;
                }
                this.j = ed0VarD;
                if (this.i) {
                    cancel();
                } else {
                    ed0VarD.c(vk2Var, aVar);
                }
            } catch (FileNotFoundException e) {
                aVar.d(e);
            }
        }

        @Override // defpackage.ed0
        public final void cancel() {
            this.i = true;
            ed0<DataT> ed0Var = this.j;
            if (ed0Var != null) {
                ed0Var.cancel();
            }
        }

        @Nullable
        public final ed0<DataT> d() throws Throwable {
            t32.a<DataT> aVarB;
            Cursor cursor = null;
            if (Environment.isExternalStorageLegacy()) {
                t32<File, DataT> t32Var = this.b;
                Uri uri = this.d;
                try {
                    Cursor cursorQuery = this.a.getContentResolver().query(uri, k, null, null, null);
                    if (cursorQuery != null) {
                        try {
                            if (cursorQuery.moveToFirst()) {
                                String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                                if (TextUtils.isEmpty(string)) {
                                    throw new FileNotFoundException("File path was empty in media store for: " + uri);
                                }
                                File file = new File(string);
                                cursorQuery.close();
                                aVarB = t32Var.b(file, this.e, this.f, this.g);
                            }
                        } catch (Throwable th) {
                            th = th;
                            cursor = cursorQuery;
                            if (cursor != null) {
                                cursor.close();
                            }
                            throw th;
                        }
                    }
                    throw new FileNotFoundException("Failed to media store entry for: " + uri);
                } catch (Throwable th2) {
                    th = th2;
                }
            } else {
                aVarB = this.c.b(this.a.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION") == 0 ? MediaStore.setRequireOriginal(this.d) : this.d, this.e, this.f, this.g);
            }
            if (aVarB != null) {
                return aVarB.c;
            }
            return null;
        }

        @Override // defpackage.ed0
        @NonNull
        public final gd0 e() {
            return gd0.LOCAL;
        }
    }

    public vm2(Context context, t32<File, DataT> t32Var, t32<Uri, DataT> t32Var2, Class<DataT> cls) {
        this.a = context.getApplicationContext();
        this.b = t32Var;
        this.c = t32Var2;
        this.d = cls;
    }

    @Override // defpackage.t32
    public final boolean a(@NonNull Uri uri) {
        return Build.VERSION.SDK_INT >= 29 && fp0.u(uri);
    }

    @Override // defpackage.t32
    public final t32.a b(@NonNull Uri uri, int i, int i2, @NonNull sc2 sc2Var) {
        Uri uri2 = uri;
        return new t32.a(new ua2(uri2), new d(this.a, this.b, this.c, uri2, i, i2, sc2Var, this.d));
    }
}
