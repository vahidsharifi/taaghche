package com.yandex.metrica.impl.ob;

import android.content.pm.FeatureInfo;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.firebase.crashlytics.internal.settings.SettingsJsonConstants;
import com.yandex.metrica.impl.ob.AbstractC0275bc;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.u5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0743u5 extends AbstractC0693s5 {

    @NonNull
    private final Zn b;

    public C0743u5(C0369f4 c0369f4) {
        this(c0369f4, new Zn());
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0569n5
    public boolean a(@NonNull C0489k0 c0489k0) {
        C0369f4 c0369f4A = a();
        if (c0369f4A.w().k() && c0369f4A.B()) {
            J9 j9F = c0369f4A.f();
            String strG = a().f().g();
            HashSet hashSet = null;
            if (!TextUtils.isEmpty(strG)) {
                try {
                    HashSet hashSet2 = new HashSet();
                    JSONArray jSONArray = new JSONArray(strG);
                    for (int i = 0; i < jSONArray.length(); i++) {
                        hashSet2.add(new C0301cc(jSONArray.getJSONObject(i)));
                    }
                    hashSet = hashSet2;
                } catch (Throwable unused) {
                }
            }
            try {
                ArrayList<C0301cc> arrayListB = b();
                if (C0439i.a(hashSet, arrayListB)) {
                    c0369f4A.x();
                } else {
                    JSONArray jSONArray2 = new JSONArray();
                    Iterator<C0301cc> it = arrayListB.iterator();
                    while (it.hasNext()) {
                        jSONArray2.put(it.next().a());
                    }
                    c0369f4A.r().c(C0489k0.a(c0489k0, new JSONObject().put(SettingsJsonConstants.FEATURES_KEY, jSONArray2).toString()));
                    j9F.h(jSONArray2.toString());
                }
            } catch (Throwable unused2) {
            }
        }
        return false;
    }

    @Nullable
    @VisibleForTesting
    public ArrayList<C0301cc> b() {
        FeatureInfo[] featureInfoArr;
        try {
            C0369f4 c0369f4A = a();
            PackageInfo packageInfoB = this.b.b(c0369f4A.g(), c0369f4A.g().getPackageName(), 16384);
            ArrayList<C0301cc> arrayList = new ArrayList<>();
            AbstractC0275bc aVar = U2.a(24) ? new AbstractC0275bc.a() : new AbstractC0275bc.b();
            if (packageInfoB != null && (featureInfoArr = packageInfoB.reqFeatures) != null) {
                for (FeatureInfo featureInfo : featureInfoArr) {
                    arrayList.add(aVar.a(featureInfo));
                }
            }
            return arrayList;
        } catch (Throwable unused) {
            return null;
        }
    }

    @VisibleForTesting
    public C0743u5(C0369f4 c0369f4, @NonNull Zn zn) {
        super(c0369f4);
        this.b = zn;
    }
}
