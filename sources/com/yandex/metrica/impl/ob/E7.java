package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class E7 implements InterfaceC0425ha<C0571n7, Tf> {

    @NonNull
    private final B7 a;

    public E7() {
        this(new B7());
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    public C0571n7 a(@NonNull Tf tf) {
        throw new UnsupportedOperationException();
    }

    @VisibleForTesting
    public E7(@NonNull B7 b7) {
        this.a = b7;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Tf b(@NonNull C0571n7 c0571n7) {
        Tf tf = new Tf();
        String strB = c0571n7.b();
        if (strB == null) {
            strB = "";
        }
        tf.b = strB;
        String strC = c0571n7.c();
        tf.c = strC != null ? strC : "";
        tf.d = this.a.b(c0571n7.d());
        if (c0571n7.a() != null) {
            tf.e = b(c0571n7.a());
        }
        List<C0571n7> listE = c0571n7.e();
        int i = 0;
        if (listE == null) {
            tf.f = new Tf[0];
        } else {
            tf.f = new Tf[listE.size()];
            Iterator<C0571n7> it = listE.iterator();
            while (it.hasNext()) {
                tf.f[i] = b(it.next());
                i++;
            }
        }
        return tf;
    }
}
