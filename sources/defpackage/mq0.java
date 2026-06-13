package defpackage;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class mq0 {
    public final List<a<?>> a = new ArrayList();

    public static final class a<T> {
        public final Class<T> a;
        public final lq0<T> b;

        public a(@NonNull Class<T> cls, @NonNull lq0<T> lq0Var) {
            this.a = cls;
            this.b = lq0Var;
        }
    }
}
