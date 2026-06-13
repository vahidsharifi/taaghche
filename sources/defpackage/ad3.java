package defpackage;

import androidx.media.AudioAttributesCompat;
import java.util.Date;

/* JADX INFO: loaded from: classes2.dex */
public final class ad3 {
    public int a;
    public int b;
    public int c;

    public ad3(Date date) {
        int year = date.getYear() + 1900;
        int month = date.getMonth() + 1;
        int date2 = date.getDate();
        date.getDay();
        int[] iArr = {0, 31, 59, 90, 120, 151, 181, 212, 243, AudioAttributesCompat.FLAG_ALL_PUBLIC, 304, 334};
        int[] iArr2 = {0, 31, 60, 91, 121, 152, 182, 213, 244, 274, 305, 335};
        int i = year % 4;
        if (i != 0) {
            int i2 = iArr[month - 1] + date2;
            this.a = i2;
            if (i2 <= 79) {
                int i3 = i2 + ((year <= 1996 || i != 1) ? 10 : 11);
                this.a = i3;
                int i4 = i3 % 30;
                if (i4 != 0) {
                    this.b = (i3 / 30) + 10;
                    this.a = i4;
                } else {
                    this.b = (i3 / 30) + 9;
                    this.a = 30;
                }
                this.c = year - 622;
                return;
            }
            int i5 = i2 - 79;
            this.a = i5;
            if (i5 <= 186) {
                int i6 = i5 % 31;
                if (i6 != 0) {
                    this.b = (i5 / 31) + 1;
                    this.a = i6;
                } else {
                    this.b = i5 / 31;
                    this.a = 31;
                }
                this.c = year - 621;
                return;
            }
            int i7 = i5 - 186;
            this.a = i7;
            int i8 = i7 % 30;
            if (i8 != 0) {
                this.b = (i7 / 30) + 7;
                this.a = i8;
            } else {
                this.b = (i7 / 30) + 6;
                this.a = 30;
            }
            this.c = year - 621;
            return;
        }
        int i9 = iArr2[month - 1] + date2;
        this.a = i9;
        int i10 = year < 1996 ? 80 : 79;
        if (i9 <= i10) {
            int i11 = i9 + 10;
            this.a = i11;
            int i12 = i11 % 30;
            if (i12 != 0) {
                this.b = (i11 / 30) + 10;
                this.a = i12;
            } else {
                this.b = (i11 / 30) + 9;
                this.a = 30;
            }
            this.c = year - 622;
            return;
        }
        int i13 = i9 - i10;
        this.a = i13;
        if (i13 <= 186) {
            int i14 = i13 % 31;
            if (i14 != 0) {
                this.b = (i13 / 31) + 1;
                this.a = i14;
            } else {
                this.b = i13 / 31;
                this.a = 31;
            }
            this.c = year - 621;
            return;
        }
        int i15 = i13 - 186;
        this.a = i15;
        int i16 = i15 % 30;
        if (i16 != 0) {
            this.b = (i15 / 30) + 7;
            this.a = i16;
        } else {
            this.b = (i15 / 30) + 6;
            this.a = 30;
        }
        this.c = year - 621;
    }
}
