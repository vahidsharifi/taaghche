package com.webengage.sdk.android.w0.a;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.webengage.sdk.android.actions.render.CallToAction;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
class a extends com.webengage.sdk.android.a {
    private Context c;
    public Bundle d;
    public CallToAction.TYPE e;
    public boolean f;

    /* JADX INFO: renamed from: com.webengage.sdk.android.w0.a.a$a, reason: collision with other inner class name */
    public static /* synthetic */ class C0113a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[CallToAction.TYPE.values().length];
            a = iArr;
            try {
                iArr[CallToAction.TYPE.LAUNCH_ACTIVITY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[CallToAction.TYPE.LINK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public a(Context context) {
        super(context);
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = false;
        this.c = context.getApplicationContext();
    }

    private void r() {
        Intent launchIntentForPackage = this.c.getPackageManager().getLaunchIntentForPackage(this.c.getPackageName());
        Bundle bundle = this.d;
        if (bundle != null && bundle.getBundle("custom_data") != null) {
            launchIntentForPackage.putExtras(this.d.getBundle("custom_data"));
        }
        this.c.startActivity(launchIntentForPackage);
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x00ed  */
    @Override // com.webengage.sdk.android.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object d(java.lang.Object r7) {
        /*
            Method dump skipped, instruction units count: 241
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.webengage.sdk.android.w0.a.a.d(java.lang.Object):java.lang.Object");
    }

    @Override // com.webengage.sdk.android.a
    public Object d(Map<String, Object> map) {
        List<String> pathSegments;
        Bundle extras = ((Intent) map.get("action_data")).getExtras();
        this.d = extras;
        if (extras != null) {
            this.f = extras.getBoolean("launch_app_if_invalid", false);
            String string = this.d.getString("deeplink_uri");
            if (string != null) {
                try {
                    pathSegments = Uri.parse(string).getPathSegments();
                } catch (Exception unused) {
                    pathSegments = null;
                }
                if (pathSegments != null) {
                    if (pathSegments.size() > 0) {
                        this.e = CallToAction.TYPE.valueFromString(pathSegments.get(0));
                    }
                    if (this.e != null && pathSegments.size() > 1) {
                        return pathSegments.get(1);
                    }
                }
            }
        }
        return null;
    }

    @Override // com.webengage.sdk.android.a
    public void e(Object obj) {
    }
}
