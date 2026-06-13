package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.IBinder;
import androidx.annotation.Nullable;
import com.facebook.c;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class oh1 {
    public static final HashMap<String, Method> a = new HashMap<>();
    public static final HashMap<String, Class<?>> b = new HashMap<>();
    public static final String c;
    public static final SharedPreferences d;
    public static final SharedPreferences e;

    static {
        HashSet<uv1> hashSet = c.a;
        at3.d();
        c = c.i.getPackageName();
        at3.d();
        d = c.i.getSharedPreferences("com.facebook.internal.SKU_DETAILS", 0);
        at3.d();
        e = c.i.getSharedPreferences("com.facebook.internal.PURCHASE", 0);
    }

    public static ArrayList<String> a(ArrayList<String> arrayList) {
        ArrayList<String> arrayList2 = new ArrayList<>();
        SharedPreferences.Editor editorEdit = e.edit();
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        for (String str : arrayList) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                String string = jSONObject.getString("productId");
                long j = jSONObject.getLong("purchaseTime");
                String string2 = jSONObject.getString("purchaseToken");
                if (jCurrentTimeMillis - (j / 1000) <= 86400 && !e.getString(string, "").equals(string2)) {
                    editorEdit.putString(string, string2);
                    arrayList2.add(str);
                }
            } catch (JSONException unused) {
            }
        }
        editorEdit.apply();
        return arrayList2;
    }

    @Nullable
    public static Class<?> b(Context context, String str) {
        HashMap<String, Class<?>> map = b;
        Class<?> clsLoadClass = map.get(str);
        if (clsLoadClass != null) {
            return clsLoadClass;
        }
        try {
            clsLoadClass = context.getClassLoader().loadClass(str);
            map.put(str, clsLoadClass);
            return clsLoadClass;
        } catch (ClassNotFoundException unused) {
            return clsLoadClass;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Nullable
    public static Method c(Class<?> cls, String str) {
        HashMap<String, Method> map = a;
        Method declaredMethod = map.get(str);
        if (declaredMethod != null) {
            return declaredMethod;
        }
        Class<?>[] clsArr = null;
        byte b2 = -1;
        try {
            switch (str.hashCode()) {
                case -1801122596:
                    if (str.equals("getPurchases")) {
                        b2 = 3;
                    }
                    break;
                case -1450694211:
                    if (str.equals("isBillingSupported")) {
                        b2 = 2;
                    }
                    break;
                case -1123215065:
                    if (str.equals("asInterface")) {
                        b2 = 0;
                    }
                    break;
                case -594356707:
                    if (str.equals("getPurchaseHistory")) {
                        b2 = 4;
                    }
                    break;
                case -573310373:
                    if (str.equals("getSkuDetails")) {
                        b2 = 1;
                    }
                    break;
            }
            if (b2 == 0) {
                clsArr = new Class[]{IBinder.class};
            } else if (b2 == 1) {
                clsArr = new Class[]{Integer.TYPE, String.class, String.class, Bundle.class};
            } else if (b2 == 2) {
                clsArr = new Class[]{Integer.TYPE, String.class, String.class};
            } else if (b2 == 3) {
                clsArr = new Class[]{Integer.TYPE, String.class, String.class, String.class};
            } else if (b2 == 4) {
                clsArr = new Class[]{Integer.TYPE, String.class, String.class, String.class, Bundle.class};
            }
            declaredMethod = cls.getDeclaredMethod(str, clsArr);
            map.put(str, declaredMethod);
            return declaredMethod;
        } catch (NoSuchMethodException unused) {
            return declaredMethod;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.ArrayList<java.lang.String> d(android.content.Context r9, java.lang.Object r10, java.lang.String r11) {
        /*
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            if (r10 != 0) goto L8
            return r0
        L8:
            java.lang.Boolean r1 = f(r9, r10, r11)
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L5c
            r1 = 0
            r2 = 0
            r3 = r1
            r4 = 0
        L16:
            r5 = 4
            java.lang.Object[] r5 = new java.lang.Object[r5]
            r6 = 3
            java.lang.Integer r7 = java.lang.Integer.valueOf(r6)
            r5[r2] = r7
            r7 = 1
            java.lang.String r8 = defpackage.oh1.c
            r5[r7] = r8
            r7 = 2
            r5[r7] = r11
            r5[r6] = r3
            java.lang.String r3 = "com.android.vending.billing.IInAppBillingService"
            java.lang.String r6 = "getPurchases"
            java.lang.Object r3 = e(r9, r3, r6, r10, r5)
            if (r3 == 0) goto L55
            android.os.Bundle r3 = (android.os.Bundle) r3
            java.lang.String r5 = "RESPONSE_CODE"
            int r5 = r3.getInt(r5)
            if (r5 != 0) goto L55
            java.lang.String r5 = "INAPP_PURCHASE_DATA_LIST"
            java.util.ArrayList r5 = r3.getStringArrayList(r5)
            if (r5 == 0) goto L5c
            int r6 = r5.size()
            int r4 = r4 + r6
            r0.addAll(r5)
            java.lang.String r5 = "INAPP_CONTINUATION_TOKEN"
            java.lang.String r3 = r3.getString(r5)
            goto L56
        L55:
            r3 = r1
        L56:
            r5 = 30
            if (r4 >= r5) goto L5c
            if (r3 != 0) goto L16
        L5c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oh1.d(android.content.Context, java.lang.Object, java.lang.String):java.util.ArrayList");
    }

    @Nullable
    public static Object e(Context context, String str, String str2, Object obj, Object[] objArr) {
        Method methodC;
        Class<?> clsB = b(context, str);
        if (clsB == null || (methodC = c(clsB, str2)) == null) {
            return null;
        }
        if (obj != null) {
            obj = clsB.cast(obj);
        }
        try {
            return methodC.invoke(obj, objArr);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    public static Boolean f(Context context, Object obj, String str) {
        if (obj == null) {
            return Boolean.FALSE;
        }
        boolean z = false;
        Object objE = e(context, "com.android.vending.billing.IInAppBillingService", "isBillingSupported", obj, new Object[]{3, c, str});
        if (objE != null && ((Integer) objE).intValue() == 0) {
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
