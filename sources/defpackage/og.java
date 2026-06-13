package defpackage;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class og extends o5 {
    public final Integer a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final String k;
    public final String l;

    public og(Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
        this.a = num;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = str6;
        this.h = str7;
        this.i = str8;
        this.j = str9;
        this.k = str10;
        this.l = str11;
    }

    @Override // defpackage.o5
    @Nullable
    public final String a() {
        return this.l;
    }

    @Override // defpackage.o5
    @Nullable
    public final String b() {
        return this.j;
    }

    @Override // defpackage.o5
    @Nullable
    public final String c() {
        return this.d;
    }

    @Override // defpackage.o5
    @Nullable
    public final String d() {
        return this.h;
    }

    @Override // defpackage.o5
    @Nullable
    public final String e() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof o5)) {
            return false;
        }
        o5 o5Var = (o5) obj;
        Integer num = this.a;
        if (num != null ? num.equals(o5Var.l()) : o5Var.l() == null) {
            String str = this.b;
            if (str != null ? str.equals(o5Var.i()) : o5Var.i() == null) {
                String str2 = this.c;
                if (str2 != null ? str2.equals(o5Var.e()) : o5Var.e() == null) {
                    String str3 = this.d;
                    if (str3 != null ? str3.equals(o5Var.c()) : o5Var.c() == null) {
                        String str4 = this.e;
                        if (str4 != null ? str4.equals(o5Var.k()) : o5Var.k() == null) {
                            String str5 = this.f;
                            if (str5 != null ? str5.equals(o5Var.j()) : o5Var.j() == null) {
                                String str6 = this.g;
                                if (str6 != null ? str6.equals(o5Var.g()) : o5Var.g() == null) {
                                    String str7 = this.h;
                                    if (str7 != null ? str7.equals(o5Var.d()) : o5Var.d() == null) {
                                        String str8 = this.i;
                                        if (str8 != null ? str8.equals(o5Var.f()) : o5Var.f() == null) {
                                            String str9 = this.j;
                                            if (str9 != null ? str9.equals(o5Var.b()) : o5Var.b() == null) {
                                                String str10 = this.k;
                                                if (str10 != null ? str10.equals(o5Var.h()) : o5Var.h() == null) {
                                                    String str11 = this.l;
                                                    if (str11 == null) {
                                                        if (o5Var.a() == null) {
                                                            return true;
                                                        }
                                                    } else if (str11.equals(o5Var.a())) {
                                                        return true;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // defpackage.o5
    @Nullable
    public final String f() {
        return this.i;
    }

    @Override // defpackage.o5
    @Nullable
    public final String g() {
        return this.g;
    }

    @Override // defpackage.o5
    @Nullable
    public final String h() {
        return this.k;
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = ((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003;
        String str = this.b;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.d;
        int iHashCode4 = (iHashCode3 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        String str4 = this.e;
        int iHashCode5 = (iHashCode4 ^ (str4 == null ? 0 : str4.hashCode())) * 1000003;
        String str5 = this.f;
        int iHashCode6 = (iHashCode5 ^ (str5 == null ? 0 : str5.hashCode())) * 1000003;
        String str6 = this.g;
        int iHashCode7 = (iHashCode6 ^ (str6 == null ? 0 : str6.hashCode())) * 1000003;
        String str7 = this.h;
        int iHashCode8 = (iHashCode7 ^ (str7 == null ? 0 : str7.hashCode())) * 1000003;
        String str8 = this.i;
        int iHashCode9 = (iHashCode8 ^ (str8 == null ? 0 : str8.hashCode())) * 1000003;
        String str9 = this.j;
        int iHashCode10 = (iHashCode9 ^ (str9 == null ? 0 : str9.hashCode())) * 1000003;
        String str10 = this.k;
        int iHashCode11 = (iHashCode10 ^ (str10 == null ? 0 : str10.hashCode())) * 1000003;
        String str11 = this.l;
        return iHashCode11 ^ (str11 != null ? str11.hashCode() : 0);
    }

    @Override // defpackage.o5
    @Nullable
    public final String i() {
        return this.b;
    }

    @Override // defpackage.o5
    @Nullable
    public final String j() {
        return this.f;
    }

    @Override // defpackage.o5
    @Nullable
    public final String k() {
        return this.e;
    }

    @Override // defpackage.o5
    @Nullable
    public final Integer l() {
        return this.a;
    }

    public final String toString() {
        StringBuilder sbA = p12.a("AndroidClientInfo{sdkVersion=");
        sbA.append(this.a);
        sbA.append(", model=");
        sbA.append(this.b);
        sbA.append(", hardware=");
        sbA.append(this.c);
        sbA.append(", device=");
        sbA.append(this.d);
        sbA.append(", product=");
        sbA.append(this.e);
        sbA.append(", osBuild=");
        sbA.append(this.f);
        sbA.append(", manufacturer=");
        sbA.append(this.g);
        sbA.append(", fingerprint=");
        sbA.append(this.h);
        sbA.append(", locale=");
        sbA.append(this.i);
        sbA.append(", country=");
        sbA.append(this.j);
        sbA.append(", mccMnc=");
        sbA.append(this.k);
        sbA.append(", applicationBuild=");
        return h0.a(sbA, this.l, "}");
    }
}
