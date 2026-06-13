package defpackage;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Base64;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.facebook.AccessToken;
import com.facebook.GraphRequest;
import com.facebook.c;
import com.google.firebase.crashlytics.internal.common.AbstractSpiCall;
import java.io.ByteArrayOutputStream;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Locale;
import java.util.Timer;
import java.util.UUID;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class iu3 {
    public static final /* synthetic */ int e = 0;
    public WeakReference<Activity> b;
    public Timer c;
    public String d = null;
    public final Handler a = new Handler(Looper.getMainLooper());

    public static class a implements GraphRequest.c {
        @Override // com.facebook.GraphRequest.c
        public final void a(o71 o71Var) {
            int i = iu3.e;
            HashMap<String, String> map = sv1.c;
            c.g();
        }
    }

    public static class b implements Callable<String> {
        public WeakReference<View> a;

        public b(View view) {
            this.a = new WeakReference<>(view);
        }

        @Override // java.util.concurrent.Callable
        public final String call() {
            View view = this.a.get();
            if (view == null || view.getWidth() == 0 || view.getHeight() == 0) {
                return "";
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.RGB_565);
            view.draw(new Canvas(bitmapCreateBitmap));
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmapCreateBitmap.compress(Bitmap.CompressFormat.JPEG, 10, byteArrayOutputStream);
            return Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
        }
    }

    public iu3(Activity activity) {
        this.b = new WeakReference<>(activity);
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static GraphRequest a(String str, AccessToken accessToken, String str2, String str3) {
        if (str == null) {
            return null;
        }
        GraphRequest graphRequestN = GraphRequest.n(accessToken, String.format(Locale.US, "%s/app_indexing", str2), null, null);
        Bundle bundle = graphRequestN.e;
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putString("tree", str);
        bundle.putString("app_version", tb.b());
        bundle.putString("platform", AbstractSpiCall.ANDROID_CLIENT_TYPE);
        bundle.putString("request_type", str3);
        if (str3.equals("app_indexing")) {
            if (v40.d == null) {
                v40.d = UUID.randomUUID().toString();
            }
            bundle.putString("device_session_id", v40.d);
        }
        graphRequestN.e = bundle;
        graphRequestN.v(new a());
        return graphRequestN;
    }
}
