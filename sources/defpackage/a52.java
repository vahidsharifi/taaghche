package defpackage;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.Pools;
import com.bumptech.glide.Registry;
import defpackage.t32;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class a52 {
    public static final c e = new c();
    public static final t32<Object, Object> f = new a();
    public final List<b<?, ?>> a;
    public final c b;
    public final Set<b<?, ?>> c;
    public final Pools.Pool<List<Throwable>> d;

    public static class a implements t32<Object, Object> {
        @Override // defpackage.t32
        public final boolean a(@NonNull Object obj) {
            return false;
        }

        @Override // defpackage.t32
        @Nullable
        public final t32.a<Object> b(@NonNull Object obj, int i, int i2, @NonNull sc2 sc2Var) {
            return null;
        }
    }

    public static class b<Model, Data> {
        public final Class<Model> a;
        public final Class<Data> b;
        public final u32<? extends Model, ? extends Data> c;

        public b(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull u32<? extends Model, ? extends Data> u32Var) {
            this.a = cls;
            this.b = cls2;
            this.c = u32Var;
        }

        public final boolean a(@NonNull Class<?> cls) {
            return this.a.isAssignableFrom(cls);
        }
    }

    public static class c {
    }

    public a52(@NonNull Pools.Pool<List<Throwable>> pool) {
        c cVar = e;
        this.a = new ArrayList();
        this.c = new HashSet();
        this.d = pool;
        this.b = cVar;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final synchronized <Model, Data> void a(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull u32<? extends Model, ? extends Data> u32Var) {
        b<?, ?> bVar = new b<>(cls, cls2, u32Var);
        List<b<?, ?>> list = this.a;
        list.add(list.size(), bVar);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @NonNull
    public final synchronized <Model, Data> t32<Model, Data> b(@NonNull Class<Model> cls, @NonNull Class<Data> cls2) {
        try {
            ArrayList arrayList = new ArrayList();
            boolean z = false;
            for (b<?, ?> bVar : this.a) {
                if (this.c.contains(bVar)) {
                    z = true;
                } else if (bVar.a(cls) && bVar.b.isAssignableFrom(cls2)) {
                    this.c.add(bVar);
                    t32<? extends Model, ? extends Data> t32VarB = bVar.c.b(this);
                    jk2.f(t32VarB);
                    arrayList.add(t32VarB);
                    this.c.remove(bVar);
                }
            }
            if (arrayList.size() > 1) {
                c cVar = this.b;
                Pools.Pool<List<Throwable>> pool = this.d;
                cVar.getClass();
                return new z42(arrayList, pool);
            }
            if (arrayList.size() == 1) {
                return (t32) arrayList.get(0);
            }
            if (z) {
                return f;
            }
            throw new Registry.NoModelLoaderAvailableException((Class<?>) cls, (Class<?>) cls2);
        } catch (Throwable th) {
            this.c.clear();
            throw th;
        }
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @NonNull
    public final synchronized <Model> List<t32<Model, ?>> c(@NonNull Class<Model> cls) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            for (b<?, ?> bVar : this.a) {
                if (!this.c.contains(bVar) && bVar.a(cls)) {
                    this.c.add(bVar);
                    t32 t32VarB = bVar.c.b(this);
                    jk2.f(t32VarB);
                    arrayList.add(t32VarB);
                    this.c.remove(bVar);
                }
            }
        } catch (Throwable th) {
            this.c.clear();
            throw th;
        }
        return arrayList;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.ArrayList, java.util.List<a52$b<?, ?>>] */
    @NonNull
    public final synchronized List<Class<?>> d(@NonNull Class<?> cls) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (b bVar : this.a) {
            if (!arrayList.contains(bVar.b) && bVar.a(cls)) {
                arrayList.add(bVar.b);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.ArrayList, java.util.List<a52$b<?, ?>>] */
    @NonNull
    public final synchronized List e(@NonNull Class cls) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            b bVar = (b) it.next();
            if (bVar.a(t61.class) && bVar.b.isAssignableFrom(cls)) {
                it.remove();
                arrayList.add(bVar.c);
            }
        }
        return arrayList;
    }
}
