package com.yandex.metrica.impl.ob;

import android.annotation.TargetApi;
import android.content.pm.FeatureInfo;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.bc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0275bc {

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.bc$a */
    public static class a extends AbstractC0275bc {
        @Override // com.yandex.metrica.impl.ob.AbstractC0275bc
        @TargetApi(24)
        public C0301cc b(@NonNull FeatureInfo featureInfo) {
            return new C0301cc(featureInfo.name, featureInfo.version, c(featureInfo));
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.bc$b */
    public static class b extends AbstractC0275bc {
        @Override // com.yandex.metrica.impl.ob.AbstractC0275bc
        public C0301cc b(@NonNull FeatureInfo featureInfo) {
            return new C0301cc(featureInfo.name, -1, c(featureInfo));
        }
    }

    public C0301cc a(@NonNull FeatureInfo featureInfo) {
        if (featureInfo.name != null) {
            return b(featureInfo);
        }
        int i = featureInfo.reqGlEsVersion;
        return i == 0 ? b(featureInfo) : new C0301cc("openGlFeature", i, c(featureInfo));
    }

    public abstract C0301cc b(FeatureInfo featureInfo);

    public boolean c(FeatureInfo featureInfo) {
        return (featureInfo.flags & 1) != 0;
    }
}
