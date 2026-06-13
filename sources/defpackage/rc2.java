package defpackage;

import androidx.exifinterface.media.ExifInterface;
import java.util.AbstractList;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes3.dex */
public final class rc2 extends AbstractList<kt> implements RandomAccess {
    public final kt[] a;
    public final int[] b;

    public rc2(kt[] ktVarArr, int[] iArr) {
        this.a = ktVarArr;
        this.b = iArr;
    }

    public static void a(long j, fs fsVar, int i, List<kt> list, int i2, int i3, List<Integer> list2) {
        int iIntValue;
        int i4;
        int i5;
        int i6;
        int i7;
        fs fsVar2;
        if (i2 >= i3) {
            throw new AssertionError();
        }
        for (int i8 = i2; i8 < i3; i8++) {
            if (list.get(i8).V() < i) {
                throw new AssertionError();
            }
        }
        kt ktVar = list.get(i2);
        kt ktVar2 = list.get(i3 - 1);
        if (i == ktVar.V()) {
            int i9 = i2 + 1;
            i4 = i9;
            iIntValue = list2.get(i2).intValue();
            ktVar = list.get(i9);
        } else {
            iIntValue = -1;
            i4 = i2;
        }
        long j2 = 4;
        if (ktVar.j(i) == ktVar2.j(i)) {
            int i10 = 0;
            int iMin = Math.min(ktVar.V(), ktVar2.V());
            for (int i11 = i; i11 < iMin && ktVar.j(i11) == ktVar2.j(i11); i11++) {
                i10++;
            }
            long j3 = 1 + j + ((long) ((int) (fsVar.b / 4))) + 2 + ((long) i10);
            fsVar.r0(-i10);
            fsVar.r0(iIntValue);
            int i12 = i;
            while (true) {
                i5 = i + i10;
                if (i12 >= i5) {
                    break;
                }
                fsVar.r0(ktVar.j(i12) & ExifInterface.MARKER);
                i12++;
            }
            if (i4 + 1 == i3) {
                if (i5 != list.get(i4).V()) {
                    throw new AssertionError();
                }
                fsVar.r0(list2.get(i4).intValue());
                return;
            } else {
                fs fsVar3 = new fs();
                fsVar.r0((int) ((((long) ((int) (fsVar3.b / 4))) + j3) * (-1)));
                a(j3, fsVar3, i5, list, i4, i3, list2);
                fsVar.write(fsVar3, fsVar3.b);
                return;
            }
        }
        int i13 = 1;
        for (int i14 = i4 + 1; i14 < i3; i14++) {
            if (list.get(i14 - 1).j(i) != list.get(i14).j(i)) {
                i13++;
            }
        }
        long j4 = j + ((long) ((int) (fsVar.b / 4))) + 2 + ((long) (i13 * 2));
        fsVar.r0(i13);
        fsVar.r0(iIntValue);
        for (int i15 = i4; i15 < i3; i15++) {
            byte bJ = list.get(i15).j(i);
            if (i15 == i4 || bJ != list.get(i15 - 1).j(i)) {
                fsVar.r0(bJ & ExifInterface.MARKER);
            }
        }
        fs fsVar4 = new fs();
        int i16 = i4;
        while (i16 < i3) {
            byte bJ2 = list.get(i16).j(i);
            int i17 = i16 + 1;
            int i18 = i17;
            while (true) {
                if (i18 >= i3) {
                    i6 = i3;
                    break;
                } else {
                    if (bJ2 != list.get(i18).j(i)) {
                        i6 = i18;
                        break;
                    }
                    i18++;
                }
            }
            if (i17 == i6 && i + 1 == list.get(i16).V()) {
                fsVar.r0(list2.get(i16).intValue());
                i7 = i6;
                fsVar2 = fsVar4;
            } else {
                fsVar.r0((int) ((((long) ((int) (fsVar4.b / j2))) + j4) * (-1)));
                i7 = i6;
                fsVar2 = fsVar4;
                a(j4, fsVar4, i + 1, list, i16, i6, list2);
            }
            fsVar4 = fsVar2;
            i16 = i7;
            j2 = 4;
        }
        fs fsVar5 = fsVar4;
        fsVar.write(fsVar5, fsVar5.b);
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x00c3, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static defpackage.rc2 b(defpackage.kt... r10) {
        /*
            Method dump skipped, instruction units count: 276
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rc2.b(kt[]):rc2");
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        return this.a[i];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.a.length;
    }
}
