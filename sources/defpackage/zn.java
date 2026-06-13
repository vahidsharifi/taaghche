package defpackage;

import android.os.Bundle;
import android.util.Base64;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.realm.exceptions.RealmException;
import io.realm.l;
import ir.taaghche.native_libs.epub_engine.Epub;
import ir.taaghche.native_libs.native_libsJNI;
import java.io.File;
import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public class zn extends lr2 implements Serializable, co {
    public static final int APK = 16;
    public static final int AUDIO_PREVIEW_TYPE = 9;
    public static final int AUDIO_TYPE = 8;
    public static final String BOOK_FILE_CLASS = "BookFile";
    private static final String BUNDLE_KEY = "ir.mservices.mybook.BOOK_FILE";
    public static final int BackgroundPicture_TYPE = 5;
    public static final String COL_BOOK = "book";
    public static final String COL_BOOKMARKS = "bookmarks";
    public static final String COL_DOWNLOAD_ID = "downloadId";
    public static final String COL_DURATION = "duration";
    public static final String COL_DURATION_UPDATED = "durationUpdated";
    public static final String COL_ID = "id";
    public static final String COL_LINK = "link";
    public static final String COL_PAGE_LINK_QUERY = "bookmarks.pageNo";
    public static final String COL_SEQUENCE_NO = "sequenceNo";
    public static final String COL_SIZE = "size";
    public static final String COL_STORAGE_PATH = "storagePath";
    public static final String COL_TITLE = "title";
    public static final String COL_TYPE = "type";
    public static final String COL_WRAPPED_KEY_BASE_64 = "wrappedKeyBase64";
    public static final int EPUB_PREVIEW_TYPE = 4;
    public static final int EPUB_TYPE = 3;
    public static final int FRONT_PICTURE_TYPE = 6;
    public static final int PDF_PREVIEW_TYPE = 2;
    public static final int PDF_TYPE = 1;
    public static final int Unknown_TYPE = 0;
    private static final long serialVersionUID = -3366641389969223118L;
    private jp book;
    private fr2<np> bookmarks;
    private int downloadId;
    private long duration;
    private boolean durationUpdated;
    private int id;
    private boolean isPlayable;
    private String link;
    private int sequenceNo;
    private long size;
    private String storagePath;
    private String title;
    private int type;
    private String wrappedKeyBase64;

    /* JADX WARN: Multi-variable type inference failed */
    public zn() {
        if (this instanceof nr2) {
            ((nr2) this).a();
        }
        this.isPlayable = true;
    }

    public static zn deserialize(Bundle bundle) {
        String str = (String) bundle.get(BUNDLE_KEY);
        try {
            z71 z71Var = new z71();
            z71Var.b(zn.class, new ao());
            z71Var.b(jp.class, new lp());
            return (zn) z71Var.a().c(str, zn.class);
        } catch (RealmException e) {
            pa.d(e);
            pa.i(e);
            e.printStackTrace();
            return null;
        }
    }

    public boolean addBookmark(l lVar, int i, String str) {
        try {
            lVar.beginTransaction();
            np npVar = new np(i, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, str, this);
            if (getBookmarks() == null) {
                setBookmarks(new fr2<>());
            }
            npVar.setId(as2.increment(lVar.m0(np.class).u()));
            npVar.setFile(this);
            getBookmarks().add(npVar);
            lVar.k0(npVar);
            lVar.k0(this);
            lVar.g();
            return true;
        } catch (Exception e) {
            pa.d(e);
            pa.i(e);
            lVar.a();
            e.printStackTrace();
            return false;
        }
    }

    public void delete() {
        getBookmarks().g();
        deleteFromRealm();
    }

    public void deleteFromStorage() {
        if (je0.u(getStoragePath())) {
            return;
        }
        File file = new File(getStoragePath());
        if (file.exists()) {
            file.delete();
        }
        setStoragePath(null);
    }

    public jp getBook() {
        return realmGet$book();
    }

    public fr2<np> getBookmarks() {
        return realmGet$bookmarks();
    }

    public int getDownloadId() {
        return realmGet$downloadId();
    }

    public long getDuration() {
        return isDurationUpdated() ? realmGet$duration() : realmGet$duration() * 1000;
    }

    public int getFileType() {
        return getType();
    }

    public int getId() {
        return realmGet$id();
    }

    public byte[] getKey() {
        String wrappedKeyBase64 = getWrappedKeyBase64();
        Epub epub = Epub.d;
        return Base64.decode(native_libsJNI.Fc92c2795d2e625a360f7ed4281f21418(wrappedKeyBase64), 0);
    }

    public String getLink() {
        return realmGet$link();
    }

    public int getSequenceNo() {
        return realmGet$sequenceNo();
    }

    public long getSize() {
        return realmGet$size();
    }

    public String getStoragePath() {
        return realmGet$storagePath();
    }

    public String getTitle() {
        return realmGet$title();
    }

    public int getType() {
        return realmGet$type();
    }

    public String getWrappedKeyBase64() {
        return realmGet$wrappedKeyBase64();
    }

    public boolean isAudioCompleteVersion() {
        return getType() == 8;
    }

    public boolean isAudioFile() {
        return getType() == 8 || getType() == 9;
    }

    public boolean isAudioPreviewVersion() {
        return getType() == 9;
    }

    public boolean isBookCompleteVersion() {
        return getType() == 3 || getType() == 1;
    }

    public boolean isBookPreviewVersion() {
        return getType() == 4 || getType() == 2;
    }

    public boolean isDurationUpdated() {
        return realmGet$durationUpdated();
    }

    public boolean isNotSampleAudioFile() {
        return getType() == 8;
    }

    public boolean isPlayable() {
        return this.isPlayable;
    }

    public jp realmGet$book() {
        return this.book;
    }

    public fr2 realmGet$bookmarks() {
        return this.bookmarks;
    }

    public int realmGet$downloadId() {
        return this.downloadId;
    }

    public long realmGet$duration() {
        return this.duration;
    }

    public boolean realmGet$durationUpdated() {
        return this.durationUpdated;
    }

    public int realmGet$id() {
        return this.id;
    }

    public String realmGet$link() {
        return this.link;
    }

    public int realmGet$sequenceNo() {
        return this.sequenceNo;
    }

    public long realmGet$size() {
        return this.size;
    }

    public String realmGet$storagePath() {
        return this.storagePath;
    }

    public String realmGet$title() {
        return this.title;
    }

    public int realmGet$type() {
        return this.type;
    }

    public String realmGet$wrappedKeyBase64() {
        return this.wrappedKeyBase64;
    }

    public void realmSet$book(jp jpVar) {
        this.book = jpVar;
    }

    public void realmSet$bookmarks(fr2 fr2Var) {
        this.bookmarks = fr2Var;
    }

    public void realmSet$downloadId(int i) {
        this.downloadId = i;
    }

    public void realmSet$duration(long j) {
        this.duration = j;
    }

    public void realmSet$durationUpdated(boolean z) {
        this.durationUpdated = z;
    }

    public void realmSet$id(int i) {
        this.id = i;
    }

    public void realmSet$link(String str) {
        this.link = str;
    }

    public void realmSet$sequenceNo(int i) {
        this.sequenceNo = i;
    }

    public void realmSet$size(long j) {
        this.size = j;
    }

    public void realmSet$storagePath(String str) {
        this.storagePath = str;
    }

    public void realmSet$title(String str) {
        this.title = str;
    }

    public void realmSet$type(int i) {
        this.type = i;
    }

    public void realmSet$wrappedKeyBase64(String str) {
        this.wrappedKeyBase64 = str;
    }

    public boolean removeBookmark(l lVar, int i) {
        try {
            lVar.beginTransaction();
            for (int i2 = 0; i2 < getBookmarks().size(); i2++) {
                if (getBookmarks().get(i2).getPageNo() == i) {
                    getBookmarks().h(i2);
                }
            }
            lVar.g();
            return true;
        } catch (Exception e) {
            pa.d(e);
            pa.i(e);
            lVar.a();
            e.printStackTrace();
            return false;
        }
    }

    public Bundle serialize(Bundle bundle) {
        z71 z71Var = new z71();
        z71Var.b(zn.class, new ao());
        z71Var.b(jp.class, new lp());
        bundle.putSerializable(BUNDLE_KEY, z71Var.a().h(this));
        return bundle;
    }

    public void setBook(jp jpVar) {
        realmSet$book(jpVar);
    }

    public void setBookmarks(fr2<np> fr2Var) {
        realmSet$bookmarks(fr2Var);
    }

    public void setDownloadId(int i) {
        realmSet$downloadId(i);
    }

    public void setDuration(long j) {
        realmSet$duration(j);
    }

    public void setDurationUpdated(boolean z) {
        realmSet$durationUpdated(z);
    }

    public void setId(int i) {
        realmSet$id(i);
    }

    public void setLink(String str) {
        realmSet$link(str);
    }

    public void setPlayable(boolean z) {
        this.isPlayable = z;
    }

    public void setSequenceNo(int i) {
        realmSet$sequenceNo(i);
    }

    public void setSize(long j) {
        realmSet$size(j);
    }

    public void setStoragePath(String str) {
        realmSet$storagePath(str);
    }

    public void setTitle(String str) {
        realmSet$title(str);
    }

    public void setType(int i) {
        realmSet$type(i);
    }

    public void setWrappedKeyBase64(String str) {
        realmSet$wrappedKeyBase64(str);
    }

    public void updateDuration(l lVar, long j) {
        try {
            lVar.beginTransaction();
            setDuration(j);
            setDurationUpdated(true);
            lVar.k0(this);
            lVar.g();
        } catch (Exception e) {
            pa.d(e);
            pa.i(e);
            e.printStackTrace();
            if (lVar == null || !lVar.N()) {
                return;
            }
            lVar.a();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public zn(int i, int i2, String str, String str2) {
        if (this instanceof nr2) {
            ((nr2) this).a();
        }
        this.isPlayable = true;
        setDownloadId(i);
        setType(i2);
        setStoragePath(str);
        setWrappedKeyBase64(str2);
    }
}
