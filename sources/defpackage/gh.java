package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class gh {
    private final int id;
    private final String imageUrl;
    private final String name;

    public gh(int i, String str, String str2) {
        kb.f(str, "name");
        kb.f(str2, "imageUrl");
        this.id = i;
        this.name = str;
        this.imageUrl = str2;
    }

    public static /* synthetic */ gh copy$default(gh ghVar, int i, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = ghVar.id;
        }
        if ((i2 & 2) != 0) {
            str = ghVar.name;
        }
        if ((i2 & 4) != 0) {
            str2 = ghVar.imageUrl;
        }
        return ghVar.copy(i, str, str2);
    }

    public final int component1() {
        return this.id;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.imageUrl;
    }

    public final gh copy(int i, String str, String str2) {
        kb.f(str, "name");
        kb.f(str2, "imageUrl");
        return new gh(i, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gh)) {
            return false;
        }
        gh ghVar = (gh) obj;
        return this.id == ghVar.id && kb.a(this.name, ghVar.name) && kb.a(this.imageUrl, ghVar.imageUrl);
    }

    public final int getId() {
        return this.id;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return this.imageUrl.hashCode() + i0.a(this.name, this.id * 31, 31);
    }

    public String toString() {
        StringBuilder sbA = p12.a("Avatar(id=");
        sbA.append(this.id);
        sbA.append(", name=");
        sbA.append(this.name);
        sbA.append(", imageUrl=");
        return b7.a(sbA, this.imageUrl, ')');
    }
}
