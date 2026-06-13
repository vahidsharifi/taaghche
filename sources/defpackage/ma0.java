package defpackage;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.graphics.Color;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.util.Base64;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.DrawableRes;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import androidx.core.view.ViewCompat;
import com.microsoft.appcenter.crashes.Crashes;
import ir.mservices.mybook.R;
import ir.mservices.presentation.views.EditText;
import ir.mservices.presentation.views.TextInputLayout;
import ir.taaghche.native_libs.native_libsJNI;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.PrivateKey;
import java.security.Signature;
import java.security.spec.PKCS8EncodedKeySpec;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ma0 {

    /* JADX INFO: loaded from: classes3.dex */
    public class a implements View.OnTouchListener {
        public final /* synthetic */ EditText a;
        public final /* synthetic */ TextInputLayout b;

        public a(EditText editText, TextInputLayout textInputLayout) {
            this.a = editText;
            this.b = textInputLayout;
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getX() >= qk2.c(33.0f, this.a.getContext())) {
                return false;
            }
            if (motionEvent.getAction() != 1) {
                return true;
            }
            this.a.setText("");
            this.b.setError(null);
            return true;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    public class b extends tj1 {
        public final /* synthetic */ Application b;
        public final /* synthetic */ int c;
        public final /* synthetic */ boolean d;

        public b(Application application, int i, boolean z) {
            this.b = application;
            this.c = i;
            this.d = z;
        }

        @Override // defpackage.tj1
        public final Iterable d() {
            return Collections.singletonList(vs0.f(mj0.a(this.b, this.c, this.d), "description"));
        }
    }

    public static void a(Context context, TextInputLayout textInputLayout, boolean z, @DrawableRes int i) {
        if (z) {
            textInputLayout.setStartIconVisible(true);
            textInputLayout.setStartIconDrawable(ContextCompat.getDrawable(context, R.drawable.ic_edittext_clear));
            textInputLayout.setStartIconTintList(qk3.b().Q(context));
        } else {
            if (i == 0) {
                textInputLayout.setStartIconVisible(false);
                return;
            }
            textInputLayout.setStartIconVisible(true);
            textInputLayout.setStartIconDrawable(ContextCompat.getDrawable(context, i));
            textInputLayout.setStartIconTintList(qk3.b().Q(context));
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public static void b(TextInputLayout textInputLayout, EditText editText) {
        editText.setOnTouchListener(new a(editText, textInputLayout));
    }

    public static void c(Context context, String str, String str2) {
        ((ClipboardManager) context.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText(str, str2));
    }

    public static String d(String str) {
        return e(str, 0, 800);
    }

    public static String e(String str, int i, int i2) {
        if (i2 <= 0 && i <= 0) {
            i2 = 298;
            i = 202;
        }
        return f(str, i, i2);
    }

    public static String f(String str, int i, int i2) {
        if (str == null || str.trim().equals("")) {
            return null;
        }
        return Uri.parse(str).buildUpon().appendQueryParameter("width", i + "").appendQueryParameter("height", i2 + "").build().toString();
    }

    public static String g(String str) {
        try {
            byte[] bytes = str.getBytes(native_libsJNI.Fed52309a961cb3dae63443b2053187d6("myBookId"));
            String strFafcc99789e8a3c677d5551d15baf1e39 = native_libsJNI.Fafcc99789e8a3c677d5551d15baf1e39("myLibraryId");
            PrivateKey privateKeyN = n(native_libsJNI.F9acd8814eb2dff1a9d8e2ea97cfcb475("myBookId"));
            Signature signature = Signature.getInstance(strFafcc99789e8a3c677d5551d15baf1e39);
            signature.initSign(privateKeyN);
            signature.update(bytes);
            return Base64.encodeToString(signature.sign(), 2);
        } catch (UnsupportedEncodingException | NullPointerException | GeneralSecurityException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static List<String> h(Context context, Intent intent) {
        ArrayList arrayList = new ArrayList();
        List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(intent, Build.VERSION.SDK_INT >= 23 ? 131072 : 0);
        if (listQueryIntentActivities != null && !listQueryIntentActivities.isEmpty()) {
            Iterator<ResolveInfo> it = listQueryIntentActivities.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().activityInfo.packageName);
            }
        }
        return arrayList;
    }

    public static void i(Application application, String str, int i, boolean z) {
        b bVar = new b(application, i, z);
        if (pa.b) {
            return;
        }
        pa.a = new ma(application, str);
        Crashes crashes = Crashes.getInstance();
        synchronized (crashes) {
            crashes.k = bVar;
        }
        ma maVar = pa.a;
        Application application2 = maVar.a;
        String str2 = maVar.b;
        Class[] clsArr = {Crashes.class};
        la laVarC = la.c();
        synchronized (laVarC) {
            if (str2 != null) {
                if (!str2.isEmpty()) {
                    laVarC.a(application2, str2, clsArr);
                }
            }
        }
        pa.b = true;
    }

    public static boolean j(Context context, String str) {
        File file = new File(str);
        if (!file.exists()) {
            return false;
        }
        Intent intent = new Intent();
        if (Build.VERSION.SDK_INT >= 24) {
            try {
                Uri uriForFile = FileProvider.getUriForFile(context, context.getString(R.string.file_provider_authority), file);
                intent.setAction("android.intent.action.INSTALL_PACKAGE");
                intent.setData(uriForFile);
            } catch (Exception e) {
                e.printStackTrace();
                return false;
            }
        } else {
            intent.setAction("android.intent.action.VIEW");
            intent.setDataAndType(Uri.fromFile(file), "application/vnd.android.package-archive");
        }
        intent.setFlags(268435457);
        context.startActivity(intent);
        return true;
    }

    public static boolean k(String str, String str2) {
        if (str == null && str2 == null) {
            return true;
        }
        if (str == null || str2 == null) {
            return false;
        }
        return str.equals(str2);
    }

    public static boolean l(Context context) {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    public static boolean m(String str) {
        return str == null || str.isEmpty();
    }

    public static PrivateKey n(String str) {
        return KeyFactory.getInstance(native_libsJNI.F164e8f45ec8c508921e98c20a0179ab9("myBookId")).generatePrivate(new PKCS8EncodedKeySpec(Base64.decode(str, 0)));
    }

    public static int o(String str) {
        try {
            return Color.parseColor(str);
        } catch (Exception unused) {
            return ViewCompat.MEASURED_STATE_MASK;
        }
    }
}
