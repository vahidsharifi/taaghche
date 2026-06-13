package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class jm {
    private final String ISBN;
    private final int PhysicalPrice;
    private final int PublisherID;
    private final List<bg> authors;
    private final int beforeOffPrice;
    private final List<tx> categories;
    private final String coverUri;
    private final String description;
    private final List<dy0> files;
    private final String htmlDescription;
    private final int id;
    private final boolean isRtl;
    private final List<cp1> labels;
    private final int numberOfPages;
    private final int price;
    private final String publishDate;
    private final String publisher;
    private final List<qo2> rates;
    private final double rating;
    private final String shareUri;
    private final boolean showOverlay;
    private final boolean subscriptionAvailable;
    private final String title;
    private final String type;

    /* JADX WARN: Multi-variable type inference failed */
    public jm(List<? extends qo2> list, List<? extends bg> list2, List<dy0> list3, List<cp1> list4, List<tx> list5, int i, String str, String str2, int i2, int i3, int i4, double d, int i5, boolean z, String str3, String str4, int i6, boolean z2, String str5, String str6, boolean z3, String str7, String str8, String str9) {
        kb.f(list, jp.COL_RATES);
        kb.f(list2, jp.COL_AUTHORS);
        kb.f(list3, jp.COL_FILES);
        kb.f(list4, jp.COL_LABELS);
        kb.f(list5, jp.COL_CATEGORIES);
        kb.f(str, "title");
        kb.f(str2, "description");
        kb.f(str3, "type");
        kb.f(str4, jp.COL_ISBN);
        kb.f(str5, jp.COL_PUBLISH_DATE);
        kb.f(str6, jp.COL_PUBLISHER);
        kb.f(str7, "htmlDescription");
        kb.f(str8, jp.COL_COVER_URI);
        kb.f(str9, jp.COL_SHARE_URI);
        this.rates = list;
        this.authors = list2;
        this.files = list3;
        this.labels = list4;
        this.categories = list5;
        this.id = i;
        this.title = str;
        this.description = str2;
        this.PublisherID = i2;
        this.price = i3;
        this.numberOfPages = i4;
        this.rating = d;
        this.beforeOffPrice = i5;
        this.subscriptionAvailable = z;
        this.type = str3;
        this.ISBN = str4;
        this.PhysicalPrice = i6;
        this.isRtl = z2;
        this.publishDate = str5;
        this.publisher = str6;
        this.showOverlay = z3;
        this.htmlDescription = str7;
        this.coverUri = str8;
        this.shareUri = str9;
    }

    public final List<qo2> component1() {
        return this.rates;
    }

    public final int component10() {
        return this.price;
    }

    public final int component11() {
        return this.numberOfPages;
    }

    public final double component12() {
        return this.rating;
    }

    public final int component13() {
        return this.beforeOffPrice;
    }

    public final boolean component14() {
        return this.subscriptionAvailable;
    }

    public final String component15() {
        return this.type;
    }

    public final String component16() {
        return this.ISBN;
    }

    public final int component17() {
        return this.PhysicalPrice;
    }

    public final boolean component18() {
        return this.isRtl;
    }

    public final String component19() {
        return this.publishDate;
    }

    public final List<bg> component2() {
        return this.authors;
    }

    public final String component20() {
        return this.publisher;
    }

    public final boolean component21() {
        return this.showOverlay;
    }

    public final String component22() {
        return this.htmlDescription;
    }

    public final String component23() {
        return this.coverUri;
    }

    public final String component24() {
        return this.shareUri;
    }

    public final List<dy0> component3() {
        return this.files;
    }

    public final List<cp1> component4() {
        return this.labels;
    }

    public final List<tx> component5() {
        return this.categories;
    }

    public final int component6() {
        return this.id;
    }

    public final String component7() {
        return this.title;
    }

    public final String component8() {
        return this.description;
    }

    public final int component9() {
        return this.PublisherID;
    }

    public final jm copy(List<? extends qo2> list, List<? extends bg> list2, List<dy0> list3, List<cp1> list4, List<tx> list5, int i, String str, String str2, int i2, int i3, int i4, double d, int i5, boolean z, String str3, String str4, int i6, boolean z2, String str5, String str6, boolean z3, String str7, String str8, String str9) {
        kb.f(list, jp.COL_RATES);
        kb.f(list2, jp.COL_AUTHORS);
        kb.f(list3, jp.COL_FILES);
        kb.f(list4, jp.COL_LABELS);
        kb.f(list5, jp.COL_CATEGORIES);
        kb.f(str, "title");
        kb.f(str2, "description");
        kb.f(str3, "type");
        kb.f(str4, jp.COL_ISBN);
        kb.f(str5, jp.COL_PUBLISH_DATE);
        kb.f(str6, jp.COL_PUBLISHER);
        kb.f(str7, "htmlDescription");
        kb.f(str8, jp.COL_COVER_URI);
        kb.f(str9, jp.COL_SHARE_URI);
        return new jm(list, list2, list3, list4, list5, i, str, str2, i2, i3, i4, d, i5, z, str3, str4, i6, z2, str5, str6, z3, str7, str8, str9);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jm)) {
            return false;
        }
        jm jmVar = (jm) obj;
        return kb.a(this.rates, jmVar.rates) && kb.a(this.authors, jmVar.authors) && kb.a(this.files, jmVar.files) && kb.a(this.labels, jmVar.labels) && kb.a(this.categories, jmVar.categories) && this.id == jmVar.id && kb.a(this.title, jmVar.title) && kb.a(this.description, jmVar.description) && this.PublisherID == jmVar.PublisherID && this.price == jmVar.price && this.numberOfPages == jmVar.numberOfPages && kb.a(Double.valueOf(this.rating), Double.valueOf(jmVar.rating)) && this.beforeOffPrice == jmVar.beforeOffPrice && this.subscriptionAvailable == jmVar.subscriptionAvailable && kb.a(this.type, jmVar.type) && kb.a(this.ISBN, jmVar.ISBN) && this.PhysicalPrice == jmVar.PhysicalPrice && this.isRtl == jmVar.isRtl && kb.a(this.publishDate, jmVar.publishDate) && kb.a(this.publisher, jmVar.publisher) && this.showOverlay == jmVar.showOverlay && kb.a(this.htmlDescription, jmVar.htmlDescription) && kb.a(this.coverUri, jmVar.coverUri) && kb.a(this.shareUri, jmVar.shareUri);
    }

    public final List<bg> getAuthors() {
        return this.authors;
    }

    public final int getBeforeOffPrice() {
        return this.beforeOffPrice;
    }

    public final List<tx> getCategories() {
        return this.categories;
    }

    public final String getCoverUri() {
        return this.coverUri;
    }

    public final String getDescription() {
        return this.description;
    }

    public final List<dy0> getFiles() {
        return this.files;
    }

    public final String getHtmlDescription() {
        return this.htmlDescription;
    }

    public final String getISBN() {
        return this.ISBN;
    }

    public final int getId() {
        return this.id;
    }

    public final List<cp1> getLabels() {
        return this.labels;
    }

    public final int getNumberOfPages() {
        return this.numberOfPages;
    }

    public final int getPhysicalPrice() {
        return this.PhysicalPrice;
    }

    public final int getPrice() {
        return this.price;
    }

    public final String getPublishDate() {
        return this.publishDate;
    }

    public final String getPublisher() {
        return this.publisher;
    }

    public final int getPublisherID() {
        return this.PublisherID;
    }

    public final List<qo2> getRates() {
        return this.rates;
    }

    public final double getRating() {
        return this.rating;
    }

    public final String getShareUri() {
        return this.shareUri;
    }

    public final boolean getShowOverlay() {
        return this.showOverlay;
    }

    public final boolean getSubscriptionAvailable() {
        return this.subscriptionAvailable;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getType() {
        return this.type;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v19, types: [int] */
    /* JADX WARN: Type inference failed for: r1v24, types: [int] */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v5 */
    public int hashCode() {
        int iA = (((((i0.a(this.description, i0.a(this.title, (((this.categories.hashCode() + ((this.labels.hashCode() + ((this.files.hashCode() + ((this.authors.hashCode() + (this.rates.hashCode() * 31)) * 31)) * 31)) * 31)) * 31) + this.id) * 31, 31), 31) + this.PublisherID) * 31) + this.price) * 31) + this.numberOfPages) * 31;
        long jDoubleToLongBits = Double.doubleToLongBits(this.rating);
        int i = (((iA + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)))) * 31) + this.beforeOffPrice) * 31;
        boolean z = this.subscriptionAvailable;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        int iA2 = (i0.a(this.ISBN, i0.a(this.type, (i + r1) * 31, 31), 31) + this.PhysicalPrice) * 31;
        boolean z2 = this.isRtl;
        ?? r12 = z2;
        if (z2) {
            r12 = 1;
        }
        int iA3 = i0.a(this.publisher, i0.a(this.publishDate, (iA2 + r12) * 31, 31), 31);
        boolean z3 = this.showOverlay;
        return this.shareUri.hashCode() + i0.a(this.coverUri, i0.a(this.htmlDescription, (iA3 + (z3 ? 1 : z3)) * 31, 31), 31);
    }

    public final boolean isRtl() {
        return this.isRtl;
    }

    public String toString() {
        StringBuilder sbA = p12.a("Book(rates=");
        sbA.append(this.rates);
        sbA.append(", authors=");
        sbA.append(this.authors);
        sbA.append(", files=");
        sbA.append(this.files);
        sbA.append(", labels=");
        sbA.append(this.labels);
        sbA.append(", categories=");
        sbA.append(this.categories);
        sbA.append(", id=");
        sbA.append(this.id);
        sbA.append(", title=");
        sbA.append(this.title);
        sbA.append(", description=");
        sbA.append(this.description);
        sbA.append(", PublisherID=");
        sbA.append(this.PublisherID);
        sbA.append(", price=");
        sbA.append(this.price);
        sbA.append(", numberOfPages=");
        sbA.append(this.numberOfPages);
        sbA.append(", rating=");
        sbA.append(this.rating);
        sbA.append(", beforeOffPrice=");
        sbA.append(this.beforeOffPrice);
        sbA.append(", subscriptionAvailable=");
        sbA.append(this.subscriptionAvailable);
        sbA.append(", type=");
        sbA.append(this.type);
        sbA.append(", ISBN=");
        sbA.append(this.ISBN);
        sbA.append(", PhysicalPrice=");
        sbA.append(this.PhysicalPrice);
        sbA.append(", isRtl=");
        sbA.append(this.isRtl);
        sbA.append(", publishDate=");
        sbA.append(this.publishDate);
        sbA.append(", publisher=");
        sbA.append(this.publisher);
        sbA.append(", showOverlay=");
        sbA.append(this.showOverlay);
        sbA.append(", htmlDescription=");
        sbA.append(this.htmlDescription);
        sbA.append(", coverUri=");
        sbA.append(this.coverUri);
        sbA.append(", shareUri=");
        return b7.a(sbA, this.shareUri, ')');
    }
}
