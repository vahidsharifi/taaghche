package defpackage;

import defpackage.du;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.CompletableFuture;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import retrofit2.HttpException;

/* JADX INFO: loaded from: classes3.dex */
@IgnoreJRERequirement
public final class p60 extends du.a {
    public static final p60 a = new p60();

    @IgnoreJRERequirement
    public static final class a<R> implements du<R, CompletableFuture<R>> {
        public final Type a;

        /* JADX INFO: renamed from: p60$a$a, reason: collision with other inner class name */
        @IgnoreJRERequirement
        public class C0167a implements hu<R> {
            public final CompletableFuture<R> a;

            public C0167a(CompletableFuture<R> completableFuture) {
                this.a = completableFuture;
            }

            @Override // defpackage.hu
            public final void a(cu<R> cuVar, ox2<R> ox2Var) {
                if (ox2Var.b()) {
                    this.a.complete(ox2Var.b);
                } else {
                    this.a.completeExceptionally(new HttpException(ox2Var));
                }
            }

            @Override // defpackage.hu
            public final void b(cu<R> cuVar, Throwable th) {
                this.a.completeExceptionally(th);
            }
        }

        public a(Type type) {
            this.a = type;
        }

        @Override // defpackage.du
        public final Type a() {
            return this.a;
        }

        @Override // defpackage.du
        public final Object b(cu cuVar) {
            b bVar = new b(cuVar);
            ((pb2) cuVar).a(new C0167a(bVar));
            return bVar;
        }
    }

    @IgnoreJRERequirement
    public static final class b<T> extends CompletableFuture<T> {
        public final cu<?> a;

        public b(cu<?> cuVar) {
            this.a = cuVar;
        }

        @Override // java.util.concurrent.CompletableFuture, java.util.concurrent.Future
        public final boolean cancel(boolean z) {
            if (z) {
                this.a.cancel();
            }
            return super.cancel(z);
        }
    }

    @IgnoreJRERequirement
    public static final class c<R> implements du<R, CompletableFuture<ox2<R>>> {
        public final Type a;

        @IgnoreJRERequirement
        public class a implements hu<R> {
            public final CompletableFuture<ox2<R>> a;

            public a(CompletableFuture<ox2<R>> completableFuture) {
                this.a = completableFuture;
            }

            @Override // defpackage.hu
            public final void a(cu<R> cuVar, ox2<R> ox2Var) {
                this.a.complete(ox2Var);
            }

            @Override // defpackage.hu
            public final void b(cu<R> cuVar, Throwable th) {
                this.a.completeExceptionally(th);
            }
        }

        public c(Type type) {
            this.a = type;
        }

        @Override // defpackage.du
        public final Type a() {
            return this.a;
        }

        @Override // defpackage.du
        public final Object b(cu cuVar) {
            b bVar = new b(cuVar);
            ((pb2) cuVar).a(new a(bVar));
            return bVar;
        }
    }

    @Override // du.a
    public final du a(Type type, Annotation[] annotationArr) {
        if (xs3.f(type) != CompletableFuture.class) {
            return null;
        }
        if (!(type instanceof ParameterizedType)) {
            throw new IllegalStateException("CompletableFuture return type must be parameterized as CompletableFuture<Foo> or CompletableFuture<? extends Foo>");
        }
        Type typeE = xs3.e(0, (ParameterizedType) type);
        if (xs3.f(typeE) != ox2.class) {
            return new a(typeE);
        }
        if (typeE instanceof ParameterizedType) {
            return new c(xs3.e(0, (ParameterizedType) typeE));
        }
        throw new IllegalStateException("Response must be parameterized as Response<Foo> or Response<? extends Foo>");
    }
}
