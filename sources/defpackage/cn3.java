package defpackage;

import com.google.firebase.analytics.FirebaseAnalytics;

/* JADX INFO: loaded from: classes3.dex */
public final class cn3 {

    @j83("accountId")
    private final Integer accountId;

    @j83(FirebaseAnalytics.Param.CURRENCY)
    private final Integer currency;

    @j83("date")
    private final String date;

    @j83("giftToken")
    private final String giftToken;

    @j83("id")
    private final Integer id;

    @j83("offPercent")
    private final Integer offPercent;

    @j83("paymentMethod")
    private final String paymentMethod;

    @j83("price")
    private final double price;

    @j83("refNumber")
    private final String refNumber;

    @j83("status")
    private final Integer status;

    @j83("title")
    private final String title;

    @j83("book")
    private final en3 transactionBook;

    @j83("type")
    private final Integer type;

    public cn3(Integer num, en3 en3Var, String str, Integer num2, String str2, Integer num3, Integer num4, String str3, double d, String str4, Integer num5, String str5, Integer num6) {
        this.accountId = num;
        this.transactionBook = en3Var;
        this.giftToken = str;
        this.currency = num2;
        this.date = str2;
        this.id = num3;
        this.offPercent = num4;
        this.paymentMethod = str3;
        this.price = d;
        this.refNumber = str4;
        this.status = num5;
        this.title = str5;
        this.type = num6;
    }

    public final Integer component1() {
        return this.accountId;
    }

    public final String component10() {
        return this.refNumber;
    }

    public final Integer component11() {
        return this.status;
    }

    public final String component12() {
        return this.title;
    }

    public final Integer component13() {
        return this.type;
    }

    public final en3 component2() {
        return this.transactionBook;
    }

    public final String component3() {
        return this.giftToken;
    }

    public final Integer component4() {
        return this.currency;
    }

    public final String component5() {
        return this.date;
    }

    public final Integer component6() {
        return this.id;
    }

    public final Integer component7() {
        return this.offPercent;
    }

    public final String component8() {
        return this.paymentMethod;
    }

    public final double component9() {
        return this.price;
    }

    public final cn3 copy(Integer num, en3 en3Var, String str, Integer num2, String str2, Integer num3, Integer num4, String str3, double d, String str4, Integer num5, String str5, Integer num6) {
        return new cn3(num, en3Var, str, num2, str2, num3, num4, str3, d, str4, num5, str5, num6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cn3)) {
            return false;
        }
        cn3 cn3Var = (cn3) obj;
        return kb.a(this.accountId, cn3Var.accountId) && kb.a(this.transactionBook, cn3Var.transactionBook) && kb.a(this.giftToken, cn3Var.giftToken) && kb.a(this.currency, cn3Var.currency) && kb.a(this.date, cn3Var.date) && kb.a(this.id, cn3Var.id) && kb.a(this.offPercent, cn3Var.offPercent) && kb.a(this.paymentMethod, cn3Var.paymentMethod) && kb.a(Double.valueOf(this.price), Double.valueOf(cn3Var.price)) && kb.a(this.refNumber, cn3Var.refNumber) && kb.a(this.status, cn3Var.status) && kb.a(this.title, cn3Var.title) && kb.a(this.type, cn3Var.type);
    }

    public final Integer getAccountId() {
        return this.accountId;
    }

    public final Integer getCurrency() {
        return this.currency;
    }

    public final String getDate() {
        return this.date;
    }

    public final String getGiftToken() {
        return this.giftToken;
    }

    public final Integer getId() {
        return this.id;
    }

    public final Integer getOffPercent() {
        return this.offPercent;
    }

    public final String getPaymentMethod() {
        return this.paymentMethod;
    }

    public final double getPrice() {
        return this.price;
    }

    public final String getRefNumber() {
        return this.refNumber;
    }

    public final Integer getStatus() {
        return this.status;
    }

    public final String getTitle() {
        return this.title;
    }

    public final en3 getTransactionBook() {
        return this.transactionBook;
    }

    public final Integer getType() {
        return this.type;
    }

    public int hashCode() {
        Integer num = this.accountId;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        en3 en3Var = this.transactionBook;
        int iHashCode2 = (iHashCode + (en3Var == null ? 0 : en3Var.hashCode())) * 31;
        String str = this.giftToken;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num2 = this.currency;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str2 = this.date;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num3 = this.id;
        int iHashCode6 = (iHashCode5 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.offPercent;
        int iHashCode7 = (iHashCode6 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str3 = this.paymentMethod;
        int iHashCode8 = (iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        long jDoubleToLongBits = Double.doubleToLongBits(this.price);
        int i = (iHashCode8 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)))) * 31;
        String str4 = this.refNumber;
        int iHashCode9 = (i + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num5 = this.status;
        int iHashCode10 = (iHashCode9 + (num5 == null ? 0 : num5.hashCode())) * 31;
        String str5 = this.title;
        int iHashCode11 = (iHashCode10 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num6 = this.type;
        return iHashCode11 + (num6 != null ? num6.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sbA = p12.a("Transaction(accountId=");
        sbA.append(this.accountId);
        sbA.append(", transactionBook=");
        sbA.append(this.transactionBook);
        sbA.append(", giftToken=");
        sbA.append(this.giftToken);
        sbA.append(", currency=");
        sbA.append(this.currency);
        sbA.append(", date=");
        sbA.append(this.date);
        sbA.append(", id=");
        sbA.append(this.id);
        sbA.append(", offPercent=");
        sbA.append(this.offPercent);
        sbA.append(", paymentMethod=");
        sbA.append(this.paymentMethod);
        sbA.append(", price=");
        sbA.append(this.price);
        sbA.append(", refNumber=");
        sbA.append(this.refNumber);
        sbA.append(", status=");
        sbA.append(this.status);
        sbA.append(", title=");
        sbA.append(this.title);
        sbA.append(", type=");
        sbA.append(this.type);
        sbA.append(')');
        return sbA.toString();
    }

    public /* synthetic */ cn3(Integer num, en3 en3Var, String str, Integer num2, String str2, Integer num3, Integer num4, String str3, double d, String str4, Integer num5, String str5, Integer num6, int i, ah0 ah0Var) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : en3Var, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : num2, (i & 16) != 0 ? null : str2, (i & 32) != 0 ? null : num3, (i & 64) != 0 ? null : num4, (i & 128) != 0 ? null : str3, d, (i & 512) != 0 ? null : str4, (i & 1024) != 0 ? null : num5, (i & 2048) != 0 ? null : str5, (i & 4096) != 0 ? null : num6);
    }
}
