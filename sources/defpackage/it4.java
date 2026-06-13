package defpackage;

import com.google.android.gms.internal.common.zzo;
import com.google.android.gms.internal.common.zzs;
import com.google.android.gms.internal.common.zzx;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class it4 implements Iterator<String> {
    public String a;
    public final CharSequence c;
    public final boolean d;
    public int f;
    public int b = 2;
    public int e = 0;

    public it4(zzx zzxVar, CharSequence charSequence) {
        zzo zzoVar = zzxVar.a;
        this.d = zzxVar.b;
        this.f = Integer.MAX_VALUE;
        this.c = charSequence;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int length;
        int i;
        int i2 = this.b;
        if (i2 == 4) {
            throw new IllegalStateException();
        }
        int i3 = i2 - 1;
        String string = null;
        if (i2 == 0) {
            throw null;
        }
        if (i3 == 0) {
            return true;
        }
        if (i3 != 2) {
            this.b = 4;
            int i4 = this.e;
            while (true) {
                length = this.e;
                if (length == -1) {
                    this.b = 3;
                    break;
                }
                ls4 ls4Var = (ls4) this;
                zzo zzoVar = (zzo) ls4Var.g.a;
                CharSequence charSequence = ls4Var.c;
                int length2 = charSequence.length();
                zzs.zzb(length, length2, FirebaseAnalytics.Param.INDEX);
                while (true) {
                    if (length >= length2) {
                        length = -1;
                        break;
                    }
                    if (zzoVar.zza(charSequence.charAt(length))) {
                        break;
                    }
                    length++;
                }
                if (length == -1) {
                    length = this.c.length();
                    this.e = -1;
                    i = -1;
                } else {
                    i = length + 1;
                    this.e = i;
                }
                if (i == i4) {
                    int i5 = i + 1;
                    this.e = i5;
                    if (i5 > this.c.length()) {
                        this.e = -1;
                    }
                } else {
                    if (i4 < length) {
                        this.c.charAt(i4);
                    }
                    if (i4 < length) {
                        this.c.charAt(length - 1);
                    }
                    if (!this.d || i4 != length) {
                        break;
                    }
                    i4 = this.e;
                }
            }
            int i6 = this.f;
            if (i6 == 1) {
                length = this.c.length();
                this.e = -1;
                if (length > i4) {
                    this.c.charAt(length - 1);
                }
            } else {
                this.f = i6 - 1;
            }
            string = this.c.subSequence(i4, length).toString();
            this.a = string;
            if (this.b != 3) {
                this.b = 1;
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Iterator
    public final String next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.b = 2;
        String str = this.a;
        this.a = null;
        return str;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
