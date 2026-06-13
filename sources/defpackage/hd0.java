package defpackage;

import android.util.Base64;
import androidx.annotation.NonNull;
import defpackage.ed0;
import defpackage.t32;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class hd0<Model, Data> implements t32<Model, Data> {
    public final a<Data> a;

    public interface a<Data> {
    }

    public static final class b<Data> implements ed0<Data> {
        public final String a;
        public final a<Data> b;

        /* JADX INFO: Incorrect field signature: TData; */
        public ByteArrayInputStream c;

        public b(String str, a<Data> aVar) {
            this.a = str;
            this.b = aVar;
        }

        @Override // defpackage.ed0
        @NonNull
        public final Class<Data> a() {
            ((c.a) this.b).getClass();
            return InputStream.class;
        }

        @Override // defpackage.ed0
        public final void b() {
            try {
                a<Data> aVar = this.b;
                ByteArrayInputStream byteArrayInputStream = this.c;
                ((c.a) aVar).getClass();
                byteArrayInputStream.close();
            } catch (IOException unused) {
            }
        }

        @Override // defpackage.ed0
        public final void c(@NonNull vk2 vk2Var, @NonNull ed0.a<? super Data> aVar) {
            try {
                Object objA = ((c.a) this.b).a(this.a);
                this.c = (ByteArrayInputStream) objA;
                aVar.f(objA);
            } catch (IllegalArgumentException e) {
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

    public static final class c<Model> implements u32<Model, InputStream> {
        public final a<InputStream> a = new a();

        public class a implements a<InputStream> {
            public final Object a(String str) {
                if (!str.startsWith("data:image")) {
                    throw new IllegalArgumentException("Not a valid image data URL.");
                }
                int iIndexOf = str.indexOf(44);
                if (iIndexOf == -1) {
                    throw new IllegalArgumentException("Missing comma in data URL.");
                }
                if (str.substring(0, iIndexOf).endsWith(";base64")) {
                    return new ByteArrayInputStream(Base64.decode(str.substring(iIndexOf + 1), 0));
                }
                throw new IllegalArgumentException("Not a base64 image data URL.");
            }
        }

        @Override // defpackage.u32
        @NonNull
        public final t32<Model, InputStream> b(@NonNull a52 a52Var) {
            return new hd0(this.a);
        }

        @Override // defpackage.u32
        public final void teardown() {
        }
    }

    public hd0(a<Data> aVar) {
        this.a = aVar;
    }

    @Override // defpackage.t32
    public final boolean a(@NonNull Model model) {
        return model.toString().startsWith("data:image");
    }

    @Override // defpackage.t32
    public final t32.a<Data> b(@NonNull Model model, int i, int i2, @NonNull sc2 sc2Var) {
        return new t32.a<>(new ua2(model), new b(model.toString(), this.a));
    }
}
