package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.os.Environment;
import android.os.Process;
import android.os.StatFs;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import android.view.Display;
import android.view.WindowManager;
import ir.taaghche.native_libs.StringVector;
import ir.taaghche.native_libs.native_libsJNI;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class mj0 {
    public static String a(Context context, int i, boolean z) {
        String string;
        String strC;
        int i2;
        int i3;
        if (i != -1) {
            StringBuilder sbE = v1.e("Last open bookId:\n" + i + "\n", "Last open book is sample:\n");
            sbE.append(String.valueOf(z));
            sbE.append("\n");
            string = sbE.toString();
        } else {
            string = "";
        }
        StringBuilder sbE2 = v1.e(string, "Available Memory:\n");
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        sbE2.append(Long.toString(((long) statFs.getAvailableBlocks()) * ((long) statFs.getBlockSize())));
        sbE2.append("\n");
        StringBuilder sbE3 = v1.e(sbE2.toString(), "Total Internal Memory:\n");
        StatFs statFs2 = new StatFs(Environment.getDataDirectory().getPath());
        sbE3.append(Long.toString(((long) statFs2.getBlockCount()) * ((long) statFs2.getBlockSize())));
        sbE3.append("\n");
        StringBuilder sbE4 = v1.e(sbE3.toString(), "Android Build Details:\n");
        sbE4.append(kx0.f(Build.class, ""));
        sbE4.append(kx0.f(Build.VERSION.class, "VERSION"));
        sbE4.append("\n");
        StringBuilder sbE5 = v1.e(sbE4.toString(), "Crash Configuration:\n");
        Context applicationContext = context.getApplicationContext();
        SparseArray<String> sparseArray = w70.a;
        try {
            strC = w70.c(applicationContext.getResources().getConfiguration());
        } catch (RuntimeException unused) {
            applicationContext.getPackageName();
            strC = "Couldn't retrieve crash config";
        }
        StringBuilder sbE6 = v1.e(h0.a(sbE5, strC, "\n"), "Display:\n");
        Context applicationContext2 = context.getApplicationContext();
        SparseArray<String> sparseArray2 = rl0.a;
        StringBuilder sb = new StringBuilder();
        Display[] displayArr = null;
        try {
            i2 = Build.VERSION.class.getField("SDK_INT").getInt(null);
        } catch (IllegalAccessException unused2) {
            i2 = Integer.parseInt(Build.VERSION.SDK);
        } catch (IllegalArgumentException unused3) {
            i2 = Integer.parseInt(Build.VERSION.SDK);
        } catch (NoSuchFieldException unused4) {
            i2 = Integer.parseInt(Build.VERSION.SDK);
        } catch (SecurityException unused5) {
            i2 = Integer.parseInt(Build.VERSION.SDK);
        }
        char c = 1;
        int i4 = 0;
        if (i2 < 17) {
            displayArr = new Display[]{((WindowManager) applicationContext2.getSystemService("window")).getDefaultDisplay()};
        } else {
            try {
                Object systemService = applicationContext2.getSystemService((String) applicationContext2.getClass().getField("DISPLAY_SERVICE").get(null));
                displayArr = (Display[]) systemService.getClass().getMethod("getDisplays", new Class[0]).invoke(systemService, new Object[0]);
            } catch (IllegalAccessException | IllegalArgumentException | NoSuchFieldException | NoSuchMethodException | SecurityException | InvocationTargetException unused6) {
            }
        }
        int length = displayArr.length;
        int i5 = 0;
        while (i5 < length) {
            Display display = displayArr[i5];
            display.getMetrics(new DisplayMetrics());
            StringBuilder sb2 = new StringBuilder();
            StringBuilder sb3 = new StringBuilder();
            try {
                Class<?> cls = display.getClass();
                Class<?>[] clsArr = new Class[2];
                clsArr[i4] = Point.class;
                clsArr[c] = Point.class;
                Method method = cls.getMethod("getCurrentSizeRange", clsArr);
                Point point = new Point();
                Point point2 = new Point();
                Object[] objArr = new Object[2];
                objArr[i4] = point;
                objArr[1] = point2;
                method.invoke(display, objArr);
                sb3.append(display.getDisplayId());
                sb3.append(".currentSizeRange.smallest=[");
                sb3.append(point.x);
                sb3.append(',');
                sb3.append(point.y);
                sb3.append(']');
                sb3.append('\n');
                sb3.append(display.getDisplayId());
                sb3.append(".currentSizeRange.largest=[");
                sb3.append(point2.x);
                sb3.append(',');
                sb3.append(point2.y);
                sb3.append(']');
                sb3.append('\n');
            } catch (IllegalAccessException | IllegalArgumentException | NoSuchMethodException | SecurityException | InvocationTargetException unused7) {
            }
            sb2.append(sb3.toString());
            StringBuilder sb4 = new StringBuilder();
            try {
                int iIntValue = ((Integer) display.getClass().getMethod("getFlags", new Class[i4]).invoke(display, new Object[i4])).intValue();
                Field[] fields = display.getClass().getFields();
                int length2 = fields.length;
                int i6 = 0;
                while (i6 < length2) {
                    Field field = fields[i6];
                    i3 = length;
                    try {
                        if (field.getName().startsWith("FLAG_")) {
                            rl0.a.put(field.getInt(null), field.getName());
                        }
                        i6++;
                        length = i3;
                    } catch (IllegalAccessException | IllegalArgumentException | NoSuchMethodException | SecurityException | InvocationTargetException unused8) {
                    }
                }
                i3 = length;
                sb4.append(display.getDisplayId());
                sb4.append(".flags=");
                sb4.append(rl0.a(rl0.a, iIntValue));
                sb4.append('\n');
            } catch (IllegalAccessException | IllegalArgumentException | NoSuchMethodException | SecurityException | InvocationTargetException unused9) {
                i3 = length;
            }
            sb2.append(sb4.toString());
            sb2.append(display.getDisplayId());
            sb2.append(".height=");
            sb2.append(display.getHeight());
            sb2.append('\n');
            sb2.append(rl0.b(display, "getMetrics"));
            StringBuilder sb5 = new StringBuilder();
            try {
                String str = (String) display.getClass().getMethod("getName", new Class[0]).invoke(display, new Object[0]);
                sb5.append(display.getDisplayId());
                sb5.append(".name=");
                sb5.append(str);
                sb5.append('\n');
            } catch (IllegalAccessException | IllegalArgumentException | NoSuchMethodException | SecurityException | InvocationTargetException unused10) {
            }
            sb2.append(sb5.toString());
            sb2.append(display.getDisplayId());
            sb2.append(".orientation=");
            sb2.append(display.getOrientation());
            sb2.append('\n');
            sb2.append(display.getDisplayId());
            sb2.append(".pixelFormat=");
            sb2.append(display.getPixelFormat());
            sb2.append('\n');
            sb2.append(rl0.b(display, "getRealMetrics"));
            sb2.append(rl0.c(display, "getRealSize"));
            StringBuilder sb6 = new StringBuilder();
            try {
                Method method2 = display.getClass().getMethod("getRectSize", Rect.class);
                Rect rect = new Rect();
                method2.invoke(display, rect);
                sb6.append(display.getDisplayId());
                sb6.append(".rectSize=[");
                sb6.append(rect.top);
                sb6.append(',');
                sb6.append(rect.left);
                sb6.append(',');
                sb6.append(rect.width());
                sb6.append(',');
                sb6.append(rect.height());
                sb6.append(']');
                sb6.append('\n');
            } catch (IllegalAccessException | IllegalArgumentException | NoSuchMethodException | SecurityException | InvocationTargetException unused11) {
            }
            sb2.append((Object) sb6.toString());
            sb2.append(display.getDisplayId());
            sb2.append(".refreshRate=");
            sb2.append(display.getRefreshRate());
            sb2.append('\n');
            StringBuilder sb7 = new StringBuilder();
            try {
                int iIntValue2 = ((Integer) display.getClass().getMethod("getRotation", new Class[0]).invoke(display, new Object[0])).intValue();
                sb7.append(display.getDisplayId());
                sb7.append(".rotation=");
                if (iIntValue2 == 0) {
                    sb7.append("ROTATION_0");
                } else if (iIntValue2 == 1) {
                    sb7.append("ROTATION_90");
                } else if (iIntValue2 == 2) {
                    sb7.append("ROTATION_180");
                } else if (iIntValue2 != 3) {
                    sb7.append(iIntValue2);
                } else {
                    sb7.append("ROTATION_270");
                }
                sb7.append('\n');
            } catch (IllegalAccessException | IllegalArgumentException | NoSuchMethodException | SecurityException | InvocationTargetException unused12) {
            }
            sb2.append((Object) sb7.toString());
            sb2.append(rl0.c(display, "getSize"));
            sb2.append(display.getDisplayId());
            sb2.append(".width=");
            sb2.append(display.getWidth());
            sb2.append('\n');
            StringBuilder sb8 = new StringBuilder();
            try {
                Boolean bool = (Boolean) display.getClass().getMethod("isValid", new Class[0]).invoke(display, new Object[0]);
                sb8.append(display.getDisplayId());
                sb8.append(".isValid=");
                sb8.append(bool);
                sb8.append('\n');
            } catch (IllegalAccessException | IllegalArgumentException | NoSuchMethodException | SecurityException | InvocationTargetException unused13) {
            }
            sb2.append((Object) sb8.toString());
            sb.append((Object) sb2.toString());
            i5++;
            c = 1;
            i4 = 0;
            length = i3;
        }
        sbE6.append(sb.toString());
        sbE6.append("\n");
        StringBuilder sbE7 = v1.e(sbE6.toString(), "Dump System Memory Info:\n");
        StringBuilder sb9 = new StringBuilder();
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add("dumpsys");
            arrayList.add("meminfo");
            arrayList.add(Integer.toString(Process.myPid()));
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec((String[]) arrayList.toArray(new String[arrayList.size()])).getInputStream()), 8192);
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                sb9.append(line);
                sb9.append("\n");
            }
        } catch (IOException unused14) {
        }
        sbE7.append(sb9.toString());
        sbE7.append("\n");
        StringBuilder sbE8 = v1.e(sbE7.toString(), "Environment:\n");
        StringBuilder sb10 = new StringBuilder();
        for (Method method3 : Environment.class.getMethods()) {
            if (method3.getParameterTypes().length == 0 && ((method3.getName().startsWith("get") || method3.getName().startsWith("is")) && !method3.getName().equals("getClass"))) {
                try {
                    sb10.append(method3.getName());
                    sb10.append('=');
                    sb10.append(method3.invoke(null, null));
                    sb10.append("\n");
                } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException unused15) {
                }
            }
        }
        sbE8.append(sb10.toString());
        sbE8.append("\n");
        String string2 = sbE8.toString();
        if (i == -1) {
            return string2;
        }
        String strA = th3.a(string2, "Native Log:\n");
        StringVector stringVector = new StringVector(native_libsJNI.F9ddc9743d60b13bd67441ccc5d87cd81());
        for (int i7 = 0; i7 < stringVector.b(); i7++) {
            StringBuilder sbE9 = v1.e(strA, "     ");
            sbE9.append(stringVector.a(i7));
            sbE9.append("\n");
            strA = sbE9.toString();
        }
        return strA;
    }
}
