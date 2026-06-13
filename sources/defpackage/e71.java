package defpackage;

import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class e71 {
    public final int[] a;
    public final float[] b;

    public e71(@NonNull List<Integer> list, @NonNull List<Float> list2) {
        int size = list.size();
        this.a = new int[size];
        this.b = new float[size];
        for (int i = 0; i < size; i++) {
            this.a[i] = list.get(i).intValue();
            this.b[i] = list2.get(i).floatValue();
        }
    }

    public e71(@ColorInt int i, @ColorInt int i2) {
        this.a = new int[]{i, i2};
        this.b = new float[]{0.0f, 1.0f};
    }

    public e71(@ColorInt int i, @ColorInt int i2, @ColorInt int i3) {
        this.a = new int[]{i, i2, i3};
        this.b = new float[]{0.0f, 0.5f, 1.0f};
    }
}
