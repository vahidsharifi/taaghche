package defpackage;

import androidx.annotation.NonNull;
import androidx.core.util.Pools;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class v32 {
    public final a52 a;
    public final a b;

    public static class a {
        public final Map<Class<?>, C0195a<?>> a = new HashMap();

        /* JADX INFO: renamed from: v32$a$a, reason: collision with other inner class name */
        public static class C0195a<Model> {
            public final List<t32<Model, ?>> a;

            public C0195a(List<t32<Model, ?>> list) {
                this.a = list;
            }
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public final <Model> void a(Class<Model> cls, List<t32<Model, ?>> list) {
            if (this.a.put((Class<?>) cls, new C0195a<>(list)) == null) {
                return;
            }
            throw new IllegalStateException("Already cached loaders for model: " + cls);
        }
    }

    public v32(@NonNull Pools.Pool<List<Throwable>> pool) {
        a52 a52Var = new a52(pool);
        this.b = new a();
        this.a = a52Var;
    }
}
