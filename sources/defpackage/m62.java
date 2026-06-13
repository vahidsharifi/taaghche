package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public abstract class m62<T> extends b72<T> {
    public boolean a = false;
    public boolean b = false;

    @Override // defpackage.b72
    public final void a(String str) {
        this.b = true;
        if (this.a) {
            return;
        }
        e(str);
    }

    @Override // defpackage.b72
    public final void b(T t) {
        this.b = true;
        if (this.a) {
            return;
        }
        f(t);
    }

    public final void d() {
        this.a = true;
        this.b = true;
    }

    public abstract void e(String str);

    public abstract void f(T t);
}
