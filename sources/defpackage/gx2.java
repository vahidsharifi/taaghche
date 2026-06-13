package defpackage;

import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import androidx.annotation.NonNull;
import defpackage.t32;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class gx2<Data> implements t32<Integer, Data> {
    public final t32<Uri, Data> a;
    public final Resources b;

    public static final class a implements u32<Integer, AssetFileDescriptor> {
        public final Resources a;

        public a(Resources resources) {
            this.a = resources;
        }

        @Override // defpackage.u32
        public final t32<Integer, AssetFileDescriptor> b(a52 a52Var) {
            return new gx2(this.a, a52Var.b(Uri.class, AssetFileDescriptor.class));
        }

        @Override // defpackage.u32
        public final void teardown() {
        }
    }

    public static class b implements u32<Integer, ParcelFileDescriptor> {
        public final Resources a;

        public b(Resources resources) {
            this.a = resources;
        }

        @Override // defpackage.u32
        @NonNull
        public final t32<Integer, ParcelFileDescriptor> b(a52 a52Var) {
            return new gx2(this.a, a52Var.b(Uri.class, ParcelFileDescriptor.class));
        }

        @Override // defpackage.u32
        public final void teardown() {
        }
    }

    public static class c implements u32<Integer, InputStream> {
        public final Resources a;

        public c(Resources resources) {
            this.a = resources;
        }

        @Override // defpackage.u32
        @NonNull
        public final t32<Integer, InputStream> b(a52 a52Var) {
            return new gx2(this.a, a52Var.b(Uri.class, InputStream.class));
        }

        @Override // defpackage.u32
        public final void teardown() {
        }
    }

    public static class d implements u32<Integer, Uri> {
        public final Resources a;

        public d(Resources resources) {
            this.a = resources;
        }

        @Override // defpackage.u32
        @NonNull
        public final t32<Integer, Uri> b(a52 a52Var) {
            return new gx2(this.a, mq3.a);
        }

        @Override // defpackage.u32
        public final void teardown() {
        }
    }

    public gx2(Resources resources, t32<Uri, Data> t32Var) {
        this.b = resources;
        this.a = t32Var;
    }

    @Override // defpackage.t32
    public final /* bridge */ /* synthetic */ boolean a(@NonNull Integer num) {
        return true;
    }

    @Override // defpackage.t32
    public final t32.a b(@NonNull Integer num, int i, int i2, @NonNull sc2 sc2Var) {
        Uri uri;
        Integer num2 = num;
        try {
            uri = Uri.parse("android.resource://" + this.b.getResourcePackageName(num2.intValue()) + '/' + this.b.getResourceTypeName(num2.intValue()) + '/' + this.b.getResourceEntryName(num2.intValue()));
        } catch (Resources.NotFoundException unused) {
            if (Log.isLoggable("ResourceLoader", 5)) {
                l2.c(num2);
            }
            uri = null;
        }
        if (uri == null) {
            return null;
        }
        return this.a.b(uri, i, i2, sc2Var);
    }
}
