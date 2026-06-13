package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final class lu implements e44 {
    public static final ui4 a = new ui4();
    public static final wi4 b = new wi4();

    public /* synthetic */ lu() {
    }

    @NonNull
    public static Handler b() {
        return Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler();
    }

    @SafeVarargs
    public static ArrayList c(Object... objArr) {
        objArr.getClass();
        int length = objArr.length;
        b50.c(length, "arraySize");
        ArrayList arrayList = new ArrayList(bk1.n(((long) length) + 5 + ((long) (length / 10))));
        Collections.addAll(arrayList, objArr);
        return arrayList;
    }

    @Override // defpackage.e44
    public byte[] a(byte[] bArr, int i, int i2) {
        return Arrays.copyOfRange(bArr, i, i2 + i);
    }

    public /* synthetic */ lu(ct4 ct4Var) {
    }

    public /* synthetic */ lu(Context context, mg1 mg1Var, oi3 oi3Var) {
    }
}
