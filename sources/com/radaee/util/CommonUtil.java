package com.radaee.util;

import android.app.AlertDialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.core.os.EnvironmentCompat;
import androidx.exifinterface.media.ExifInterface;
import com.radaee.pdf.Document;
import com.radaee.pdf.Global;
import com.radaee.pdf.Matrix;
import com.radaee.pdf.Page;
import com.radaee.pdf.PageContent;
import com.radaee.pdf.ResImage;
import com.radaee.pdf.adv.Obj;
import com.radaee.pdf.adv.Ref;
import com.radaee.view.ILayoutView;
import com.radaee.viewlib.R;
import defpackage.h0;
import defpackage.p12;
import defpackage.th3;
import io.adtrace.sdk.Constants;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class CommonUtil {
    private static final int CACHE_LIMIT = 1024;
    private static final String TAG = "RadaeeCommonUtil";
    private static String[] m_types = {"null", "boolean", "int", "real", "string", "name", "array", "dictionary", "reference", "stream"};

    public class a implements AdapterView.OnItemClickListener {
        public final /* synthetic */ OutlineList a;
        public final /* synthetic */ ILayoutView b;
        public final /* synthetic */ AlertDialog c;

        public a(OutlineList outlineList, ILayoutView iLayoutView, AlertDialog alertDialog) {
            this.a = outlineList;
            this.b = iLayoutView;
            this.c = alertDialog;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public final void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            this.b.PDFGotoPage(this.a.GetItem(i).GetPageNO());
            this.c.dismiss();
        }
    }

    public static void checkAnnotAdvancedProp(Document document, Page.Annotation annotation) {
        Ref refAdvance_GetRef;
        if (document == null || !document.IsOpened() || annotation == null || (refAdvance_GetRef = annotation.Advance_GetRef()) == null) {
            return;
        }
        handleDictionary(document.Advance_GetObj(refAdvance_GetRef));
    }

    public static JSONObject constructPageJsonFormFields(Page page, int i) {
        if (page == null) {
            return null;
        }
        try {
            page.ObjsStart();
            JSONArray jSONArray = new JSONArray();
            for (int i2 = 0; i2 < page.GetAnnotCount(); i2++) {
                Page.Annotation annotationGetAnnot = page.GetAnnot(i2);
                if (annotationGetAnnot != null && (annotationGetAnnot.GetType() == 20 || annotationGetAnnot.GetType() == 3)) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("Index", annotationGetAnnot.GetIndexInPage());
                    jSONObject.put("Name", annotationGetAnnot.GetName());
                    jSONObject.put("Type", annotationGetAnnot.GetType());
                    jSONObject.put("FieldName", annotationGetAnnot.GetFieldName());
                    jSONObject.put("FieldNameWithNO", annotationGetAnnot.GetFieldNameWithNO());
                    jSONObject.put("FieldFullName", annotationGetAnnot.GetFieldFullName());
                    jSONObject.put("FieldFullName2", annotationGetAnnot.GetFieldFullName2());
                    jSONObject.put("FieldFlag", annotationGetAnnot.GetFieldFlag());
                    jSONObject.put("FieldFormat", annotationGetAnnot.GetFieldFormat());
                    jSONObject.put("FieldType", annotationGetAnnot.GetFieldType());
                    jSONObject.put("PopupLabel", annotationGetAnnot.GetPopupLabel());
                    jSONObject.put("CheckStatus", annotationGetAnnot.GetCheckStatus());
                    jSONObject.put("ComboItemSel", annotationGetAnnot.GetComboItemSel());
                    jSONObject.put("ComboItemSelItem", annotationGetAnnot.GetComboItemSel() == -1 ? Integer.valueOf(annotationGetAnnot.GetComboItemSel()) : annotationGetAnnot.GetComboItem(annotationGetAnnot.GetComboItemSel()));
                    jSONObject.put("ComboItemCount", annotationGetAnnot.GetComboItemCount());
                    if (annotationGetAnnot.GetListSels() != null) {
                        int[] iArrGetListSels = annotationGetAnnot.GetListSels();
                        String str = "";
                        if (iArrGetListSels.length == 0) {
                            jSONObject.put("ListSels", "");
                        } else {
                            for (int i3 : iArrGetListSels) {
                                str = str + annotationGetAnnot.GetListItem(i3) + ", ";
                            }
                            jSONObject.put("ListSels", Arrays.toString(iArrGetListSels));
                            jSONObject.put("ListSelsItems", str.substring(0, str.lastIndexOf(",")));
                        }
                    }
                    jSONObject.put("ListItemCount", annotationGetAnnot.GetListItemCount());
                    jSONObject.put("EditText", annotationGetAnnot.GetEditText());
                    jSONObject.put("EditType", annotationGetAnnot.GetEditType());
                    jSONObject.put("EditTextFormat", annotationGetAnnot.GetFieldFormat());
                    jSONObject.put("SignStatus", annotationGetAnnot.GetSignStatus());
                    int i4 = 1;
                    jSONObject.put("ReadOnly", annotationGetAnnot.IsReadOnly() ? 1 : 0);
                    if (!annotationGetAnnot.IsLocked()) {
                        i4 = 0;
                    }
                    jSONObject.put("Locked", i4);
                    jSONArray.put(jSONObject);
                }
            }
            if (jSONArray.length() <= 0) {
                return null;
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("Page", i);
            jSONObject2.put("Annots", jSONArray);
            return jSONObject2;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static Document.DocForm createImageForm(Document document, Bitmap bitmap, float f, float f2) {
        Document.DocForm docFormNewForm = document.NewForm();
        if (docFormNewForm != null) {
            PageContent pageContent = new PageContent();
            pageContent.Create();
            pageContent.GSSave();
            float width = bitmap.getWidth();
            float height = bitmap.getHeight();
            float f3 = f2 / height;
            float f4 = f / width;
            if (f4 < f3) {
                f3 = f4;
            }
            float f5 = width * f3;
            float f6 = height * f3;
            ResImage resImageAddResImage = docFormNewForm.AddResImage(document.NewImage(bitmap, true));
            Matrix matrix = new Matrix(f5, f6, (f - f5) / 2.0f, (f2 - f6) / 2.0f);
            pageContent.GSSetMatrix(matrix);
            matrix.Destroy();
            pageContent.DrawImage(resImageAddResImage);
            pageContent.GSRestore();
            docFormNewForm.SetContent(pageContent, 0.0f, 0.0f, f, f2);
            pageContent.Destroy();
        }
        return docFormNewForm;
    }

    public static int dp2px(Context context, float f) {
        return (int) (f * context.getResources().getDisplayMetrics().density);
    }

    public static String getCurrentDate() {
        String str = new SimpleDateFormat("yyyyMMddHHmmssZ''", Locale.getDefault()).format(new Date());
        StringBuilder sbA = p12.a("D:");
        sbA.append(str.substring(0, str.length() - 3));
        sbA.append("'");
        sbA.append(str.substring(str.length() - 3));
        return sbA.toString();
    }

    public static File getOutputMediaFile(Context context, String str) {
        File file = new File(context.getCacheDir() + "/thumbnails");
        if (file.exists()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles.length > 1024) {
                fileArrListFiles[0].deleteOnExit();
            }
        }
        File file2 = new File(context.getCacheDir() + "/thumbnails/" + str + ".png");
        if (file2.exists()) {
            return file2;
        }
        File file3 = new File(context.getCacheDir() + "/thumbnails");
        if (!file3.exists() && !file3.mkdirs()) {
            return null;
        }
        String strA = th3.a(str, ".png");
        StringBuilder sb = new StringBuilder();
        sb.append(file3.getPath());
        return new File(h0.a(sb, File.separator, strA));
    }

    public static String getPageText(Document document, int i) {
        String strObjsGetString = null;
        try {
            Page pageGetPage = document.GetPage(i);
            pageGetPage.ObjsStart();
            strObjsGetString = pageGetPage.ObjsGetString(0, pageGetPage.ObjsGetCharCount() - 1);
            pageGetPage.Close();
            return strObjsGetString;
        } catch (Exception e) {
            e.printStackTrace();
            return strObjsGetString;
        }
    }

    public static String getThumbName(String str) {
        try {
            return md5(str + new File(str).lastModified());
        } catch (Exception unused) {
            return null;
        }
    }

    private static String get_type_name(int i) {
        if (i < 0) {
            return EnvironmentCompat.MEDIA_UNKNOWN;
        }
        String[] strArr = m_types;
        return i < strArr.length ? strArr[i] : EnvironmentCompat.MEDIA_UNKNOWN;
    }

    private static void handleDictionary(Obj obj) {
        try {
            int iDictGetItemCount = obj.DictGetItemCount();
            for (int i = 0; i < iDictGetItemCount; i++) {
                obj.DictGetItemTag(i);
                Obj objDictGetItem = obj.DictGetItem(i);
                int iGetType = objDictGetItem.GetType();
                get_type_name(iGetType);
                if (iGetType == 1) {
                    objDictGetItem.GetBoolean();
                } else if (iGetType == 2) {
                    objDictGetItem.GetInt();
                } else if (iGetType == 3) {
                    objDictGetItem.GetReal();
                } else if (iGetType == 4) {
                    objDictGetItem.GetTextString();
                } else if (iGetType == 5) {
                    objDictGetItem.GetName();
                } else if (iGetType == 6) {
                    int iArrayGetItemCount = objDictGetItem.ArrayGetItemCount();
                    for (int i2 = 0; i2 < iArrayGetItemCount; i2++) {
                        objDictGetItem.ArrayGetItem(i2).GetReal();
                    }
                } else if (iGetType == 7) {
                    handleDictionary(objDictGetItem);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static boolean isFieldGraphicallySigned(Page.Annotation annotation) {
        if (annotation == null) {
            return false;
        }
        float[] fArrGetRect = annotation.GetRect();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap((int) (fArrGetRect[2] - fArrGetRect[0]), (int) (fArrGetRect[3] - fArrGetRect[1]), Bitmap.Config.ARGB_8888);
        Global.setAnnotTransparency(0);
        annotation.RenderToBmp(bitmapCreateBitmap);
        Global.setAnnotTransparency(Global.annotTransparencyColor);
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight(), bitmapCreateBitmap.getConfig());
        boolean zSameAs = bitmapCreateBitmap.sameAs(bitmapCreateBitmap2);
        bitmapCreateBitmap.recycle();
        bitmapCreateBitmap2.recycle();
        return !zSameAs;
    }

    public static Bitmap loadThumb(File file) {
        try {
            if (!file.exists()) {
                return null;
            }
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
            return BitmapFactory.decodeFile(file.getAbsolutePath(), options);
        } catch (Exception unused) {
            return null;
        }
    }

    private static String md5(String str) {
        return md5(str.getBytes());
    }

    public static void parsePageJsonFormFields(JSONObject jSONObject, Document document) {
        Page pageGetPage;
        try {
            int iOptInt = jSONObject.optInt("Page");
            if (iOptInt >= document.GetPageCount() || (pageGetPage = document.GetPage(iOptInt)) == null) {
                return;
            }
            pageGetPage.ObjsStart();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("Annots");
            if (jSONArrayOptJSONArray != null) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i);
                    Page.Annotation annotationGetAnnot = pageGetPage.GetAnnot(jSONObject2.getInt("Index"));
                    int iGetType = annotationGetAnnot.GetType();
                    if (iGetType != 3) {
                        if (iGetType == 20) {
                            int iGetFieldType = annotationGetAnnot.GetFieldType();
                            if (iGetFieldType != 1) {
                                if (iGetFieldType != 2) {
                                    if (iGetFieldType == 3) {
                                        if (annotationGetAnnot.GetComboItemCount() != -1 && !jSONObject2.isNull("ComboItemSel")) {
                                            annotationGetAnnot.SetComboItem(jSONObject2.getInt("ComboItemSel"));
                                        }
                                        if (annotationGetAnnot.GetListItemCount() != -1 && !jSONObject2.isNull("ListSels")) {
                                            String[] strArrSplit = jSONObject2.getString("ListSels").replaceAll("\\[", "").replaceAll("\\]", "").split(",");
                                            int[] iArr = new int[strArrSplit.length];
                                            for (int i2 = 0; i2 < strArrSplit.length; i2++) {
                                                iArr[i2] = Integer.parseInt(strArrSplit[i2]);
                                            }
                                            annotationGetAnnot.SetListSels(iArr);
                                        }
                                    }
                                } else if (!jSONObject2.isNull("EditText")) {
                                    annotationGetAnnot.SetEditText(jSONObject2.getString("EditText"));
                                }
                            } else if (!jSONObject2.isNull("CheckStatus")) {
                                int i3 = jSONObject2.getInt("CheckStatus");
                                if (i3 == 0) {
                                    annotationGetAnnot.SetCheckValue(false);
                                } else if (i3 == 1) {
                                    annotationGetAnnot.SetCheckValue(true);
                                } else if (i3 == 3) {
                                    annotationGetAnnot.SetRadio();
                                }
                            }
                        }
                    } else if (!jSONObject2.isNull("EditText")) {
                        annotationGetAnnot.SetEditText(jSONObject2.getString("EditText"));
                    }
                    if (!jSONObject2.isNull("ReadOnly")) {
                        annotationGetAnnot.SetReadOnly(jSONObject2.getInt("ReadOnly") == 1);
                    }
                    if (!jSONObject2.isNull("Locked")) {
                        annotationGetAnnot.SetLocked(jSONObject2.getInt("Locked") == 1);
                    }
                }
            }
            pageGetPage.Close();
            document.Save();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static String renderAnnotToFile(Document document, int i, int i2, String str, int i3, int i4) {
        String str2;
        Page pageGetPage = document.GetPage(i);
        if (pageGetPage == null) {
            return "Cannot get indicated page";
        }
        pageGetPage.ObjsStart();
        Page.Annotation annotationGetAnnot = pageGetPage.GetAnnot(i2);
        if (annotationGetAnnot != null) {
            if (i4 == 0 || i3 == 0) {
                float[] fArrGetRect = annotationGetAnnot.GetRect();
                int i5 = (int) (fArrGetRect[2] - fArrGetRect[0]);
                i4 = (int) (fArrGetRect[3] - fArrGetRect[1]);
                i3 = i5;
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i3, i4, Bitmap.Config.ARGB_8888);
            Global.setAnnotTransparency(0);
            annotationGetAnnot.RenderToBmp(bitmapCreateBitmap);
            Global.setAnnotTransparency(Global.annotTransparencyColor);
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight(), bitmapCreateBitmap.getConfig());
            if (bitmapCreateBitmap.sameAs(bitmapCreateBitmap2)) {
                str2 = "Empty Annot";
            } else {
                saveThumb(bitmapCreateBitmap, new File(str));
                str2 = "Annotation rendered successfully";
            }
            bitmapCreateBitmap.recycle();
            bitmapCreateBitmap2.recycle();
        } else {
            str2 = "Cannot get annotation with the indicated index";
        }
        pageGetPage.Close();
        return str2;
    }

    public static void saveThumb(Bitmap bitmap, File file) {
        if (file == null) {
            return;
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            bitmap.compress(Bitmap.CompressFormat.PNG, 90, fileOutputStream);
            fileOutputStream.close();
        } catch (FileNotFoundException e) {
            e.getMessage();
        } catch (IOException e2) {
            e2.getMessage();
        }
    }

    public static void showPDFOutlines(ILayoutView iLayoutView, Context context) {
        if (iLayoutView.PDFGetDoc() != null) {
            if (iLayoutView.PDFGetDoc().GetOutlines() == null) {
                Toast.makeText(context, R.string.no_pdf_outlines, 0).show();
                return;
            }
            LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(context).inflate(R.layout.dlg_outline, (ViewGroup) null, false);
            OutlineList outlineList = (OutlineList) linearLayout.findViewById(R.id.lst_outline);
            outlineList.SetOutlines(iLayoutView.PDFGetDoc());
            outlineList.setOnItemClickListener(new a(outlineList, iLayoutView, new AlertDialog.Builder(context).setTitle(R.string.pdf_outline).setView(linearLayout).show()));
        }
    }

    public static String md5(byte[] bArr) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(Constants.MD5);
            messageDigest.update(bArr);
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb = new StringBuilder();
            for (byte b : bArrDigest) {
                String hexString = Integer.toHexString(b & ExifInterface.MARKER);
                while (hexString.length() < 2) {
                    hexString = "0" + hexString;
                }
                sb.append(hexString);
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            return null;
        }
    }
}
