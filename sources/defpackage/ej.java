package defpackage;

import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class ej<K, A> {
    public final c<K> c;

    @Nullable
    public ux1<A> e;
    public final List<a> a = new ArrayList(1);
    public boolean b = false;
    public float d = 0.0f;

    @Nullable
    public A f = null;
    public float g = -1.0f;
    public float h = -1.0f;

    public interface a {
        void a();
    }

    public static final class b<T> implements c<T> {
        @Override // ej.c
        public final boolean a(float f) {
            throw new IllegalStateException("not implemented");
        }

        @Override // ej.c
        public final oo1<T> b() {
            throw new IllegalStateException("not implemented");
        }

        @Override // ej.c
        public final boolean c(float f) {
            return false;
        }

        @Override // ej.c
        public final float d() {
            return 1.0f;
        }

        @Override // ej.c
        public final float e() {
            return 0.0f;
        }

        @Override // ej.c
        public final boolean isEmpty() {
            return true;
        }
    }

    public interface c<T> {
        boolean a(float f);

        oo1<T> b();

        boolean c(float f);

        @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d)
        float d();

        @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d)
        float e();

        boolean isEmpty();
    }

    public static final class d<T> implements c<T> {
        public final List<? extends oo1<T>> a;
        public oo1<T> c = null;
        public float d = -1.0f;

        @NonNull
        public oo1<T> b = f(0.0f);

        public d(List<? extends oo1<T>> list) {
            this.a = list;
        }

        @Override // ej.c
        public final boolean a(float f) {
            oo1<T> oo1Var = this.c;
            oo1<T> oo1Var2 = this.b;
            if (oo1Var == oo1Var2 && this.d == f) {
                return true;
            }
            this.c = oo1Var2;
            this.d = f;
            return false;
        }

        @Override // ej.c
        @NonNull
        public final oo1<T> b() {
            return this.b;
        }

        @Override // ej.c
        public final boolean c(float f) {
            oo1<T> oo1Var = this.b;
            if (f >= oo1Var.b() && f < oo1Var.a()) {
                return !this.b.c();
            }
            this.b = f(f);
            return true;
        }

        @Override // ej.c
        public final float d() {
            return this.a.get(r0.size() - 1).a();
        }

        @Override // ej.c
        public final float e() {
            return this.a.get(0).b();
        }

        public final oo1<T> f(float f) {
            List<? extends oo1<T>> list = this.a;
            oo1<T> oo1Var = list.get(list.size() - 1);
            if (f >= oo1Var.b()) {
                return oo1Var;
            }
            int size = this.a.size() - 2;
            while (true) {
                boolean z = false;
                if (size < 1) {
                    return this.a.get(0);
                }
                oo1<T> oo1Var2 = this.a.get(size);
                if (this.b != oo1Var2) {
                    if (f >= oo1Var2.b() && f < oo1Var2.a()) {
                        z = true;
                    }
                    if (z) {
                        return oo1Var2;
                    }
                }
                size--;
            }
        }

        @Override // ej.c
        public final boolean isEmpty() {
            return false;
        }
    }

    public static final class e<T> implements c<T> {

        @NonNull
        public final oo1<T> a;
        public float b = -1.0f;

        public e(List<? extends oo1<T>> list) {
            this.a = list.get(0);
        }

        @Override // ej.c
        public final boolean a(float f) {
            if (this.b == f) {
                return true;
            }
            this.b = f;
            return false;
        }

        @Override // ej.c
        public final oo1<T> b() {
            return this.a;
        }

        @Override // ej.c
        public final boolean c(float f) {
            return !this.a.c();
        }

        @Override // ej.c
        public final float d() {
            return this.a.a();
        }

        @Override // ej.c
        public final float e() {
            return this.a.b();
        }

        @Override // ej.c
        public final boolean isEmpty() {
            return false;
        }
    }

    public ej(List<? extends oo1<K>> list) {
        c<K> eVar;
        if (list.isEmpty()) {
            eVar = new b<>();
        } else {
            eVar = list.size() == 1 ? new e<>(list) : new d<>(list);
        }
        this.c = eVar;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<ej$a>] */
    public final void a(a aVar) {
        this.a.add(aVar);
    }

    public final oo1<K> b() {
        oo1<K> oo1VarB = this.c.b();
        xo1.a();
        return oo1VarB;
    }

    @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d)
    public float c() {
        if (this.h == -1.0f) {
            this.h = this.c.d();
        }
        return this.h;
    }

    public final float d() {
        oo1<K> oo1VarB = b();
        if (oo1VarB.c()) {
            return 0.0f;
        }
        return oo1VarB.d.getInterpolation(e());
    }

    public final float e() {
        if (this.b) {
            return 0.0f;
        }
        oo1<K> oo1VarB = b();
        if (oo1VarB.c()) {
            return 0.0f;
        }
        return (this.d - oo1VarB.b()) / (oo1VarB.a() - oo1VarB.b());
    }

    public A f() {
        float fD = d();
        if (this.e == null && this.c.a(fD)) {
            return this.f;
        }
        A aG = g(b(), fD);
        this.f = aG;
        return aG;
    }

    public abstract A g(oo1<K> oo1Var, float f);

    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.ArrayList, java.util.List<ej$a>] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.ArrayList, java.util.List<ej$a>] */
    public void h() {
        for (int i = 0; i < this.a.size(); i++) {
            ((a) this.a.get(i)).a();
        }
    }

    public void i(@FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f) {
        if (this.c.isEmpty()) {
            return;
        }
        if (this.g == -1.0f) {
            this.g = this.c.e();
        }
        float f2 = this.g;
        if (f < f2) {
            if (f2 == -1.0f) {
                this.g = this.c.e();
            }
            f = this.g;
        } else if (f > c()) {
            f = c();
        }
        if (f == this.d) {
            return;
        }
        this.d = f;
        if (this.c.c(f)) {
            h();
        }
    }

    public final void j(@Nullable ux1<A> ux1Var) {
        ux1<A> ux1Var2 = this.e;
        if (ux1Var2 != null) {
            ux1Var2.getClass();
        }
        this.e = ux1Var;
    }
}
