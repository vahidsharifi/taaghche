package defpackage;

import defpackage.du;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class ug0 extends du.a {
    public final Executor a;

    public static final class a<T> implements cu<T> {
        public final Executor a;
        public final cu<T> b;

        /* JADX INFO: renamed from: ug0$a$a, reason: collision with other inner class name */
        public class C0192a implements hu<T> {
            public final /* synthetic */ hu a;

            public C0192a(hu huVar) {
                this.a = huVar;
            }

            @Override // defpackage.hu
            public final void a(cu<T> cuVar, ox2<T> ox2Var) {
                a.this.a.execute(new x12(this, this.a, ox2Var, 2));
            }

            @Override // defpackage.hu
            public final void b(cu<T> cuVar, Throwable th) {
                a.this.a.execute(new sf(this, this.a, th, 1));
            }
        }

        public a(Executor executor, cu<T> cuVar) {
            this.a = executor;
            this.b = cuVar;
        }

        @Override // defpackage.cu
        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public final cu<T> clone() {
            return new a(this.a, this.b.clone());
        }

        @Override // defpackage.cu
        public final void a(hu<T> huVar) {
            this.b.a(new C0192a(huVar));
        }

        @Override // defpackage.cu
        public final void cancel() {
            this.b.cancel();
        }

        @Override // defpackage.cu
        public final ox2<T> execute() {
            return this.b.execute();
        }

        @Override // defpackage.cu
        public final boolean g() {
            return this.b.g();
        }

        @Override // defpackage.cu
        public final yv2 request() {
            return this.b.request();
        }
    }

    public ug0(Executor executor) {
        this.a = executor;
    }

    @Override // du.a
    public final du a(Type type, Annotation[] annotationArr) {
        if (xs3.f(type) != cu.class) {
            return null;
        }
        if (type instanceof ParameterizedType) {
            return new tg0(xs3.e(0, (ParameterizedType) type), xs3.i(annotationArr, gc3.class) ? null : this.a);
        }
        throw new IllegalArgumentException("Call return type must be parameterized as Call<Foo> or Call<? extends Foo>");
    }
}
