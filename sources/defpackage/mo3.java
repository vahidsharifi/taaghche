package defpackage;

import android.util.Base64;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.google.auto.value.AutoValue;
import defpackage.eh;

/* JADX INFO: loaded from: classes.dex */
@AutoValue
public abstract class mo3 {

    @AutoValue.Builder
    public static abstract class a {
        public abstract mo3 a();

        public abstract a b(String str);

        @RestrictTo({RestrictTo.Scope.LIBRARY})
        public abstract a c(uk2 uk2Var);
    }

    public static a a() {
        eh.a aVar = new eh.a();
        aVar.c(uk2.DEFAULT);
        return aVar;
    }

    public abstract String b();

    @Nullable
    public abstract byte[] c();

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public abstract uk2 d();

    public final String toString() {
        Object[] objArr = new Object[3];
        objArr[0] = b();
        objArr[1] = d();
        objArr[2] = c() == null ? "" : Base64.encodeToString(c(), 2);
        return String.format("TransportContext(%s, %s, %s)", objArr);
    }
}
