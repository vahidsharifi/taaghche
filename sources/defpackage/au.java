package defpackage;

import com.squareup.okhttp.internal.http.StatusLine;

/* JADX INFO: loaded from: classes3.dex */
public final class au {
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;

    public au(CharSequence charSequence) {
        int i;
        int i2;
        int i3;
        int i4;
        String[] strArrSplit = String.valueOf(charSequence).split("/");
        int i5 = Integer.parseInt(strArrSplit[0]);
        int i6 = Integer.parseInt(strArrSplit[1]);
        int i7 = Integer.parseInt(strArrSplit[2]);
        this.d = i5;
        this.e = i6;
        this.f = i7;
        this.k = d(i5, i6, i7);
        a();
        int i8 = this.d - 621;
        this.a = i8;
        int[] iArr = {-61, 9, 38, 199, 426, 686, 756, 818, 1111, 1181, 1210, 1635, 2060, 2097, 2192, 2262, 2324, 2394, 2456, 3178};
        this.d = i8 + 621;
        int i9 = iArr[0];
        int i10 = -14;
        int i11 = 1;
        do {
            i = iArr[i11];
            i2 = i - i9;
            i3 = this.a;
            if (i3 >= i) {
                i9 = i;
                i10 = ((i2 % 33) / 4) + ((i2 / 33) * 8) + i10;
            }
            i11++;
            if (i11 >= 20) {
                break;
            }
        } while (i3 >= i);
        int i12 = i3 - i9;
        int i13 = (((i12 % 33) + 3) / 4) + ((i12 / 33) * 8) + i10;
        if (i2 % 33 == 4 && i2 - i12 == 4) {
            i13++;
        }
        int i14 = this.d;
        int i15 = (i13 + 20) - (((i14 / 4) - ((((i14 / 100) + 1) * 3) / 4)) - 150);
        int i16 = ((((i2 - i12 < 6 ? (i12 - i2) + (((i2 + 4) / 33) * 33) : i12) + 1) % 33) - 1) % 4;
        this.j = i16;
        if (i16 == -1) {
            this.j = 4;
        }
        int iD = d(i14, 3, i15);
        int i17 = this.k;
        int i18 = i17 - iD;
        if (i18 < 0) {
            this.a--;
            i4 = i18 + 179;
            if (this.j == 1) {
                i4++;
            }
        } else {
            if (i18 <= 185) {
                this.b = (i18 / 31) + 1;
                this.c = (i18 % 31) + 1;
                int i19 = (i17 * 4) + 139361631;
                int i20 = (((i19 % 1461) / 4) * 5) + StatusLine.HTTP_PERM_REDIRECT;
                this.i = ((i20 % 153) / 5) + 1;
                int i21 = ((i20 / 153) % 12) + 1;
                this.h = i21;
                this.g = d.a(8, i21, 6, (i19 / 1461) - 100100);
                a();
            }
            i4 = i18 - 186;
        }
        this.b = (i4 / 30) + 7;
        this.c = (i4 % 30) + 1;
        int i192 = (i17 * 4) + 139361631;
        int i202 = (((i192 % 1461) / 4) * 5) + StatusLine.HTTP_PERM_REDIRECT;
        this.i = ((i202 % 153) / 5) + 1;
        int i212 = ((i202 / 153) % 12) + 1;
        this.h = i212;
        this.g = d.a(8, i212, 6, (i192 / 1461) - 100100);
        a();
    }

    public final void a() {
        int i = (((((((r0 * 4) + 183187720) / 146097) * 3) / 4) * 4) - 3908) + (this.k * 4) + 139361631;
        int i2 = (((i % 1461) / 4) * 5) + StatusLine.HTTP_PERM_REDIRECT;
        this.f = ((i2 % 153) / 5) + 1;
        int i3 = ((i2 / 153) % 12) + 1;
        this.e = i3;
        this.d = d.a(8, i3, 6, (i / 1461) - 100100);
    }

    public final String b() {
        return this.d + "/" + this.e + "/" + this.f;
    }

    public final String c() {
        return this.a + "/" + this.b + "/" + this.c;
    }

    public final int d(int i, int i2, int i3) {
        int i4 = (i2 - 8) / 6;
        return (((((((((i2 + 9) % 12) * 153) + 2) / 5) + ((((i + i4) + 100100) * 1461) / 4)) + i3) - 34840408) - (((((i + 100100) + i4) / 100) * 3) / 4)) + 752;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(new String[]{"Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"}[this.k % 7]);
        sb.append(", Gregorian:[");
        sb.append(b());
        sb.append("], Julian:[");
        sb.append(this.g + "/" + this.h + "/" + this.i);
        sb.append("], Iranian:[");
        sb.append(c());
        sb.append("]");
        return sb.toString();
    }
}
