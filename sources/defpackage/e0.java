package defpackage;

import java.util.AbstractList;

/* JADX INFO: loaded from: classes3.dex */
public abstract class e0<E> extends AbstractList<E> implements zn1 {
    @Override // java.util.AbstractList, java.util.List
    public final E remove(int i) {
        hd hdVar = (hd) this;
        a0.Companion.a(i, hdVar.c);
        if (i == fm1.j(hdVar)) {
            return (E) hdVar.j();
        }
        if (i == 0) {
            return (E) hdVar.i();
        }
        int iH = hdVar.h(hdVar.a + i);
        Object[] objArr = hdVar.b;
        E e = (E) objArr[iH];
        if (i < (hdVar.c >> 1)) {
            int i2 = hdVar.a;
            if (iH >= i2) {
                nd.v(objArr, objArr, i2 + 1, i2, iH);
            } else {
                nd.v(objArr, objArr, 1, 0, iH);
                Object[] objArr2 = hdVar.b;
                objArr2[0] = objArr2[objArr2.length - 1];
                int i3 = hdVar.a;
                nd.v(objArr2, objArr2, i3 + 1, i3, objArr2.length - 1);
            }
            Object[] objArr3 = hdVar.b;
            int i4 = hdVar.a;
            objArr3[i4] = null;
            hdVar.a = hdVar.f(i4);
        } else {
            int iH2 = hdVar.h(fm1.j(hdVar) + hdVar.a);
            if (iH <= iH2) {
                Object[] objArr4 = hdVar.b;
                nd.v(objArr4, objArr4, iH, iH + 1, iH2 + 1);
            } else {
                Object[] objArr5 = hdVar.b;
                nd.v(objArr5, objArr5, iH, iH + 1, objArr5.length);
                Object[] objArr6 = hdVar.b;
                objArr6[objArr6.length - 1] = objArr6[0];
                nd.v(objArr6, objArr6, 0, 1, iH2 + 1);
            }
            hdVar.b[iH2] = null;
        }
        hdVar.c--;
        return e;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return ((hd) this).c;
    }
}
