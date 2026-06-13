package defpackage;

import defpackage.a51;
import io.reactivex.exceptions.CompositeException;

/* JADX INFO: loaded from: classes2.dex */
public final class ab2<T> extends f0<T, T> {
    public final r80<? super T> b;
    public final r80<? super Throwable> c;
    public final i1 d;
    public final i1 e;

    public static final class a<T> implements lb2<T>, sl0 {
        public final lb2<? super T> a;
        public final r80<? super T> b;
        public final r80<? super Throwable> c;
        public final i1 d;
        public final i1 e;
        public sl0 f;
        public boolean g;

        public a(lb2<? super T> lb2Var, r80<? super T> r80Var, r80<? super Throwable> r80Var2, i1 i1Var, i1 i1Var2) {
            this.a = lb2Var;
            this.b = r80Var;
            this.c = r80Var2;
            this.d = i1Var;
            this.e = i1Var2;
        }

        @Override // defpackage.lb2
        public final void a(sl0 sl0Var) {
            if (vl0.i(this.f, sl0Var)) {
                this.f = sl0Var;
                this.a.a(this);
            }
        }

        @Override // defpackage.lb2
        public final void b(T t) {
            if (this.g) {
                return;
            }
            try {
                this.b.accept(t);
                this.a.b(t);
            } catch (Throwable th) {
                ic.m(th);
                this.f.dispose();
                onError(th);
            }
        }

        @Override // defpackage.sl0
        public final void dispose() {
            this.f.dispose();
        }

        @Override // defpackage.lb2
        public final void onComplete() {
            if (this.g) {
                return;
            }
            try {
                this.d.getClass();
                this.g = true;
                this.a.onComplete();
                try {
                    this.e.getClass();
                } catch (Throwable th) {
                    ic.m(th);
                    j03.b(th);
                }
            } catch (Throwable th2) {
                ic.m(th2);
                onError(th2);
            }
        }

        @Override // defpackage.lb2
        public final void onError(Throwable th) {
            if (this.g) {
                j03.b(th);
                return;
            }
            this.g = true;
            try {
                this.c.accept(th);
            } catch (Throwable th2) {
                ic.m(th2);
                th = new CompositeException(th, th2);
            }
            this.a.onError(th);
            try {
                this.e.getClass();
            } catch (Throwable th3) {
                ic.m(th3);
                j03.b(th3);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ab2(ib2 ib2Var, r80 r80Var) {
        super(ib2Var);
        r80<? super T> r80Var2 = a51.c;
        a51.a aVar = a51.b;
        this.b = r80Var2;
        this.c = r80Var;
        this.d = aVar;
        this.e = aVar;
    }

    @Override // defpackage.xa2
    public final void g(lb2<? super T> lb2Var) {
        ((xa2) this.a).f(new a(lb2Var, this.b, this.c, this.d, this.e));
    }
}
