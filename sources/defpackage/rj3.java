package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class rj3 extends oj3 {
    public final Runnable c;

    public rj3(Runnable runnable, long j, pj3 pj3Var) {
        super(j, pj3Var);
        this.c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.c.run();
        } finally {
            this.b.a();
        }
    }

    public final String toString() {
        StringBuilder sbA = p12.a("Task[");
        sbA.append(je0.r(this.c));
        sbA.append('@');
        sbA.append(je0.s(this.c));
        sbA.append(", ");
        sbA.append(this.a);
        sbA.append(", ");
        sbA.append(this.b);
        sbA.append(']');
        return sbA.toString();
    }
}
