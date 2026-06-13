package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.os.EnvironmentCompat;
import com.yandex.metrica.impl.ob.E;
import defpackage.p12;

/* JADX INFO: loaded from: classes2.dex */
public class Zc {

    @NonNull
    public final Xc a;

    @NonNull
    public final C0527ld b;

    public enum a {
        UNKNOWN(EnvironmentCompat.MEDIA_UNKNOWN),
        FOREGROUND("fg"),
        BACKGROUND("bg"),
        VISIBLE("visible");

        private final String a;

        a(String str) {
            this.a = str;
        }

        @NonNull
        public String a() {
            return this.a;
        }

        @Override // java.lang.Enum
        @NonNull
        public String toString() {
            return this.a;
        }

        @NonNull
        public static a a(@Nullable String str) {
            a aVar = UNKNOWN;
            a[] aVarArrValues = values();
            for (int i = 0; i < 4; i++) {
                a aVar2 = aVarArrValues[i];
                if (aVar2.a.equals(str)) {
                    aVar = aVar2;
                }
            }
            return aVar;
        }

        @NonNull
        public static a a(@Nullable E.a aVar) {
            a aVar2 = UNKNOWN;
            if (aVar == null) {
                return aVar2;
            }
            int iOrdinal = aVar.ordinal();
            if (iOrdinal != 1) {
                return iOrdinal != 2 ? aVar2 : VISIBLE;
            }
            return BACKGROUND;
        }
    }

    public Zc(@NonNull Xc xc, @NonNull C0527ld c0527ld) {
        this.a = xc;
        this.b = c0527ld;
    }

    public String toString() {
        StringBuilder sbA = p12.a("LocationCollectionConfig{arguments=");
        sbA.append(this.a);
        sbA.append(", preconditions=");
        sbA.append(this.b);
        sbA.append('}');
        return sbA.toString();
    }
}
