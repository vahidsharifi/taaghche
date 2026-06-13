package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public class w61 extends lr2 implements Serializable, x61 {
    public static final int AUTHOR_TYPE = 1;
    public static final int CATEGORY_TYPE = 4;
    public static final String COL_BOOK = "book";
    public static final String COL_ID = "id";
    public static final String COL_TAG = "tag";
    public static final String COL_TYPE = "type";
    public static final int LABEL_TYPE = 2;
    public static final int PUBLISHER_TYPE = 3;
    private static final long serialVersionUID = -3759314499052317515L;
    private jp book;
    private int id;
    private String tag;
    private int tagID;
    private int type;

    /* JADX WARN: Multi-variable type inference failed */
    public w61() {
        if (this instanceof nr2) {
            ((nr2) this).a();
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof w61)) {
            return false;
        }
        w61 w61Var = (w61) obj;
        return w61Var.getTag().equals(getTag()) && w61Var.getType() == getType();
    }

    public jp getBook() {
        return realmGet$book();
    }

    public int getId() {
        return realmGet$id();
    }

    public String getTag() {
        return realmGet$tag();
    }

    public int getTagID() {
        return realmGet$tagID();
    }

    public int getType() {
        return realmGet$type();
    }

    public jp realmGet$book() {
        return this.book;
    }

    public int realmGet$id() {
        return this.id;
    }

    public String realmGet$tag() {
        return this.tag;
    }

    public int realmGet$tagID() {
        return this.tagID;
    }

    public int realmGet$type() {
        return this.type;
    }

    public void realmSet$book(jp jpVar) {
        this.book = jpVar;
    }

    public void realmSet$id(int i) {
        this.id = i;
    }

    public void realmSet$tag(String str) {
        this.tag = str;
    }

    public void realmSet$tagID(int i) {
        this.tagID = i;
    }

    public void realmSet$type(int i) {
        this.type = i;
    }

    public void setBook(jp jpVar) {
        realmSet$book(jpVar);
    }

    public void setId(int i) {
        realmSet$id(i);
    }

    public void setTag(String str) {
        realmSet$tag(str);
    }

    public void setTagID(int i) {
        realmSet$tagID(i);
    }

    public void setType(int i) {
        realmSet$type(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public w61(int i, int i2, String str, jp jpVar) {
        if (this instanceof nr2) {
            ((nr2) this).a();
        }
        setType(i);
        setTagID(i2);
        setTag(str);
        setBook(jpVar);
    }
}
