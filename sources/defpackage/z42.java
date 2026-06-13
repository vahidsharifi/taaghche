package defpackage;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.Pools;
import com.bumptech.glide.load.engine.GlideException;
import defpackage.ed0;
import defpackage.t32;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class z42<Model, Data> implements t32<Model, Data> {
    public final List<t32<Model, Data>> a;
    public final Pools.Pool<List<Throwable>> b;

    public static class a<Data> implements ed0<Data>, ed0.a<Data> {
        public final List<ed0<Data>> a;
        public final Pools.Pool<List<Throwable>> b;
        public int c;
        public vk2 d;
        public ed0.a<? super Data> e;

        @Nullable
        public List<Throwable> f;
        public boolean g;

        public a(@NonNull List<ed0<Data>> list, @NonNull Pools.Pool<List<Throwable>> pool) {
            this.b = pool;
            if (list.isEmpty()) {
                throw new IllegalArgumentException("Must not be empty.");
            }
            this.a = list;
            this.c = 0;
        }

        @Override // defpackage.ed0
        @NonNull
        public final Class<Data> a() {
            return this.a.get(0).a();
        }

        @Override // defpackage.ed0
        public final void b() {
            List<Throwable> list = this.f;
            if (list != null) {
                this.b.release(list);
            }
            this.f = null;
            Iterator<ed0<Data>> it = this.a.iterator();
            while (it.hasNext()) {
                it.next().b();
            }
        }

        @Override // defpackage.ed0
        public final void c(@NonNull vk2 vk2Var, @NonNull ed0.a<? super Data> aVar) {
            this.d = vk2Var;
            this.e = aVar;
            this.f = this.b.acquire();
            this.a.get(this.c).c(vk2Var, this);
            if (this.g) {
                cancel();
            }
        }

        @Override // defpackage.ed0
        public final void cancel() {
            this.g = true;
            Iterator<ed0<Data>> it = this.a.iterator();
            while (it.hasNext()) {
                it.next().cancel();
            }
        }

        @Override // ed0.a
        public final void d(@NonNull Exception exc) {
            List<Throwable> list = this.f;
            jk2.f(list);
            list.add(exc);
            g();
        }

        @Override // defpackage.ed0
        @NonNull
        public final gd0 e() {
            return this.a.get(0).e();
        }

        @Override // ed0.a
        public final void f(@Nullable Data data) {
            if (data != null) {
                this.e.f(data);
            } else {
                g();
            }
        }

        public final void g() {
            if (this.g) {
                return;
            }
            if (this.c < this.a.size() - 1) {
                this.c++;
                c(this.d, this.e);
            } else {
                jk2.f(this.f);
                this.e.d(new GlideException("Fetch failed", new ArrayList(this.f)));
            }
        }
    }

    public z42(@NonNull List<t32<Model, Data>> list, @NonNull Pools.Pool<List<Throwable>> pool) {
        this.a = list;
        this.b = pool;
    }

    @Override // defpackage.t32
    public final boolean a(@NonNull Model model) {
        Iterator<t32<Model, Data>> it = this.a.iterator();
        while (it.hasNext()) {
            if (it.next().a(model)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.t32
    public final t32.a<Data> b(@NonNull Model model, int i, int i2, @NonNull sc2 sc2Var) {
        t32.a<Data> aVarB;
        int size = this.a.size();
        ArrayList arrayList = new ArrayList(size);
        fo1 fo1Var = null;
        for (int i3 = 0; i3 < size; i3++) {
            t32<Model, Data> t32Var = this.a.get(i3);
            if (t32Var.a(model) && (aVarB = t32Var.b(model, i, i2, sc2Var)) != null) {
                fo1Var = aVarB.a;
                arrayList.add(aVarB.c);
            }
        }
        if (arrayList.isEmpty() || fo1Var == null) {
            return null;
        }
        return new t32.a<>(fo1Var, new a(arrayList, this.b));
    }

    public final String toString() {
        StringBuilder sbA = p12.a("MultiModelLoader{modelLoaders=");
        sbA.append(Arrays.toString(this.a.toArray()));
        sbA.append('}');
        return sbA.toString();
    }
}
