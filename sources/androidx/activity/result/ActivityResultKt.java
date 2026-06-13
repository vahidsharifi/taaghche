package androidx.activity.result;

import android.content.Intent;
import defpackage.kb;

/* JADX INFO: loaded from: classes.dex */
public final class ActivityResultKt {
    public static final int component1(ActivityResult activityResult) {
        kb.f(activityResult, "<this>");
        return activityResult.getResultCode();
    }

    public static final Intent component2(ActivityResult activityResult) {
        kb.f(activityResult, "<this>");
        return activityResult.getData();
    }
}
