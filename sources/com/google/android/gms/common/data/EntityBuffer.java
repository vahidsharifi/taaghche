package com.google.android.gms.common.data;

import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import defpackage.v6;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
@KeepForSdk
public abstract class EntityBuffer<T> extends AbstractDataBuffer<T> {
    public boolean b;
    public ArrayList<Integer> c;

    @NonNull
    @KeepForSdk
    public abstract Object a();

    @NonNull
    @KeepForSdk
    public abstract String b();

    public final int g(int i) {
        if (i < 0 || i >= this.c.size()) {
            throw new IllegalArgumentException(v6.a(53, "Position ", i, " is out of bounds for this buffer"));
        }
        return this.c.get(i).intValue();
    }

    @Override // com.google.android.gms.common.data.AbstractDataBuffer, com.google.android.gms.common.data.DataBuffer
    @NonNull
    @KeepForSdk
    public final T get(int i) {
        int iIntValue;
        int iIntValue2;
        y();
        g(i);
        if (i >= 0 && i != this.c.size()) {
            if (i == this.c.size() - 1) {
                iIntValue = ((DataHolder) Preconditions.checkNotNull(this.a)).getCount();
                iIntValue2 = this.c.get(i).intValue();
            } else {
                iIntValue = this.c.get(i + 1).intValue();
                iIntValue2 = this.c.get(i).intValue();
            }
            if (iIntValue - iIntValue2 == 1) {
                ((DataHolder) Preconditions.checkNotNull(this.a)).getWindowIndex(g(i));
            }
        }
        return (T) a();
    }

    @Override // com.google.android.gms.common.data.AbstractDataBuffer, com.google.android.gms.common.data.DataBuffer
    @KeepForSdk
    public int getCount() {
        y();
        return this.c.size();
    }

    public final void y() {
        synchronized (this) {
            if (!this.b) {
                int count = ((DataHolder) Preconditions.checkNotNull(this.a)).getCount();
                ArrayList<Integer> arrayList = new ArrayList<>();
                this.c = arrayList;
                if (count > 0) {
                    arrayList.add(0);
                    String strB = b();
                    String string = this.a.getString(strB, 0, this.a.getWindowIndex(0));
                    for (int i = 1; i < count; i++) {
                        int windowIndex = this.a.getWindowIndex(i);
                        String string2 = this.a.getString(strB, i, windowIndex);
                        if (string2 == null) {
                            StringBuilder sb = new StringBuilder(String.valueOf(strB).length() + 78);
                            sb.append("Missing value for markerColumn: ");
                            sb.append(strB);
                            sb.append(", at row: ");
                            sb.append(i);
                            sb.append(", for window: ");
                            sb.append(windowIndex);
                            throw new NullPointerException(sb.toString());
                        }
                        if (!string2.equals(string)) {
                            this.c.add(Integer.valueOf(i));
                            string = string2;
                        }
                    }
                }
                this.b = true;
            }
        }
    }
}
