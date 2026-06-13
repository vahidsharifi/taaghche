package com.webengage.sdk.android;

import android.content.Intent;
import android.location.Location;
import com.webengage.sdk.android.s;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class p {
    public abstract Location a();

    public abstract List<s.a> a(Intent intent);

    public abstract void a(double d, double d2, float f, String str, WebEngageConfig webEngageConfig);

    public abstract void a(long j, long j2, float f, int i);

    public abstract void a(List<String> list);

    public abstract Location b(Intent intent);

    public abstract void b();
}
