package defpackage;

import java.util.Stack;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class jr4 {
    public Object a = new Stack();
    public Object b = new Stack();

    public final int a() {
        if (((Stack) this.b).isEmpty()) {
            return -1;
        }
        return ((fj3) ((Stack) this.b).peek()).a;
    }

    public final fj3 b() {
        ((Stack) this.b).pop();
        return (fj3) ((Stack) this.a).pop();
    }
}
