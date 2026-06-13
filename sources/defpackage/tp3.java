package defpackage;

import android.annotation.TargetApi;
import android.content.res.TypedArray;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
public final class tp3 {
    public static final a a;

    public static class a implements b {
        @Override // tp3.b
        public int a(TypedArray typedArray) {
            return 0;
        }
    }

    public interface b {
        int a(TypedArray typedArray);
    }

    @TargetApi(21)
    public static class c extends a {
        @Override // tp3.a, tp3.b
        public final int a(TypedArray typedArray) {
            return typedArray.getChangingConfigurations();
        }
    }

    static {
        if (hv.a) {
            a = new c();
        } else {
            a = new a();
        }
    }

    public static int[] a(TypedArray typedArray) {
        int[] iArr;
        int[] iArr2 = null;
        try {
            Field declaredField = typedArray.getClass().getDeclaredField("mData");
            declaredField.setAccessible(true);
            iArr = (int[]) declaredField.get(typedArray);
        } catch (IllegalAccessException e) {
            e.printStackTrace();
            iArr = null;
        } catch (NoSuchFieldException e2) {
            e2.printStackTrace();
            iArr = null;
        }
        int length = typedArray.length();
        for (int i = 0; i < length; i++) {
            int i2 = i * 6;
            int i3 = i2 + 0;
            if (iArr[i3] == 2) {
                iArr[i3] = 0;
                int i4 = iArr[i2 + 1];
                if (i4 != 0) {
                    if (iArr2 == null) {
                        iArr2 = new int[length];
                    }
                    iArr2[i] = i4;
                }
            }
        }
        return iArr2;
    }

    public static int b(TypedArray typedArray) {
        return a.a(typedArray);
    }
}
