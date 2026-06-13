package defpackage;

import android.os.Bundle;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class d92 extends lr2 implements Serializable, e92 {
    private static final String BUNDLE_KEY = "ir.mservices.mybook.NOTIFICATION_WRAPPER";
    public static final String CLASS_NAME = "NewNotificationWrapper";
    public static final String COL_CREATION_DATE = "creationDate";
    public static final String COL_DESCRIPTION = "description";
    public static final String COL_ID = "id";
    public static final String COL_IMAGE = "image";
    public static final String COL_IMAGE_TYPE = "imageType";
    public static final String COL_MSG = "msg";
    public static final String COL_SEEN = "seen";
    public static final String COL_TITLE = "title";
    public static final String COL_URL = "url";
    public static final String COL_USER_ID = "userId";
    public static final int IMAGE_TYPE_AUDIO_BOOK = 3;
    public static final int IMAGE_TYPE_BOOK = 2;
    public static final int IMAGE_TYPE_USER = 1;
    public static final String OLD_CLASS_NAME = "NotificationWrapper";
    private static final long serialVersionUID = -4358377112691366295L;
    private String background;
    private String banner;
    private String creationDate;
    private String description;
    private int id;
    private String image;
    private int imageType;
    private String msg;
    private boolean seen;
    private int systemNotification;
    private String title;
    private String url;
    private int userId;

    /* JADX WARN: Multi-variable type inference failed */
    public d92() {
        if (this instanceof nr2) {
            ((nr2) this).a();
        }
        realmSet$userId(-1);
    }

    public static d92 deserialize(Bundle bundle) {
        return (d92) new y71().c(bundle.getString(BUNDLE_KEY), d92.class);
    }

    public String getBackground() {
        return this.background;
    }

    public String getBanner() {
        return this.banner;
    }

    public String getCreationDate() {
        return realmGet$creationDate();
    }

    public String getDescription() {
        return realmGet$description();
    }

    public pk0 getDestination() {
        pk0 pk0Var = new pk0();
        if (!je0.u(getUrl())) {
            pk0Var.type = 8;
            pk0Var.setUrlConfig(new vr3(0, "", getUrl()));
        } else if (!je0.u(getMsg())) {
            pk0Var.type = 4;
            pk0Var.message = getMsg();
        }
        pk0Var.pageTitle = getTitle();
        return pk0Var;
    }

    public int getId() {
        return realmGet$id();
    }

    public String getImage() {
        return realmGet$image();
    }

    public int getImageType() {
        return realmGet$imageType();
    }

    public String getMsg() {
        return realmGet$msg();
    }

    public int getSystemNotification() {
        return this.systemNotification;
    }

    public String getTitle() {
        return realmGet$title();
    }

    public String getUrl() {
        return realmGet$url();
    }

    public int getUserId() {
        return realmGet$userId();
    }

    public boolean isSeen() {
        return realmGet$seen();
    }

    @Override // defpackage.e92
    public String realmGet$creationDate() {
        return this.creationDate;
    }

    @Override // defpackage.e92
    public String realmGet$description() {
        return this.description;
    }

    @Override // defpackage.e92
    public int realmGet$id() {
        return this.id;
    }

    @Override // defpackage.e92
    public String realmGet$image() {
        return this.image;
    }

    @Override // defpackage.e92
    public int realmGet$imageType() {
        return this.imageType;
    }

    @Override // defpackage.e92
    public String realmGet$msg() {
        return this.msg;
    }

    @Override // defpackage.e92
    public boolean realmGet$seen() {
        return this.seen;
    }

    @Override // defpackage.e92
    public String realmGet$title() {
        return this.title;
    }

    @Override // defpackage.e92
    public String realmGet$url() {
        return this.url;
    }

    @Override // defpackage.e92
    public int realmGet$userId() {
        return this.userId;
    }

    @Override // defpackage.e92
    public void realmSet$creationDate(String str) {
        this.creationDate = str;
    }

    @Override // defpackage.e92
    public void realmSet$description(String str) {
        this.description = str;
    }

    @Override // defpackage.e92
    public void realmSet$id(int i) {
        this.id = i;
    }

    @Override // defpackage.e92
    public void realmSet$image(String str) {
        this.image = str;
    }

    @Override // defpackage.e92
    public void realmSet$imageType(int i) {
        this.imageType = i;
    }

    @Override // defpackage.e92
    public void realmSet$msg(String str) {
        this.msg = str;
    }

    @Override // defpackage.e92
    public void realmSet$seen(boolean z) {
        this.seen = z;
    }

    @Override // defpackage.e92
    public void realmSet$title(String str) {
        this.title = str;
    }

    @Override // defpackage.e92
    public void realmSet$url(String str) {
        this.url = str;
    }

    @Override // defpackage.e92
    public void realmSet$userId(int i) {
        this.userId = i;
    }

    public Bundle serialize(Bundle bundle) {
        bundle.putString(BUNDLE_KEY, new y71().h(this));
        return bundle;
    }

    public void setBackground(String str) {
        this.background = str;
    }

    public void setBanner(String str) {
        this.banner = str;
    }

    public void setCreationDate(String str) {
        realmSet$creationDate(str);
    }

    public void setDescription(String str) {
        realmSet$description(str);
    }

    public void setId(int i) {
        realmSet$id(i);
    }

    public void setImage(String str) {
        realmSet$image(str);
    }

    public void setImageType(int i) {
        realmSet$imageType(i);
    }

    public void setMsg(String str) {
        realmSet$msg(str);
    }

    public void setSeen(boolean z) {
        realmSet$seen(z);
    }

    public void setSystemNotification(int i) {
        this.systemNotification = i;
    }

    public void setTitle(String str) {
        realmSet$title(str);
    }

    public void setUrl(String str) {
        realmSet$url(str);
    }

    public void setUserId(int i) {
        realmSet$userId(i);
    }

    public boolean shouldSave() {
        return (je0.u(getMsg()) && je0.u(getUrl()) && je0.u(getBanner())) ? false : true;
    }
}
