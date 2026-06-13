package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public interface rn2 {
    @sd2("quotes/{id}/comments/on")
    xa2<ox2<p51>> a(@lf2("id") String str, @hm r51 r51Var);

    @tc0("quotes/{id}")
    xa2<ox2<p51>> b(@lf2("id") String str);

    @d51("quotes")
    xa2<ox2<qn2>> c(@xm2("trackingData") String str, @xm2("lastId") String str2, @xm2(zn.COL_SIZE) int i, @xm2("filterId") String str3);

    @sd2("quotes/{id}/comments/off")
    xa2<ox2<p51>> d(@lf2("id") String str, @hm r51 r51Var);

    @sd2("comments")
    xa2<ox2<ly2>> e(@hm r73 r73Var);

    @d51("quotes")
    xa2<ox2<qn2>> f(@xm2("trackingData") String str, @xm2("accountId") int i, @xm2("lastId") String str2, @xm2(zn.COL_SIZE) int i2);

    @tc0("comments/{id}")
    xa2<ox2<p51>> g(@lf2("id") int i);

    @sd2("quotes/{id}/likes")
    xa2<ox2<p51>> h(@lf2("id") String str, @hm r51 r51Var);

    @tc0("quotes/{id}/likes")
    xa2<ox2<p51>> i(@lf2("id") String str);

    @d51("quotes")
    xa2<ox2<qn2>> j(@xm2("trackingData") String str, @xm2("bookId") int i, @xm2("lastId") String str2, @xm2(zn.COL_SIZE) int i2);

    @d51("quotes/{quoteId}/comments")
    xa2<ox2<in2>> k(@lf2("quoteId") String str, @xm2("trackingData") String str2, @xm2("lastId") String str3, @xm2(zn.COL_SIZE) int i);

    @d51("me/likes")
    xa2<ox2<qn2>> l(@xm2("trackingData") String str, @xm2("lastId") String str2, @xm2(zn.COL_SIZE) int i);

    @sd2("quotes")
    xa2<ox2<p51>> m(@hm eo2 eo2Var);
}
