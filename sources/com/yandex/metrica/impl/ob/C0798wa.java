package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import com.yandex.metrica.impl.ob.C0580ng;
import com.yandex.metrica.impl.ob.E;
import com.yandex.metrica.impl.ob.M;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.wa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0798wa implements InterfaceC0425ha {
    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C0580ng.k.b b(@NonNull C0527ld c0527ld) {
        C0580ng.k.b bVar = new C0580ng.k.b();
        bVar.b = new int[c0527ld.a.size()];
        Iterator<M.b.a> it = c0527ld.a.iterator();
        int i = 0;
        while (true) {
            int i2 = 3;
            if (!it.hasNext()) {
                break;
            }
            M.b.a next = it.next();
            int[] iArr = bVar.b;
            int iOrdinal = next.ordinal();
            if (iOrdinal == 1) {
                i2 = 0;
            } else if (iOrdinal == 2) {
                i2 = 1;
            } else if (iOrdinal == 3) {
                i2 = 2;
            } else if (iOrdinal != 4) {
                i2 = 4;
            }
            iArr[i] = i2;
            i++;
        }
        bVar.c = new int[c0527ld.b.size()];
        int i3 = 0;
        for (E.a aVar : c0527ld.b) {
            int[] iArr2 = bVar.c;
            int iOrdinal2 = aVar.ordinal();
            iArr2[i3] = iOrdinal2 != 1 ? iOrdinal2 != 2 ? 3 : 2 : 0;
            i3++;
        }
        return bVar;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    public C0527ld a(@NonNull C0580ng.k.b bVar) {
        M.b.a aVar;
        E.a aVar2;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        if (bVar.b.length != 0) {
            int i2 = 0;
            while (true) {
                int[] iArr = bVar.b;
                if (i2 >= iArr.length) {
                    break;
                }
                int i3 = iArr[i2];
                if (i3 == 0) {
                    aVar = M.b.a.NONE;
                } else if (i3 == 1) {
                    aVar = M.b.a.USB;
                } else if (i3 == 2) {
                    aVar = M.b.a.WIRELESS;
                } else if (i3 != 3) {
                    aVar = M.b.a.UNKNOWN;
                } else {
                    aVar = M.b.a.AC;
                }
                arrayList.add(aVar);
                i2++;
            }
        } else {
            arrayList.addAll(Arrays.asList(M.b.a.values()));
        }
        ArrayList arrayList2 = new ArrayList();
        if (bVar.c.length != 0) {
            while (true) {
                int[] iArr2 = bVar.c;
                if (i >= iArr2.length) {
                    break;
                }
                int i4 = iArr2[i];
                if (i4 == 0) {
                    aVar2 = E.a.BACKGROUND;
                } else if (i4 != 2) {
                    aVar2 = E.a.UNKNOWN;
                } else {
                    aVar2 = E.a.VISIBLE;
                }
                arrayList2.add(aVar2);
                i++;
            }
        } else {
            arrayList2.addAll(Arrays.asList(E.a.values()));
        }
        return new C0527ld(arrayList, arrayList2);
    }
}
