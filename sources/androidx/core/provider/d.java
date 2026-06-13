package androidx.core.provider;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.CancellationSignal;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import androidx.core.content.res.FontResourcesParserCompat;
import androidx.core.provider.FontsContractCompat;
import androidx.core.provider.d;
import com.google.firebase.analytics.FirebaseAnalytics;
import defpackage.np;
import defpackage.th3;
import defpackage.uh3;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class d {
    public static final /* synthetic */ int a = 0;

    @RequiresApi(16)
    public static class a {
        @DoNotInline
        public static Cursor a(ContentResolver contentResolver, Uri uri, String[] strArr, String str, String[] strArr2, String str2, Object obj) {
            return contentResolver.query(uri, strArr, str, strArr2, str2, (CancellationSignal) obj);
        }
    }

    @NonNull
    public static FontsContractCompat.FontFamilyResult a(@NonNull Context context, @NonNull FontRequest fontRequest, @Nullable CancellationSignal cancellationSignal) throws Throwable {
        Cursor cursorA;
        int i;
        Uri uriWithAppendedId;
        int i2;
        boolean z;
        ProviderInfo providerInfoB = b(context.getPackageManager(), fontRequest, context.getResources());
        int i3 = 1;
        if (providerInfoB == null) {
            return FontsContractCompat.FontFamilyResult.create(1, null);
        }
        String str = providerInfoB.authority;
        ArrayList arrayList = new ArrayList();
        Uri uriBuild = new Uri.Builder().scheme(FirebaseAnalytics.Param.CONTENT).authority(str).build();
        Uri uriBuild2 = new Uri.Builder().scheme(FirebaseAnalytics.Param.CONTENT).authority(str).appendPath(np.COL_BOOK_FILE).build();
        try {
            String[] strArr = {"_id", FontsContractCompat.Columns.FILE_ID, FontsContractCompat.Columns.TTC_INDEX, FontsContractCompat.Columns.VARIATION_SETTINGS, FontsContractCompat.Columns.WEIGHT, FontsContractCompat.Columns.ITALIC, FontsContractCompat.Columns.RESULT_CODE};
            ContentResolver contentResolver = context.getContentResolver();
            cursorA = Build.VERSION.SDK_INT > 16 ? a.a(contentResolver, uriBuild, strArr, "query = ?", new String[]{fontRequest.getQuery()}, null, cancellationSignal) : contentResolver.query(uriBuild, strArr, "query = ?", new String[]{fontRequest.getQuery()}, null);
            if (cursorA != null) {
                try {
                    if (cursorA.getCount() > 0) {
                        int columnIndex = cursorA.getColumnIndex(FontsContractCompat.Columns.RESULT_CODE);
                        arrayList = new ArrayList();
                        int columnIndex2 = cursorA.getColumnIndex("_id");
                        int columnIndex3 = cursorA.getColumnIndex(FontsContractCompat.Columns.FILE_ID);
                        int columnIndex4 = cursorA.getColumnIndex(FontsContractCompat.Columns.TTC_INDEX);
                        int columnIndex5 = cursorA.getColumnIndex(FontsContractCompat.Columns.WEIGHT);
                        int columnIndex6 = cursorA.getColumnIndex(FontsContractCompat.Columns.ITALIC);
                        while (cursorA.moveToNext()) {
                            int i4 = columnIndex != -1 ? cursorA.getInt(columnIndex) : 0;
                            int i5 = columnIndex4 != -1 ? cursorA.getInt(columnIndex4) : 0;
                            if (columnIndex3 == -1) {
                                i = i4;
                                uriWithAppendedId = ContentUris.withAppendedId(uriBuild, cursorA.getLong(columnIndex2));
                            } else {
                                i = i4;
                                uriWithAppendedId = ContentUris.withAppendedId(uriBuild2, cursorA.getLong(columnIndex3));
                            }
                            int i6 = columnIndex5 != -1 ? cursorA.getInt(columnIndex5) : 400;
                            if (columnIndex6 == -1 || cursorA.getInt(columnIndex6) != i3) {
                                i2 = i;
                                z = false;
                            } else {
                                i2 = i;
                                z = true;
                            }
                            arrayList.add(FontsContractCompat.FontInfo.create(uriWithAppendedId, i5, i6, z, i2));
                            i3 = 1;
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    if (cursorA != null) {
                        cursorA.close();
                    }
                    throw th;
                }
            }
            if (cursorA != null) {
                cursorA.close();
            }
            return FontsContractCompat.FontFamilyResult.create(0, (FontsContractCompat.FontInfo[]) arrayList.toArray(new FontsContractCompat.FontInfo[0]));
        } catch (Throwable th2) {
            th = th2;
            cursorA = null;
        }
    }

    @Nullable
    @VisibleForTesting
    public static ProviderInfo b(@NonNull PackageManager packageManager, @NonNull FontRequest fontRequest, @Nullable Resources resources) throws PackageManager.NameNotFoundException {
        boolean z;
        String providerAuthority = fontRequest.getProviderAuthority();
        ProviderInfo providerInfoResolveContentProvider = packageManager.resolveContentProvider(providerAuthority, 0);
        if (providerInfoResolveContentProvider == null) {
            throw new PackageManager.NameNotFoundException(th3.a("No package found for authority: ", providerAuthority));
        }
        if (!providerInfoResolveContentProvider.packageName.equals(fontRequest.getProviderPackage())) {
            StringBuilder sbA = uh3.a("Found content provider ", providerAuthority, ", but package was not ");
            sbA.append(fontRequest.getProviderPackage());
            throw new PackageManager.NameNotFoundException(sbA.toString());
        }
        Signature[] signatureArr = packageManager.getPackageInfo(providerInfoResolveContentProvider.packageName, 64).signatures;
        ArrayList arrayList = new ArrayList();
        for (Signature signature : signatureArr) {
            arrayList.add(signature.toByteArray());
        }
        Collections.sort(arrayList, new Comparator() { // from class: x11
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                int length;
                int length2;
                byte[] bArr = (byte[]) obj;
                byte[] bArr2 = (byte[]) obj2;
                int i = d.a;
                if (bArr.length == bArr2.length) {
                    for (int i2 = 0; i2 < bArr.length; i2++) {
                        if (bArr[i2] != bArr2[i2]) {
                            length = bArr[i2];
                            length2 = bArr2[i2];
                        }
                    }
                    return 0;
                }
                length = bArr.length;
                length2 = bArr2.length;
                return length - length2;
            }
        });
        List<List<byte[]>> certificates = fontRequest.getCertificates() != null ? fontRequest.getCertificates() : FontResourcesParserCompat.readCerts(resources, fontRequest.getCertificatesArrayResId());
        for (int i = 0; i < certificates.size(); i++) {
            ArrayList arrayList2 = new ArrayList(certificates.get(i));
            Collections.sort(arrayList2, new Comparator() { // from class: x11
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    int length;
                    int length2;
                    byte[] bArr = (byte[]) obj;
                    byte[] bArr2 = (byte[]) obj2;
                    int i2 = d.a;
                    if (bArr.length == bArr2.length) {
                        for (int i22 = 0; i22 < bArr.length; i22++) {
                            if (bArr[i22] != bArr2[i22]) {
                                length = bArr[i22];
                                length2 = bArr2[i22];
                            }
                        }
                        return 0;
                    }
                    length = bArr.length;
                    length2 = bArr2.length;
                    return length - length2;
                }
            });
            if (arrayList.size() != arrayList2.size()) {
                z = false;
                break;
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (!Arrays.equals((byte[]) arrayList.get(i2), (byte[]) arrayList2.get(i2))) {
                    z = false;
                    break;
                }
            }
            z = true;
            if (z) {
                return providerInfoResolveContentProvider;
            }
        }
        return null;
    }
}
