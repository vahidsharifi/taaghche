package com.webengage.sdk.android.w0.b;

import android.content.Context;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.gcm.GoogleCloudMessaging;
import com.webengage.sdk.android.Logger;
import com.webengage.sdk.android.WebEngage;
import com.webengage.sdk.android.actions.exception.GCMRegistrationException;
import com.webengage.sdk.android.k;
import com.webengage.sdk.android.utils.i;
import defpackage.p12;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
class a extends com.webengage.sdk.android.a {
    private Context c;

    public a(Context context) {
        super(context);
        this.c = null;
        this.c = context.getApplicationContext();
    }

    @Override // com.webengage.sdk.android.a
    public Object d(Object obj) {
        String str;
        if (obj == null) {
            return null;
        }
        if (!i.h()) {
            Logger.e("WebEngage", "GoogleCloudMessaging class not found");
            return null;
        }
        int iIsGooglePlayServicesAvailable = GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable(this.c);
        if (iIsGooglePlayServicesAvailable == 0 || iIsGooglePlayServicesAvailable == 2) {
            if (iIsGooglePlayServicesAvailable == 2) {
                Logger.w("WebEngage", "Please update your google play service");
                b(new GCMRegistrationException("Google play service update required"));
            }
            try {
                String strRegister = GoogleCloudMessaging.getInstance(this.c).register(new String[]{(String) obj});
                if (strRegister == null || strRegister.isEmpty() || h().equals(strRegister)) {
                    return null;
                }
                f(strRegister);
                return strRegister;
            } catch (Exception e) {
                return e;
            }
        }
        StringBuilder sbA = p12.a("Google play services ");
        if (iIsGooglePlayServicesAvailable == 1) {
            str = "is missing ";
        } else if (iIsGooglePlayServicesAvailable == 3) {
            str = "is disabled ";
        } else {
            if (iIsGooglePlayServicesAvailable != 9) {
                if (iIsGooglePlayServicesAvailable == 18) {
                    str = "is currently updating ";
                }
                sbA.append("on this device");
                Logger.e("WebEngage", sbA.toString());
                b(new GCMRegistrationException(sbA.toString()));
                return null;
            }
            str = "version is invalid ";
        }
        sbA.append(str);
        sbA.append("on this device");
        Logger.e("WebEngage", sbA.toString());
        b(new GCMRegistrationException(sbA.toString()));
        return null;
    }

    @Override // com.webengage.sdk.android.a
    public Object d(Map<String, Object> map) {
        String gcmProjectNumber = WebEngage.get().getWebEngageConfig().getGcmProjectNumber();
        if (gcmProjectNumber != null) {
            return gcmProjectNumber;
        }
        Logger.e("WebEngage", "AndroidManifest : GCM Project Number is not set,unable to register");
        return null;
    }

    @Override // com.webengage.sdk.android.a
    public void e(Object obj) {
        if (obj != null) {
            if (obj instanceof String) {
                String str = (String) obj;
                HashMap map = new HashMap();
                map.put("gcm_regId", str);
                map.put("gcm_project_number", WebEngage.get().getWebEngageConfig().getGcmProjectNumber());
                a(k.b("gcm_registered", null, map, null, this.c));
                a(this.c).onGCMRegistered(this.c, str);
            } else if (obj instanceof Exception) {
                StringBuilder sbA = p12.a("GCM Register Error : ");
                Exception exc = (Exception) obj;
                sbA.append(exc.getMessage());
                Logger.e("WebEngage", sbA.toString());
                b(new GCMRegistrationException(exc.getMessage()));
            }
        }
        b.a.set(false);
    }
}
