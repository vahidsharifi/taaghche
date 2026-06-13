package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public interface my2 {
    @sd2("{reviewId}/delete")
    xa2<ox2<p51>> a(@hm String str, @lf2("reviewId") int i);

    @sd2("{reviewId}/report")
    xa2<ox2<p51>> b(@hm String str, @lf2("reviewId") int i);

    @d51(".")
    xa2<ox2<ly2>> c(@xm2("bookId") int i);

    @sd2("{reviewId}/clearlike")
    xa2<ox2<p51>> d(@hm String str, @lf2("reviewId") int i);

    @sd2("{reviewId}/reply")
    xa2<ox2<ly2>> e(@lf2("reviewId") int i, @hm h73 h73Var);

    @sd2(".")
    xa2<ox2<p51>> f(@hm h73 h73Var);

    @sd2("{reviewId}/like")
    xa2<ox2<p51>> g(@hm String str, @lf2("reviewId") int i);

    @sd2("{reviewId}/dislike")
    xa2<ox2<p51>> h(@hm String str, @lf2("reviewId") int i);
}
