package defpackage;

import com.google.android.gms.internal.common.zzab;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public class u34<E> extends zzab<E> {
    public Object[] a = new Object[4];
    public int b = 0;
    public boolean c;

    public final u34<E> zza(E e) {
        e.getClass();
        int i = this.b + 1;
        Object[] objArr = this.a;
        int length = objArr.length;
        if (length < i) {
            int i2 = length + (length >> 1) + 1;
            if (i2 < i) {
                int iHighestOneBit = Integer.highestOneBit(i - 1);
                i2 = iHighestOneBit + iHighestOneBit;
            }
            if (i2 < 0) {
                i2 = Integer.MAX_VALUE;
            }
            this.a = Arrays.copyOf(objArr, i2);
            this.c = false;
        } else if (this.c) {
            this.a = (Object[]) objArr.clone();
            this.c = false;
        }
        Object[] objArr2 = this.a;
        int i3 = this.b;
        this.b = i3 + 1;
        objArr2[i3] = e;
        return this;
    }
}
