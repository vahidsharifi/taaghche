package com.yandex.metrica.impl.ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.impl.ob.C0407gh;
import com.yandex.metrica.impl.ob.C0481jh;
import com.yandex.metrica.impl.ob.X3;
import defpackage.p12;
import defpackage.s31;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class X4 extends C0481jh {

    @Nullable
    private List<String> o;

    @NonNull
    private String p;
    private Boolean q;

    @NonNull
    public String C() {
        return this.p;
    }

    @Nullable
    public List<String> D() {
        return this.o;
    }

    @Nullable
    public Boolean E() {
        return this.q;
    }

    public void a(@Nullable List<String> list) {
        this.o = list;
    }

    public void h(@NonNull String str) {
        this.p = str;
    }

    @Override // com.yandex.metrica.impl.ob.C0481jh
    public String toString() {
        StringBuilder sbA = p12.a("DiagnosticRequestConfig{mDiagnosticHosts=");
        sbA.append(this.o);
        sbA.append(", mApiKey='");
        s31.b(sbA, this.p, '\'', ", statisticsSending=");
        sbA.append(this.q);
        sbA.append('}');
        return sbA.toString();
    }

    public void a(Boolean bool) {
        this.q = bool;
    }

    public static final class a extends C0407gh.a<X3.a, a> {

        @NonNull
        public final String d;
        public final boolean e;

        public a(@Nullable String str, @Nullable String str2, @Nullable String str3, @NonNull String str4, @Nullable Boolean bool) {
            super(str, str2, str3);
            this.d = str4;
            this.e = ((Boolean) Bm.a(bool, Boolean.TRUE)).booleanValue();
        }

        @Override // com.yandex.metrica.impl.ob.InterfaceC0382fh
        @NonNull
        public Object a(@NonNull Object obj) {
            X3.a aVar = (X3.a) obj;
            String str = aVar.a;
            String str2 = this.a;
            if (str != null) {
                str2 = str;
            }
            String str3 = aVar.b;
            String str4 = this.b;
            if (str3 != null) {
                str4 = str3;
            }
            String str5 = aVar.c;
            String str6 = this.c;
            if (str5 != null) {
                str6 = str5;
            }
            String str7 = aVar.d;
            String str8 = this.d;
            if (str7 != null) {
                str8 = str7;
            }
            Boolean bool = aVar.l;
            return new a(str2, str4, str6, str8, bool == null ? Boolean.valueOf(this.e) : bool);
        }

        @Override // com.yandex.metrica.impl.ob.InterfaceC0382fh
        public boolean b(@NonNull Object obj) {
            String str;
            String str2;
            String str3;
            X3.a aVar = (X3.a) obj;
            String str4 = aVar.a;
            return (str4 == null || str4.equals(this.a)) && ((str = aVar.b) == null || str.equals(this.b)) && (((str2 = aVar.c) == null || str2.equals(this.c)) && ((str3 = aVar.d) == null || str3.equals(this.d)));
        }

        public a(@NonNull X3.a aVar) {
            this(aVar.a, aVar.b, aVar.c, aVar.d, aVar.l);
        }
    }

    public static class b extends C0481jh.a<X4, a> {
        public b(@NonNull Context context, @NonNull String str) {
            super(context, str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.yandex.metrica.impl.ob.C0407gh.d
        @NonNull
        public C0407gh a(@NonNull Object obj) {
            C0407gh.c cVar = (C0407gh.c) obj;
            X4 x4A = a(cVar);
            x4A.a(cVar.a.l());
            x4A.h(((a) cVar.b).d);
            x4A.a(Boolean.valueOf(((a) cVar.b).e));
            return x4A;
        }

        @Override // com.yandex.metrica.impl.ob.C0407gh.b
        @NonNull
        public C0407gh a() {
            return new X4();
        }
    }
}
