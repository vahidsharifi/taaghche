package defpackage;

import android.os.Bundle;
import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public final class eo2 implements Serializable {
    public static final String BUNDLE_KEY = eo2.class.getSimpleName();
    public int accountId;
    public String authorName;
    public int bookId;
    public String bookName;
    public int commentCount;
    public String coverUri;
    public String creationDate;
    public String description;
    public String id;
    public boolean isLiked;
    public transient boolean isLocked;
    public int likeCount;
    public String nickname;
    public String profileImageUri;
    public String publisherName;
    public boolean removed;
    public boolean showComment;
    public boolean turnOffComment;
    public boolean verifiedAccount;
    public transient boolean isExpanded = false;
    public transient boolean isCaptionExpanded = false;
    public jn2 data = new jn2();

    public static eo2 deserialize(Bundle bundle) {
        return (eo2) bundle.get(BUNDLE_KEY);
    }

    public Bundle serialize(Bundle bundle) {
        bundle.putSerializable(BUNDLE_KEY, this);
        return bundle;
    }
}
