package com.yandex.metrica.impl.ob;

import android.location.Location;
import android.os.ResultReceiver;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.impl.ob.C0581nh;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class X3 {
    public final C0581nh.b a;
    public final a b;

    @Nullable
    public final ResultReceiver c;

    public static class a implements InterfaceC0382fh<a, a> {

        @Nullable
        public final String a;

        @Nullable
        public final String b;

        @Nullable
        public final String c;

        @Nullable
        public final String d;

        @Nullable
        public final Boolean e;

        @Nullable
        public final Location f;

        @Nullable
        public final Boolean g;

        @Nullable
        public final Integer h;

        @Nullable
        public final Integer i;

        @Nullable
        public final Integer j;

        @Nullable
        public final Boolean k;

        @Nullable
        public final Boolean l;

        @Nullable
        public final Map<String, String> m;

        @Nullable
        public final Integer n;

        @Nullable
        public final Boolean o;

        @Nullable
        public final Boolean p;

        @Nullable
        public final Boolean q;

        public a(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable Boolean bool, @Nullable Location location, @Nullable Boolean bool2, @Nullable Integer num, @Nullable Integer num2, @Nullable Integer num3, @Nullable Boolean bool3, @Nullable Boolean bool4, @Nullable Map<String, String> map, @Nullable Integer num4, @Nullable Boolean bool5, @Nullable Boolean bool6, @Nullable Boolean bool7) {
            this.a = str;
            this.b = str2;
            this.c = str3;
            this.d = str4;
            this.e = bool;
            this.f = location;
            this.g = bool2;
            this.h = num;
            this.i = num2;
            this.j = num3;
            this.k = bool3;
            this.l = bool4;
            this.m = map;
            this.n = num4;
            this.o = bool5;
            this.p = bool6;
            this.q = bool7;
        }

        @Override // com.yandex.metrica.impl.ob.InterfaceC0382fh
        public boolean b(@NonNull a aVar) {
            return equals(aVar);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            String str = this.a;
            if (str == null ? aVar.a != null : !str.equals(aVar.a)) {
                return false;
            }
            String str2 = this.b;
            if (str2 == null ? aVar.b != null : !str2.equals(aVar.b)) {
                return false;
            }
            String str3 = this.c;
            if (str3 == null ? aVar.c != null : !str3.equals(aVar.c)) {
                return false;
            }
            String str4 = this.d;
            if (str4 == null ? aVar.d != null : !str4.equals(aVar.d)) {
                return false;
            }
            Boolean bool = this.e;
            if (bool == null ? aVar.e != null : !bool.equals(aVar.e)) {
                return false;
            }
            Location location = this.f;
            if (location == null ? aVar.f != null : !location.equals(aVar.f)) {
                return false;
            }
            Boolean bool2 = this.g;
            if (bool2 == null ? aVar.g != null : !bool2.equals(aVar.g)) {
                return false;
            }
            Integer num = this.h;
            if (num == null ? aVar.h != null : !num.equals(aVar.h)) {
                return false;
            }
            Integer num2 = this.i;
            if (num2 == null ? aVar.i != null : !num2.equals(aVar.i)) {
                return false;
            }
            Integer num3 = this.j;
            if (num3 == null ? aVar.j != null : !num3.equals(aVar.j)) {
                return false;
            }
            Boolean bool3 = this.k;
            if (bool3 == null ? aVar.k != null : !bool3.equals(aVar.k)) {
                return false;
            }
            Boolean bool4 = this.l;
            if (bool4 == null ? aVar.l != null : !bool4.equals(aVar.l)) {
                return false;
            }
            Map<String, String> map = this.m;
            if (map == null ? aVar.m != null : !map.equals(aVar.m)) {
                return false;
            }
            Integer num4 = this.n;
            if (num4 == null ? aVar.n != null : !num4.equals(aVar.n)) {
                return false;
            }
            Boolean bool5 = this.o;
            if (bool5 == null ? aVar.o != null : !bool5.equals(aVar.o)) {
                return false;
            }
            Boolean bool6 = this.p;
            if (bool6 == null ? aVar.p != null : !bool6.equals(aVar.p)) {
                return false;
            }
            Boolean bool7 = this.q;
            return bool7 != null ? bool7.equals(aVar.q) : aVar.q == null;
        }

        public int hashCode() {
            String str = this.a;
            int iHashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.b;
            int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.c;
            int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.d;
            int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
            Boolean bool = this.e;
            int iHashCode5 = (iHashCode4 + (bool != null ? bool.hashCode() : 0)) * 31;
            Location location = this.f;
            int iHashCode6 = (iHashCode5 + (location != null ? location.hashCode() : 0)) * 31;
            Boolean bool2 = this.g;
            int iHashCode7 = (iHashCode6 + (bool2 != null ? bool2.hashCode() : 0)) * 31;
            Integer num = this.h;
            int iHashCode8 = (iHashCode7 + (num != null ? num.hashCode() : 0)) * 31;
            Integer num2 = this.i;
            int iHashCode9 = (iHashCode8 + (num2 != null ? num2.hashCode() : 0)) * 31;
            Integer num3 = this.j;
            int iHashCode10 = (iHashCode9 + (num3 != null ? num3.hashCode() : 0)) * 31;
            Boolean bool3 = this.k;
            int iHashCode11 = (iHashCode10 + (bool3 != null ? bool3.hashCode() : 0)) * 31;
            Boolean bool4 = this.l;
            int iHashCode12 = (iHashCode11 + (bool4 != null ? bool4.hashCode() : 0)) * 31;
            Map<String, String> map = this.m;
            int iHashCode13 = (iHashCode12 + (map != null ? map.hashCode() : 0)) * 31;
            Integer num4 = this.n;
            int iHashCode14 = (iHashCode13 + (num4 != null ? num4.hashCode() : 0)) * 31;
            Boolean bool5 = this.o;
            int iHashCode15 = (iHashCode14 + (bool5 != null ? bool5.hashCode() : 0)) * 31;
            Boolean bool6 = this.p;
            int iHashCode16 = (iHashCode15 + (bool6 != null ? bool6.hashCode() : 0)) * 31;
            Boolean bool7 = this.q;
            return iHashCode16 + (bool7 != null ? bool7.hashCode() : 0);
        }

        @Override // com.yandex.metrica.impl.ob.InterfaceC0382fh
        @NonNull
        public a a(@NonNull a aVar) {
            String str = this.a;
            String str2 = aVar.a;
            if (str == null) {
                str = str2;
            }
            String str3 = this.b;
            String str4 = aVar.b;
            if (str3 == null) {
                str3 = str4;
            }
            String str5 = this.c;
            String str6 = aVar.c;
            if (str5 == null) {
                str5 = str6;
            }
            String str7 = this.d;
            String str8 = aVar.d;
            if (str7 == null) {
                str7 = str8;
            }
            Boolean bool = this.e;
            Boolean bool2 = aVar.e;
            if (bool == null) {
                bool = bool2;
            }
            Location location = this.f;
            Location location2 = aVar.f;
            if (location == null) {
                location = location2;
            }
            Boolean bool3 = this.g;
            Boolean bool4 = aVar.g;
            if (bool3 == null) {
                bool3 = bool4;
            }
            Integer num = this.h;
            Integer num2 = aVar.h;
            if (num == null) {
                num = num2;
            }
            Integer num3 = this.i;
            Integer num4 = aVar.i;
            if (num3 == null) {
                num3 = num4;
            }
            Integer num5 = this.j;
            Integer num6 = aVar.j;
            if (num5 == null) {
                num5 = num6;
            }
            Boolean bool5 = this.k;
            Boolean bool6 = aVar.k;
            if (bool5 == null) {
                bool5 = bool6;
            }
            Boolean bool7 = this.l;
            Boolean bool8 = aVar.l;
            if (bool7 == null) {
                bool7 = bool8;
            }
            Map<String, String> map = this.m;
            Map<String, String> map2 = aVar.m;
            if (map == null) {
                map = map2;
            }
            Integer num7 = this.n;
            Map<String, String> map3 = map;
            Integer num8 = aVar.n;
            if (num7 == null) {
                num7 = num8;
            }
            Boolean bool9 = this.o;
            Integer num9 = num7;
            Boolean bool10 = bool9 == null ? aVar.o : bool9;
            Boolean bool11 = this.p;
            Boolean bool12 = bool11 == null ? aVar.p : bool11;
            Boolean bool13 = this.q;
            return new a(str, str3, str5, str7, bool, location, bool3, num, num3, num5, bool5, bool7, map3, num9, bool10, bool12, bool13 == null ? aVar.q : bool13);
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /* JADX WARN: Removed duplicated region for block: B:10:0x005b  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public a(@androidx.annotation.NonNull com.yandex.metrica.CounterConfiguration r22, @androidx.annotation.Nullable java.util.Map<java.lang.String, java.lang.String> r23) {
            /*
                r21 = this;
                r1 = r22
                android.content.ContentValues r0 = r1.a
                java.lang.String r2 = "CFG_DEVICE_SIZE_TYPE"
                java.lang.String r4 = r0.getAsString(r2)
                android.content.ContentValues r0 = r1.a
                java.lang.String r2 = "CFG_APP_VERSION"
                java.lang.String r5 = r0.getAsString(r2)
                android.content.ContentValues r0 = r1.a
                java.lang.String r2 = "CFG_APP_VERSION_CODE"
                java.lang.String r6 = r0.getAsString(r2)
                java.lang.String r7 = r22.a()
                android.content.ContentValues r0 = r1.a
                java.lang.String r2 = "CFG_LOCATION_TRACKING"
                java.lang.Boolean r8 = r0.getAsBoolean(r2)
                android.content.ContentValues r0 = r1.a
                java.lang.String r2 = "CFG_MANUAL_LOCATION"
                boolean r0 = r0.containsKey(r2)
                r3 = 0
                if (r0 == 0) goto L5b
                android.content.ContentValues r0 = r1.a
                byte[] r0 = r0.getAsByteArray(r2)
                int r2 = com.yandex.metrica.impl.ob.C0403gd.q
                if (r0 == 0) goto L5b
                android.os.Parcel r2 = android.os.Parcel.obtain()
                int r9 = r0.length     // Catch: java.lang.Throwable -> L58
                r10 = 0
                r2.unmarshall(r0, r10, r9)     // Catch: java.lang.Throwable -> L58
                r2.setDataPosition(r10)     // Catch: java.lang.Throwable -> L58
                java.lang.Class<android.location.Location> r0 = android.location.Location.class
                java.lang.ClassLoader r0 = r0.getClassLoader()     // Catch: java.lang.Throwable -> L58
                java.lang.Object r0 = r2.readValue(r0)     // Catch: java.lang.Throwable -> L58
                android.location.Location r0 = (android.location.Location) r0     // Catch: java.lang.Throwable -> L58
                r2.recycle()
                r9 = r0
                goto L5c
            L58:
                r2.recycle()
            L5b:
                r9 = r3
            L5c:
                android.content.ContentValues r0 = r1.a
                java.lang.String r2 = "CFG_IS_FIRST_ACTIVATION_AS_UPDATE"
                java.lang.Boolean r10 = r0.getAsBoolean(r2)
                android.content.ContentValues r0 = r1.a
                java.lang.String r2 = "CFG_SESSION_TIMEOUT"
                java.lang.Integer r11 = r0.getAsInteger(r2)
                android.content.ContentValues r0 = r1.a
                java.lang.String r2 = "CFG_MAX_REPORTS_COUNT"
                java.lang.Integer r12 = r0.getAsInteger(r2)
                android.content.ContentValues r0 = r1.a
                java.lang.String r2 = "CFG_DISPATCH_PERIOD"
                java.lang.Integer r13 = r0.getAsInteger(r2)
                android.content.ContentValues r0 = r1.a
                java.lang.String r2 = "CFG_IS_LOG_ENABLED"
                java.lang.Boolean r14 = r0.getAsBoolean(r2)
                android.content.ContentValues r0 = r1.a
                java.lang.String r2 = "CFG_STATISTICS_SENDING"
                java.lang.Boolean r15 = r0.getAsBoolean(r2)
                android.content.ContentValues r0 = r1.a
                java.lang.String r2 = "MAX_REPORTS_IN_DB_COUNT"
                java.lang.Integer r17 = r0.getAsInteger(r2)
                android.content.ContentValues r0 = r1.a
                java.lang.String r2 = "CFG_NATIVE_CRASHES_ENABLED"
                java.lang.Boolean r18 = r0.getAsBoolean(r2)
                android.content.ContentValues r0 = r1.a
                java.lang.String r2 = "CFG_LOCATION_ALLOWED_BY_BRIDGE"
                java.lang.Boolean r19 = r0.getAsBoolean(r2)
                monitor-enter(r22)
                android.content.ContentValues r0 = r1.a     // Catch: java.lang.Throwable -> Lb6
                java.lang.String r2 = "CFG_REVENUE_AUTO_TRACKING_ENABLED"
                java.lang.Boolean r20 = r0.getAsBoolean(r2)     // Catch: java.lang.Throwable -> Lb6
                monitor-exit(r22)
                r3 = r21
                r16 = r23
                r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
                return
            Lb6:
                r0 = move-exception
                monitor-exit(r22)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.yandex.metrica.impl.ob.X3.a.<init>(com.yandex.metrica.CounterConfiguration, java.util.Map):void");
        }

        public a() {
            this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
        }
    }

    public X3(@NonNull T3 t3) {
        this(new C0581nh.b(t3), new a(t3.b(), t3.a().a()), t3.a().c());
    }

    public X3(@NonNull C0581nh.b bVar, @NonNull a aVar, @Nullable ResultReceiver resultReceiver) {
        this.a = bVar;
        this.b = aVar;
        this.c = resultReceiver;
    }
}
