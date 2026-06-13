package defpackage;

/* JADX INFO: loaded from: classes.dex */
public class pa0 implements Cloneable {
    public float a;

    public pa0() {
        this.a = 0.0f;
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final pa0 clone() {
        try {
            return (pa0) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    public void c(float f, w93 w93Var) {
    }

    public pa0(float f) {
        this.a = f;
    }
}
