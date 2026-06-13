package defpackage;

import android.util.SparseArray;
import androidx.annotation.NonNull;
import java.util.EnumMap;

/* JADX INFO: loaded from: classes.dex */
public final class wk2 {
    public static SparseArray<uk2> a = new SparseArray<>();
    public static EnumMap<uk2, Integer> b;

    static {
        EnumMap<uk2, Integer> enumMap = new EnumMap<>(uk2.class);
        b = enumMap;
        enumMap.put(uk2.DEFAULT, 0);
        b.put(uk2.VERY_LOW, 1);
        b.put(uk2.HIGHEST, 2);
        for (K k : b.keySet()) {
            a.append(b.get(k).intValue(), k);
        }
    }

    public static int a(@NonNull uk2 uk2Var) {
        Integer num = b.get(uk2Var);
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalStateException("PriorityMapping is missing known Priority value " + uk2Var);
    }

    @NonNull
    public static uk2 b(int i) {
        uk2 uk2Var = a.get(i);
        if (uk2Var != null) {
            return uk2Var;
        }
        throw new IllegalArgumentException(ad0.d("Unknown Priority for value ", i));
    }
}
