package defpackage;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewParent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.WithHint;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.common.api.internal.RemoteCall;
import com.google.android.gms.internal.location.zzaz;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.analytics.FirebaseAnalytics;
import defpackage.iy;
import io.adtrace.sdk.Constants;
import ir.mservices.mybook.R;
import ir.mservices.presentation.views.timepicker.FarsiTimePickerEditText;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.StringWriter;
import java.math.BigInteger;
import java.net.URL;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Locale;
import kotlin.NoWhenBranchMatchedException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: loaded from: classes.dex */
public class t81 implements ta2, FarsiTimePickerEditText.a, RemoteCall {
    public static cp0 b;
    public static final x90[] a = new x90[0];
    public static final int[] c = {R.attr.ellipsize_index, R.attr.ellipsize_text};
    public static final t81 d = new t81();

    public static void b(String str, String str2, ArrayList arrayList, String str3, double d2, String str4, double d3, String str5) {
        cp0 cp0Var = b;
        if (cp0Var != null) {
            cp0Var.b(FirebaseAnalytics.Event.ADD_TO_WISHLIST, cp0Var.e(arrayList, str, str2, str3, str4, d2, d3), str5);
        }
    }

    @Nullable
    public static final String c(String str) throws IOException {
        int i;
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(new File(str)), 1024);
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(Constants.MD5);
            byte[] bArr = new byte[1024];
            do {
                i = bufferedInputStream.read(bArr);
                if (i > 0) {
                    messageDigest.update(bArr, 0, i);
                }
            } while (i != -1);
            String string = new BigInteger(1, messageDigest.digest()).toString(16);
            bufferedInputStream.close();
            return string;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                try {
                    bufferedInputStream.close();
                } catch (Throwable unused) {
                }
                throw th2;
            }
        }
    }

    public static Object d(Context context) {
        ComponentCallbacks2 componentCallbacks2K = da.k(context.getApplicationContext());
        boolean z = componentCallbacks2K instanceof i51;
        Object[] objArr = {componentCallbacks2K.getClass()};
        if (z) {
            return ((i51) componentCallbacks2K).i();
        }
        throw new IllegalArgumentException(String.format("Hilt BroadcastReceiver must be attached to an @AndroidEntryPoint Application. Found: %s", objArr));
    }

    public static ea0 f(Context context, boolean z) {
        ea0 ea0Var = new ea0();
        InputStream inputStream = null;
        try {
            InputStream inputStreamOpen = context.getAssets().open(z ? "defaultconfig.xml" : "defaultconfigen.xml");
            try {
                XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
                xmlPullParserNewPullParser.setInput(inputStreamOpen, null);
                for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.next()) {
                    String name = xmlPullParserNewPullParser.getName();
                    if (eventType == 3) {
                        if (name.equals("padding")) {
                            ea0Var.j = m(context, xmlPullParserNewPullParser.getAttributeValue(null, TtmlNode.LEFT));
                            ea0Var.l = m(context, xmlPullParserNewPullParser.getAttributeValue(null, TtmlNode.RIGHT));
                            ea0Var.k = m(context, xmlPullParserNewPullParser.getAttributeValue(null, "top"));
                            ea0Var.m = m(context, xmlPullParserNewPullParser.getAttributeValue(null, "bottom"));
                        } else if (name.equals("font")) {
                            ea0Var.c = xmlPullParserNewPullParser.getAttributeValue(null, "name");
                            ea0Var.b(m(context, xmlPullParserNewPullParser.getAttributeValue(null, zn.COL_SIZE)));
                            ea0Var.f = m(context, xmlPullParserNewPullParser.getAttributeValue(null, "min"));
                            ea0Var.g = m(context, xmlPullParserNewPullParser.getAttributeValue(null, "max"));
                            ea0Var.a(m(context, xmlPullParserNewPullParser.getAttributeValue(null, "linespace")));
                        }
                    }
                }
                if (inputStreamOpen != null) {
                    inputStreamOpen.close();
                }
                return ea0Var;
            } catch (Throwable th) {
                th = th;
                inputStream = inputStreamOpen;
                if (inputStream != null) {
                    inputStream.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static final String g(long j) {
        double d2 = j / ((long) 1024);
        Double.isNaN(d2);
        String str = String.format("%.1f MB", Arrays.copyOf(new Object[]{Double.valueOf(d2 / 1024.0d)}, 1));
        kb.e(str, "format(format, *args)");
        return str;
    }

    public static final float h(jp jpVar, boolean z) {
        kb.f(jpVar, "book");
        return jpVar.getCurrentPrice(z);
    }

    public static final float i(jp jpVar, boolean z) {
        kb.f(jpVar, "book");
        return jpVar.getCurrentBeforeOffPrice(z);
    }

    public static final String j(long j) {
        String str = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j / ((long) 60000)), Long.valueOf((j / ((long) 1000)) % ((long) 60))}, 2));
        kb.e(str, "format(format, *args)");
        return zp3.j(str);
    }

    public static final String k(long j) {
        long j2 = j / ((long) Constants.ONE_HOUR);
        long j3 = (j / ((long) 60000)) % ((long) 60);
        if (j2 <= 0) {
            return zp3.j(j3 + " دقیقه");
        }
        return zp3.j(j2 + " ساعت و " + j3 + " دقیقه");
    }

    public static DateFormat l(int i, int i2) {
        String str;
        String str2;
        StringBuilder sb = new StringBuilder();
        if (i == 0) {
            str = "EEEE, MMMM d, yyyy";
        } else if (i == 1) {
            str = "MMMM d, yyyy";
        } else if (i == 2) {
            str = "MMM d, yyyy";
        } else {
            if (i != 3) {
                throw new IllegalArgumentException(ad0.d("Unknown DateFormat style: ", i));
            }
            str = "M/d/yy";
        }
        sb.append(str);
        sb.append(" ");
        if (i2 == 0 || i2 == 1) {
            str2 = "h:mm:ss a z";
        } else if (i2 == 2) {
            str2 = "h:mm:ss a";
        } else {
            if (i2 != 3) {
                throw new IllegalArgumentException(ad0.d("Unknown DateFormat style: ", i2));
            }
            str2 = "h:mm a";
        }
        sb.append(str2);
        return new SimpleDateFormat(sb.toString(), Locale.US);
    }

    public static int m(Context context, String str) {
        return str.endsWith("dp") ? qk2.c(Integer.parseInt(str.substring(0, str.length() - 2)), context) : str.endsWith("sp") ? Integer.parseInt(str.substring(0, str.length() - 2)) : Integer.parseInt(str);
    }

    public static final boolean n(jp jpVar, boolean z, boolean z2) {
        kb.f(jpVar, "book");
        return (z && jpVar.isMine()) && !((jpVar.getCurrentPrice(z2) > 0.0f ? 1 : (jpVar.getCurrentPrice(z2) == 0.0f ? 0 : -1)) == 0);
    }

    public static final bq1 o(w31 w31Var) {
        kb.f(w31Var, "initializer");
        return new fi3(w31Var);
    }

    public static final bq1 p(w31 w31Var) {
        s6.c(3, "mode");
        int iB = t6.b(3);
        if (iB == 0) {
            return new fi3(w31Var);
        }
        if (iB == 1) {
            return new h13(w31Var);
        }
        if (iB == 2) {
            return new xq3(w31Var);
        }
        throw new NoWhenBranchMatchedException();
    }

    public static InputConnection q(InputConnection inputConnection, EditorInfo editorInfo, View view) {
        if (inputConnection != null && editorInfo.hintText == null) {
            ViewParent parent = view.getParent();
            while (true) {
                if (!(parent instanceof View)) {
                    break;
                }
                if (parent instanceof WithHint) {
                    editorInfo.hintText = ((WithHint) parent).getHint();
                    break;
                }
                parent = parent.getParent();
            }
        }
        return inputConnection;
    }

    public static String r(File file) throws IOException {
        Charset charset = d00.a;
        kb.f(charset, "charset");
        InputStreamReader inputStreamReader = new InputStreamReader(new FileInputStream(file), charset);
        try {
            StringWriter stringWriter = new StringWriter();
            char[] cArr = new char[8192];
            for (int i = inputStreamReader.read(cArr); i >= 0; i = inputStreamReader.read(cArr)) {
                stringWriter.write(cArr, 0, i);
            }
            String string = stringWriter.toString();
            kb.e(string, "buffer.toString()");
            l80.d(inputStreamReader, null);
            return string;
        } finally {
        }
    }

    public static Object s(Object obj, lb lbVar) {
        Object objA;
        int i = 5;
        do {
            objA = lbVar.a(obj);
            iy.a aVar = (iy.a) obj;
            iy.b bVar = (iy.b) objA;
            URL url = bVar.b;
            if (url != null) {
                ky0.e("CctTransportBackend", "Following redirect to: %s", url);
                obj = new iy.a(bVar.b, aVar.b, aVar.c);
            } else {
                obj = null;
            }
            if (obj == null) {
                break;
            }
            i--;
        } while (i >= 1);
        return objA;
    }

    public static void t(String str, String str2, ArrayList arrayList, String str3, double d2, String str4, String str5, String str6) {
        cp0 cp0Var = b;
        if (cp0Var != null) {
            Bundle bundleD = cp0Var.d(str, str2, arrayList, str3, d2, str4);
            Bundle bundle = new Bundle();
            bundle.putString(FirebaseAnalytics.Param.ITEM_LIST_ID, "ID");
            bundle.putString(FirebaseAnalytics.Param.ITEM_LIST_NAME, str5);
            bundle.putParcelableArray(FirebaseAnalytics.Param.ITEMS, new Parcelable[]{bundleD});
            cp0Var.b(FirebaseAnalytics.Event.SELECT_ITEM, bundle, str6);
        }
    }

    public static void u(File file, String str) throws IOException {
        Charset charset = d00.a;
        kb.f(str, "text");
        kb.f(charset, "charset");
        byte[] bytes = str.getBytes(charset);
        kb.e(bytes, "this as java.lang.String).getBytes(charset)");
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            fileOutputStream.write(bytes);
            l80.d(fileOutputStream, null);
        } finally {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object v(defpackage.x90 r7) {
        /*
            ya0 r0 = defpackage.ya0.COROUTINE_SUSPENDED
            qa0 r1 = r7.getContext()
            defpackage.l.e(r1)
            x90 r7 = defpackage.je0.t(r7)
            boolean r2 = r7 instanceof defpackage.kl0
            r3 = 0
            if (r2 == 0) goto L15
            kl0 r7 = (defpackage.kl0) r7
            goto L16
        L15:
            r7 = r3
        L16:
            if (r7 != 0) goto L1c
            jq3 r7 = defpackage.jq3.a
            goto L8f
        L1c:
            ta0 r2 = r7.d
            boolean r2 = r2.isDispatchNeeded(r1)
            r4 = 1
            if (r2 == 0) goto L31
            jq3 r2 = defpackage.jq3.a
            r7.f = r2
            r7.c = r4
            ta0 r2 = r7.d
            r2.dispatchYield(r1, r7)
            goto L8e
        L31:
            sx3 r2 = new sx3
            r2.<init>()
            qa0 r1 = r1.plus(r2)
            jq3 r5 = defpackage.jq3.a
            r7.f = r5
            r7.c = r4
            ta0 r6 = r7.d
            r6.dispatchYield(r1, r7)
            boolean r1 = r2.a
            if (r1 == 0) goto L8e
            uk3 r1 = defpackage.uk3.a
            yt0 r1 = defpackage.uk3.a()
            ld<ml0<?>> r2 = r1.c
            if (r2 == 0) goto L5c
            int r6 = r2.b
            int r2 = r2.c
            if (r6 != r2) goto L5a
            goto L5c
        L5a:
            r2 = 0
            goto L5d
        L5c:
            r2 = 1
        L5d:
            if (r2 == 0) goto L60
            goto L82
        L60:
            boolean r2 = r1.d0()
            if (r2 == 0) goto L6e
            r7.f = r5
            r7.c = r4
            r1.b0(r7)
            goto L83
        L6e:
            r1.c0(r4)
            r7.run()     // Catch: java.lang.Throwable -> L7b
        L74:
            boolean r2 = r1.f0()     // Catch: java.lang.Throwable -> L7b
            if (r2 != 0) goto L74
            goto L7f
        L7b:
            r2 = move-exception
            r7.g(r2, r3)     // Catch: java.lang.Throwable -> L89
        L7f:
            r1.N(r4)
        L82:
            r4 = 0
        L83:
            if (r4 == 0) goto L86
            goto L8e
        L86:
            jq3 r7 = defpackage.jq3.a
            goto L8f
        L89:
            r7 = move-exception
            r1.N(r4)
            throw r7
        L8e:
            r7 = r0
        L8f:
            if (r7 != r0) goto L92
            return r7
        L92:
            jq3 r7 = defpackage.jq3.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t81.v(x90):java.lang.Object");
    }

    @Override // ir.mservices.presentation.views.timepicker.FarsiTimePickerEditText.a
    public boolean a(int i) {
        return i >= 0 && i < 60;
    }

    @Override // com.google.android.gms.common.api.internal.RemoteCall
    public void accept(Object obj, Object obj2) {
        ((zzaz) obj).zzK(new z54((TaskCompletionSource) obj2));
    }

    @Override // defpackage.ta2
    public Object e() {
        return new LinkedHashSet();
    }
}
