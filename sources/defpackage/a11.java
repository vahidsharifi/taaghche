package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a11<T> implements yl2<T> {
    public static final int a = Math.max(1, Integer.getInteger("rx2.buffer-size", 128).intValue());

    @Override // defpackage.yl2
    public final void c(sg3<? super T> sg3Var) {
        if (sg3Var instanceof m11) {
            d((m11) sg3Var);
        } else {
            d(new qf3(sg3Var));
        }
    }

    public final void d(m11<? super T> m11Var) {
        try {
            e(m11Var);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            ic.m(th);
            j03.b(th);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    public abstract void e(sg3<? super T> sg3Var);
}
