package com.yandex.metrica.plugins;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.impl.ob.U2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class PluginErrorDetails {

    @Nullable
    public final String a;

    @Nullable
    public final String b;

    @NonNull
    public final List<StackTraceItem> c;

    @Nullable
    public final String d;

    @Nullable
    public final String e;

    @NonNull
    public final Map<String, String> f;

    public static class Builder {

        @Nullable
        public String a;

        @Nullable
        public String b;

        @Nullable
        public List<StackTraceItem> c;

        @Nullable
        public String d;

        @Nullable
        public String e;

        @Nullable
        public Map<String, String> f;

        @NonNull
        public PluginErrorDetails build() {
            String str = this.a;
            String str2 = this.b;
            List<StackTraceItem> list = this.c;
            List<StackTraceItem> arrayList = new ArrayList<>();
            if (list != null) {
                arrayList = list;
            }
            String str3 = this.d;
            String str4 = this.e;
            Map<String, String> map = this.f;
            Map<String, String> map2 = new HashMap<>();
            if (map != null) {
                map2 = map;
            }
            return new PluginErrorDetails(str, str2, arrayList, str3, str4, map2, null);
        }

        @NonNull
        public Builder withExceptionClass(@Nullable String str) {
            this.a = str;
            return this;
        }

        @NonNull
        public Builder withMessage(@Nullable String str) {
            this.b = str;
            return this;
        }

        @NonNull
        public Builder withPlatform(@Nullable String str) {
            this.d = str;
            return this;
        }

        @NonNull
        public Builder withPluginEnvironment(@Nullable Map<String, String> map) {
            this.f = map;
            return this;
        }

        @NonNull
        public Builder withStacktrace(@Nullable List<StackTraceItem> list) {
            this.c = list;
            return this;
        }

        @NonNull
        public Builder withVirtualMachineVersion(@Nullable String str) {
            this.e = str;
            return this;
        }
    }

    public static final class Platform {
        public static final String CORDOVA = "cordova";
        public static final String FLUTTER = "flutter";
        public static final String NATIVE = "native";
        public static final String REACT_NATIVE = "react_native";
        public static final String UNITY = "unity";
        public static final String XAMARIN = "xamarin";
    }

    public PluginErrorDetails(String str, String str2, List list, String str3, String str4, Map map, a aVar) {
        this.a = str;
        this.b = str2;
        this.c = new ArrayList(list);
        this.d = str3;
        this.e = str4;
        this.f = U2.a(U2.a(map));
    }

    @Nullable
    public String getExceptionClass() {
        return this.a;
    }

    @Nullable
    public String getMessage() {
        return this.b;
    }

    @Nullable
    public String getPlatform() {
        return this.d;
    }

    @NonNull
    public Map<String, String> getPluginEnvironment() {
        return this.f;
    }

    @NonNull
    public List<StackTraceItem> getStacktrace() {
        return this.c;
    }

    @Nullable
    public String getVirtualMachineVersion() {
        return this.e;
    }
}
