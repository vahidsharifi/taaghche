package defpackage;

import android.util.Property;

/* JADX INFO: loaded from: classes.dex */
public abstract class iz0 extends Property {
    public final /* synthetic */ int a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iz0(String str, int i) {
        super(Float.class, str);
        this.a = i;
        if (i == 1) {
            super(Float.class, str);
        } else if (i != 2) {
        } else {
            super(Integer.class, str);
        }
    }

    public final void a(Object obj, Float f) {
        switch (this.a) {
            case 0:
                b(obj, f.floatValue());
                break;
            default:
                b(obj, f.floatValue());
                break;
        }
    }

    public abstract void b(Object obj, float f);

    public abstract void c(Object obj, int i);

    @Override // android.util.Property
    public final void set(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                a(obj, (Float) obj2);
                break;
            case 1:
                a(obj, (Float) obj2);
                break;
            default:
                c(obj, ((Integer) obj2).intValue());
                break;
        }
    }
}
