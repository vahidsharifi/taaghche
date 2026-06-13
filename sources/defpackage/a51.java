package defpackage;

import io.reactivex.exceptions.OnErrorNotImplementedException;

/* JADX INFO: loaded from: classes2.dex */
public final class a51 {
    public static final c a = new c();
    public static final a b = new a();
    public static final r80<Object> c = new b();
    public static final r80<Throwable> d = new d();

    public static final class a implements i1 {
        public final String toString() {
            return "EmptyAction";
        }
    }

    public static final class b implements r80<Object> {
        @Override // defpackage.r80
        public final void accept(Object obj) {
        }

        public final String toString() {
            return "EmptyConsumer";
        }
    }

    public static final class c implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
        }

        public final String toString() {
            return "EmptyRunnable";
        }
    }

    public static final class d implements r80<Throwable> {
        @Override // defpackage.r80
        public final void accept(Throwable th) {
            j03.b(new OnErrorNotImplementedException(th));
        }
    }
}
