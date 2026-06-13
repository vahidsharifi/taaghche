package defpackage;

import androidx.annotation.NonNull;
import defpackage.ed0;
import defpackage.t32;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class ct<Data> implements t32<byte[], Data> {
    public final b<Data> a;

    public static class a implements u32<byte[], ByteBuffer> {

        /* JADX INFO: renamed from: ct$a$a, reason: collision with other inner class name */
        public class C0132a implements b<ByteBuffer> {
            @Override // ct.b
            public final Class<ByteBuffer> a() {
                return ByteBuffer.class;
            }

            @Override // ct.b
            public final ByteBuffer b(byte[] bArr) {
                return ByteBuffer.wrap(bArr);
            }
        }

        @Override // defpackage.u32
        @NonNull
        public final t32<byte[], ByteBuffer> b(@NonNull a52 a52Var) {
            return new ct(new C0132a());
        }

        @Override // defpackage.u32
        public final void teardown() {
        }
    }

    public interface b<Data> {
        Class<Data> a();

        Data b(byte[] bArr);
    }

    public static class c<Data> implements ed0<Data> {
        public final byte[] a;
        public final b<Data> b;

        public c(byte[] bArr, b<Data> bVar) {
            this.a = bArr;
            this.b = bVar;
        }

        @Override // defpackage.ed0
        @NonNull
        public final Class<Data> a() {
            return this.b.a();
        }

        @Override // defpackage.ed0
        public final void b() {
        }

        @Override // defpackage.ed0
        public final void c(@NonNull vk2 vk2Var, @NonNull ed0.a<? super Data> aVar) {
            aVar.f(this.b.b(this.a));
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

    public static class d implements u32<byte[], InputStream> {

        public class a implements b<InputStream> {
            @Override // ct.b
            public final Class<InputStream> a() {
                return InputStream.class;
            }

            @Override // ct.b
            public final InputStream b(byte[] bArr) {
                return new ByteArrayInputStream(bArr);
            }
        }

        @Override // defpackage.u32
        @NonNull
        public final t32<byte[], InputStream> b(@NonNull a52 a52Var) {
            return new ct(new a());
        }

        @Override // defpackage.u32
        public final void teardown() {
        }
    }

    public ct(b<Data> bVar) {
        this.a = bVar;
    }

    @Override // defpackage.t32
    public final /* bridge */ /* synthetic */ boolean a(@NonNull byte[] bArr) {
        return true;
    }

    @Override // defpackage.t32
    public final t32.a b(@NonNull byte[] bArr, int i, int i2, @NonNull sc2 sc2Var) {
        byte[] bArr2 = bArr;
        return new t32.a(new ua2(bArr2), new c(bArr2, this.a));
    }
}
