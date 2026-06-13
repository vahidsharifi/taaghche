package defpackage;

import androidx.annotation.NonNull;
import defpackage.ed0;
import defpackage.t32;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class ft implements t32<File, ByteBuffer> {

    public static final class a implements ed0<ByteBuffer> {
        public final File a;

        public a(File file) {
            this.a = file;
        }

        @Override // defpackage.ed0
        @NonNull
        public final Class<ByteBuffer> a() {
            return ByteBuffer.class;
        }

        @Override // defpackage.ed0
        public final void b() {
        }

        @Override // defpackage.ed0
        public final void c(@NonNull vk2 vk2Var, @NonNull ed0.a<? super ByteBuffer> aVar) {
            try {
                aVar.f(it.a(this.a));
            } catch (IOException e) {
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

    public static class b implements u32<File, ByteBuffer> {
        @Override // defpackage.u32
        @NonNull
        public final t32<File, ByteBuffer> b(@NonNull a52 a52Var) {
            return new ft();
        }

        @Override // defpackage.u32
        public final void teardown() {
        }
    }

    @Override // defpackage.t32
    public final /* bridge */ /* synthetic */ boolean a(@NonNull File file) {
        return true;
    }

    @Override // defpackage.t32
    public final t32.a<ByteBuffer> b(@NonNull File file, int i, int i2, @NonNull sc2 sc2Var) {
        File file2 = file;
        return new t32.a<>(new ua2(file2), new a(file2));
    }
}
