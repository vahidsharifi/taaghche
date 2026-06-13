package defpackage;

import android.os.ParcelFileDescriptor;
import androidx.annotation.NonNull;
import defpackage.ed0;
import defpackage.t32;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class iy0<Data> implements t32<File, Data> {
    public final d<Data> a;

    public static class a<Data> implements u32<File, Data> {
        public final d<Data> a;

        public a(d<Data> dVar) {
            this.a = dVar;
        }

        @Override // defpackage.u32
        @NonNull
        public final t32<File, Data> b(@NonNull a52 a52Var) {
            return new iy0(this.a);
        }

        @Override // defpackage.u32
        public final void teardown() {
        }
    }

    public static class b extends a<ParcelFileDescriptor> {

        public class a implements d<ParcelFileDescriptor> {
            @Override // iy0.d
            public final Class<ParcelFileDescriptor> a() {
                return ParcelFileDescriptor.class;
            }

            @Override // iy0.d
            public final ParcelFileDescriptor b(File file) {
                return ParcelFileDescriptor.open(file, 268435456);
            }

            @Override // iy0.d
            public final void c(ParcelFileDescriptor parcelFileDescriptor) throws IOException {
                parcelFileDescriptor.close();
            }
        }

        public b() {
            super(new a());
        }
    }

    public static final class c<Data> implements ed0<Data> {
        public final File a;
        public final d<Data> b;
        public Data c;

        public c(File file, d<Data> dVar) {
            this.a = file;
            this.b = dVar;
        }

        @Override // defpackage.ed0
        @NonNull
        public final Class<Data> a() {
            return this.b.a();
        }

        @Override // defpackage.ed0
        public final void b() {
            Data data = this.c;
            if (data != null) {
                try {
                    this.b.c(data);
                } catch (IOException unused) {
                }
            }
        }

        /* JADX WARN: Type inference failed for: r2v3, types: [Data, java.lang.Object] */
        @Override // defpackage.ed0
        public final void c(@NonNull vk2 vk2Var, @NonNull ed0.a<? super Data> aVar) {
            try {
                Data dataB = this.b.b(this.a);
                this.c = dataB;
                aVar.f(dataB);
            } catch (FileNotFoundException e) {
                aVar.d(e);
            }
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

    public interface d<Data> {
        Class<Data> a();

        Data b(File file);

        void c(Data data);
    }

    public static class e extends a<InputStream> {

        public class a implements d<InputStream> {
            @Override // iy0.d
            public final Class<InputStream> a() {
                return InputStream.class;
            }

            @Override // iy0.d
            public final InputStream b(File file) {
                return new FileInputStream(file);
            }

            @Override // iy0.d
            public final void c(InputStream inputStream) throws IOException {
                inputStream.close();
            }
        }

        public e() {
            super(new a());
        }
    }

    public iy0(d<Data> dVar) {
        this.a = dVar;
    }

    @Override // defpackage.t32
    public final /* bridge */ /* synthetic */ boolean a(@NonNull File file) {
        return true;
    }

    @Override // defpackage.t32
    public final t32.a b(@NonNull File file, int i, int i2, @NonNull sc2 sc2Var) {
        File file2 = file;
        return new t32.a(new ua2(file2), new c(file2, this.a));
    }
}
