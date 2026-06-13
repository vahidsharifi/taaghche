package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class dl1 {
    private final String code;
    private final String description;
    private final String imageUrl;
    private final String link;
    private final String message;
    private final String shareText;
    private final int status;
    private final String title;

    public dl1(String str, String str2, String str3, String str4, String str5, String str6, int i, String str7) {
        kb.f(str, "code");
        kb.f(str2, "title");
        kb.f(str3, "description");
        kb.f(str4, "imageUrl");
        kb.f(str5, zn.COL_LINK);
        kb.f(str6, "shareText");
        kb.f(str7, "message");
        this.code = str;
        this.title = str2;
        this.description = str3;
        this.imageUrl = str4;
        this.link = str5;
        this.shareText = str6;
        this.status = i;
        this.message = str7;
    }

    public final String component1() {
        return this.code;
    }

    public final String component2() {
        return this.title;
    }

    public final String component3() {
        return this.description;
    }

    public final String component4() {
        return this.imageUrl;
    }

    public final String component5() {
        return this.link;
    }

    public final String component6() {
        return this.shareText;
    }

    public final int component7() {
        return this.status;
    }

    public final String component8() {
        return this.message;
    }

    public final dl1 copy(String str, String str2, String str3, String str4, String str5, String str6, int i, String str7) {
        kb.f(str, "code");
        kb.f(str2, "title");
        kb.f(str3, "description");
        kb.f(str4, "imageUrl");
        kb.f(str5, zn.COL_LINK);
        kb.f(str6, "shareText");
        kb.f(str7, "message");
        return new dl1(str, str2, str3, str4, str5, str6, i, str7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dl1)) {
            return false;
        }
        dl1 dl1Var = (dl1) obj;
        return kb.a(this.code, dl1Var.code) && kb.a(this.title, dl1Var.title) && kb.a(this.description, dl1Var.description) && kb.a(this.imageUrl, dl1Var.imageUrl) && kb.a(this.link, dl1Var.link) && kb.a(this.shareText, dl1Var.shareText) && this.status == dl1Var.status && kb.a(this.message, dl1Var.message);
    }

    public final String getCode() {
        return this.code;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getLink() {
        return this.link;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getShareText() {
        return this.shareText;
    }

    public final int getStatus() {
        return this.status;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return this.message.hashCode() + ((i0.a(this.shareText, i0.a(this.link, i0.a(this.imageUrl, i0.a(this.description, i0.a(this.title, this.code.hashCode() * 31, 31), 31), 31), 31), 31) + this.status) * 31);
    }

    public String toString() {
        StringBuilder sbA = p12.a("InvitationLinkResponse(code=");
        sbA.append(this.code);
        sbA.append(", title=");
        sbA.append(this.title);
        sbA.append(", description=");
        sbA.append(this.description);
        sbA.append(", imageUrl=");
        sbA.append(this.imageUrl);
        sbA.append(", link=");
        sbA.append(this.link);
        sbA.append(", shareText=");
        sbA.append(this.shareText);
        sbA.append(", status=");
        sbA.append(this.status);
        sbA.append(", message=");
        return b7.a(sbA, this.message, ')');
    }
}
