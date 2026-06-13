package defpackage;

import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.facebook.GraphRequest;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.File;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class ib0 implements Thread.UncaughtExceptionHandler {

    @Nullable
    public static ib0 b;

    @Nullable
    public final Thread.UncaughtExceptionHandler a;

    public static class a implements Comparator<aj1> {
        @Override // java.util.Comparator
        public final int compare(aj1 aj1Var, aj1 aj1Var2) {
            aj1 aj1Var3 = aj1Var2;
            Long l = aj1Var.e;
            if (l == null) {
                return -1;
            }
            Long l2 = aj1Var3.e;
            if (l2 == null) {
                return 1;
            }
            return l2.compareTo(l);
        }
    }

    public static class b implements GraphRequest.c {
        public final /* synthetic */ ArrayList a;

        public b(ArrayList arrayList) {
            this.a = arrayList;
        }

        @Override // com.facebook.GraphRequest.c
        public final void a(o71 o71Var) {
            try {
                if (o71Var.c == null && o71Var.b.getBoolean(FirebaseAnalytics.Param.SUCCESS)) {
                    for (int i = 0; this.a.size() > i; i++) {
                        ej1.a(((aj1) this.a.get(i)).a);
                    }
                }
            } catch (JSONException unused) {
            }
        }
    }

    public ib0(@Nullable Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.a = uncaughtExceptionHandler;
    }

    public static void a() {
        File[] fileArrListFiles;
        File fileB = ej1.b();
        if (fileB == null) {
            fileArrListFiles = new File[0];
        } else {
            fileArrListFiles = fileB.listFiles(new dj1());
            if (fileArrListFiles == null) {
                fileArrListFiles = new File[0];
            }
        }
        ArrayList arrayList = new ArrayList();
        for (File file : fileArrListFiles) {
            aj1 aj1Var = new aj1(file);
            if ((aj1Var.d == null || aj1Var.e == null) ? false : true) {
                arrayList.add(aj1Var);
            }
        }
        Collections.sort(arrayList, new a());
        JSONArray jSONArray = new JSONArray();
        for (int i = 0; i < arrayList.size() && i < 5; i++) {
            jSONArray.put(arrayList.get(i));
        }
        ej1.d("crash_reports", jSONArray, new b(arrayList));
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c1  */
    @Override // java.lang.Thread.UncaughtExceptionHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void uncaughtException(java.lang.Thread r13, java.lang.Throwable r14) {
        /*
            Method dump skipped, instruction units count: 263
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ib0.uncaughtException(java.lang.Thread, java.lang.Throwable):void");
    }
}
