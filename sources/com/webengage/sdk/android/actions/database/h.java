package com.webengage.sdk.android.actions.database;

import android.content.Context;
import com.google.android.exoplayer2.util.MimeTypes;
import com.webengage.sdk.android.actions.render.CarouselV1CallToAction;
import com.webengage.sdk.android.actions.render.PushNotificationData;
import com.webengage.sdk.android.utils.WebEngageConstant;
import defpackage.th3;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
class h extends com.webengage.sdk.android.a {
    private Context c;
    private Object d;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[WebEngageConstant.a.values().length];
            b = iArr;
            try {
                iArr[WebEngageConstant.a.PUSH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[WebEngageConstant.a.NOTIFICATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[WebEngageConstant.STYLE.values().length];
            a = iArr2;
            try {
                iArr2[WebEngageConstant.STYLE.BIG_PICTURE.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[WebEngageConstant.STYLE.CAROUSEL_V1.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[WebEngageConstant.STYLE.RATING_V1.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public h(Context context) {
        super(context);
        this.c = null;
        this.d = null;
        this.c = context.getApplicationContext();
    }

    private void a(com.webengage.sdk.android.l lVar) {
        Map<String, Object> mapF = DataHolder.get().f();
        Map<String, Object> mapC = lVar.c();
        HashMap map = new HashMap();
        if (mapF != null) {
            map.putAll(mapF);
        }
        if (mapC != null) {
            map.putAll(mapC);
        }
        lVar.a(map);
    }

    private void a(com.webengage.sdk.android.l lVar, w wVar, boolean z) {
        Map<String, Object> mapL = lVar.l();
        if (mapL == null) {
            mapL = new HashMap<>();
        }
        lVar.c(wVar.a(mapL, z));
    }

    private void a(com.webengage.sdk.android.l lVar, WebEngageConstant.a aVar) {
        Map<String, Object> mapL;
        String str;
        if (aVar == null || a.b[aVar.ordinal()] != 1 || (mapL = lVar.l()) == null || (str = (String) mapL.get("id")) == null) {
            return;
        }
        try {
            PushNotificationData pushNotificationData = new PushNotificationData(new JSONObject(c(str)), this.c);
            if (pushNotificationData.getCustomData() != null) {
                HashMap map = new HashMap();
                Map<String, Object> mapC = lVar.c();
                if (mapC != null) {
                    map.putAll(mapC);
                }
                map.putAll(com.webengage.sdk.android.utils.l.a(pushNotificationData.getCustomData()));
                lVar.a(map);
            }
        } catch (Exception unused) {
        }
    }

    private boolean a(com.webengage.sdk.android.l lVar, List<Object> list) {
        String str;
        if (lVar != null && list != null && list.size() > 2 && "event".equals(list.get(0).toString()) && lVar.d().equals(list.get(2)) && (str = (String) list.get(1)) != null) {
            if ("custom".equals(str)) {
                return MimeTypes.BASE_TYPE_APPLICATION.equals(lVar.b());
            }
            if ("system".equals(str)) {
                return "system".equals(lVar.b());
            }
        }
        return false;
    }

    private void b(com.webengage.sdk.android.l lVar) {
        Map<String, Object> mapC = lVar.c();
        Map<String, Object> mapL = lVar.l();
        HashMap map = new HashMap();
        if (mapL != null) {
            mapL.put("event_time", lVar.e());
            map.put("we_wk_sys", mapL);
        }
        if (mapC != null) {
            map.putAll(mapC);
        }
        String strB = lVar.b();
        String strD = lVar.d();
        if ("system".equals(strB) && !strD.startsWith("we_")) {
            strD = th3.a("we_", strD);
        }
        DataHolder.get().c(strD, map);
        Map<String, List<Object>> mapX = DataHolder.get().x();
        if (mapX != null) {
            Iterator<Map.Entry<String, List<Object>>> it = mapX.entrySet().iterator();
            while (it.hasNext()) {
                List<Object> value = it.next().getValue();
                if (value != null) {
                    Iterator<Object> it2 = value.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        List<Object> list = (List) it2.next();
                        if (list != null && list.size() != 0 && a(lVar, list)) {
                            DataHolder.get().d(strD, map);
                            break;
                        }
                    }
                }
            }
        }
    }

    private void i(String str) {
        PushNotificationData pushNotificationData;
        HashSet hashSet;
        try {
            pushNotificationData = new PushNotificationData(new JSONObject(c(str)), this.c);
        } catch (JSONException unused) {
            pushNotificationData = null;
        }
        if (pushNotificationData == null || !pushNotificationData.isBigNotification() || pushNotificationData.getStyle() == null) {
            return;
        }
        int i = a.a[pushNotificationData.getStyle().ordinal()];
        if (i == 2) {
            hashSet = new HashSet();
            List<CarouselV1CallToAction> callToActions = pushNotificationData.getCarouselV1Data().getCallToActions();
            if (callToActions != null) {
                Iterator<CarouselV1CallToAction> it = callToActions.iterator();
                while (it.hasNext()) {
                    hashSet.add(it.next().getImageURL());
                }
            }
            if (hashSet.size() <= 0) {
                return;
            }
        } else {
            if (i != 3) {
                return;
            }
            hashSet = new HashSet();
            if (pushNotificationData.getRatingV1().getImageUrl() != null) {
                hashSet.add(pushNotificationData.getRatingV1().getImageUrl());
            }
            if (pushNotificationData.getRatingV1().getIconUrl() != null) {
                hashSet.add(pushNotificationData.getRatingV1().getIconUrl());
            }
            if (hashSet.size() <= 0) {
                return;
            }
        }
        com.webengage.sdk.android.utils.m.b.b(this.c).a(hashSet);
    }

    /* JADX WARN: Removed duplicated region for block: B:146:0x054d  */
    @Override // com.webengage.sdk.android.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object d(java.lang.Object r21) {
        /*
            Method dump skipped, instruction units count: 2077
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.webengage.sdk.android.actions.database.h.d(java.lang.Object):java.lang.Object");
    }

    @Override // com.webengage.sdk.android.a
    public Object d(Map<String, Object> map) {
        return map;
    }

    @Override // com.webengage.sdk.android.a
    public void e(Object obj) {
    }
}
