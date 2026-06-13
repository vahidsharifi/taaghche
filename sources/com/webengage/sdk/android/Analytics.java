package com.webengage.sdk.android;

import android.app.Activity;
import android.content.Intent;
import com.webengage.sdk.android.utils.DataType;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Analytics {

    public static class Options implements Serializable, com.webengage.sdk.android.utils.c {
        private boolean a = false;

        public boolean equals(Object obj) {
            return (obj instanceof Options) && ((Options) obj).getHighReportingPriority() == getHighReportingPriority();
        }

        public boolean getHighReportingPriority() {
            return this.a;
        }

        public int hashCode() {
            return String.valueOf(this.a).hashCode();
        }

        public Options setHighReportingPriority(boolean z) {
            this.a = z;
            return this;
        }

        @Override // com.webengage.sdk.android.utils.c
        public Map<String, Object> toMap() {
            HashMap map = new HashMap();
            map.put("high_reporting_priority", Boolean.valueOf(this.a));
            return map;
        }

        public String toString() {
            try {
                return DataType.convert(toMap(), DataType.STRING, true).toString();
            } catch (Exception unused) {
                return null;
            }
        }
    }

    public abstract f a();

    public abstract void a(Object obj);

    public abstract a0 b();

    public abstract void b(Object obj);

    public abstract b0 c();

    public abstract WeakReference<Activity> getActivity();

    public abstract void installed(Intent intent);

    public abstract void screenNavigated(String str);

    public abstract void screenNavigated(String str, Map<String, ? extends Object> map);

    public abstract void setScreenData(Map<String, ? extends Object> map);

    public abstract void start(Activity activity);

    public abstract void stop(Activity activity);

    public abstract void track(String str);

    public abstract void track(String str, Options options);

    public abstract void track(String str, Map<String, ? extends Object> map);

    public abstract void track(String str, Map<String, ? extends Object> map, Options options);
}
