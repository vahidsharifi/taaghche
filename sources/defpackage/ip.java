package defpackage;

import com.google.android.exoplayer2.text.ttml.TtmlNode;

/* JADX INFO: loaded from: classes3.dex */
public interface ip {
    @d51("comment/{id}/replies")
    xa2<ox2<e60>> a(@lf2("id") int i, @xm2("trackingData") String str, @xm2(TtmlNode.START) int i2, @xm2(zn.COL_SIZE) int i3);

    @d51("book/{id}")
    xa2<ox2<fo>> b(@lf2("id") int i, @xm2("trackingData") String str, @xm2(jp.COL_REF_ID) String str2);

    @d51("everyThing/subscription")
    xa2<ox2<kh3>> c(@xm2("trackingData") String str, @xm2("filters") String str2, @xm2("order") int i, @xm2("offset") String str3);

    @d51("book/{id}/comments")
    xa2<ox2<e60>> d(@lf2("id") int i, @xm2("trackingData") String str, @xm2(TtmlNode.START) int i2, @xm2(zn.COL_SIZE) int i3);

    @d51("user/{id}/comments")
    xa2<ox2<e60>> e(@lf2("id") int i, @xm2("trackingData") String str, @xm2(TtmlNode.START) int i2, @xm2(zn.COL_SIZE) int i3);

    @d51("comment")
    xa2<ox2<e60>> f(@xm2("trackingData") String str, @xm2(TtmlNode.START) int i, @xm2(zn.COL_SIZE) int i2);

    @d51("everyThing")
    xa2<ox2<kh3>> g(@xm2("trackingData") String str, @xm2("filters") String str2, @xm2("order") int i, @xm2("offset") String str3);

    @d51("quickLinks")
    xa2<ox2<sx>> h(@xm2("trackingData") String str);
}
