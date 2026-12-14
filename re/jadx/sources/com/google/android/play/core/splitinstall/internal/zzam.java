package com.google.android.play.core.splitinstall.internal;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.res.AssetManager;
import android.content.res.XmlResourceParser;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: com.google.android.play:feature-delivery@@2.1.0 */
/* JADX INFO: loaded from: classes12.dex */
public final class zzam {
    public final com.google.android.play.core.splitcompat.zze zza;
    public final Context zzc;
    public final zzal zzd;

    @Nullable
    public PackageInfo zze;

    public zzam(Context context, com.google.android.play.core.splitcompat.zze zzeVar) {
        zzal zzalVar = new zzal();
        this.zza = zzeVar;
        this.zzc = context;
        this.zzd = zzalVar;
    }

    @Nullable
    private static X509Certificate zze(Signature signature) {
        try {
            return (X509Certificate) CertificateFactory.getInstance("X509").generateCertificate(new ByteArrayInputStream(signature.toByteArray()));
        } catch (CertificateException e2) {
            Log.e("SplitCompat", "Cannot decode certificate.", e2);
            return null;
        }
    }

    public final boolean zza(File[] fileArr) throws XmlPullParserException, IOException {
        PackageInfo packageInfo;
        long j2;
        Context context = this.zzc;
        if (this.zze == null) {
            try {
                this.zze = context.getPackageManager().getPackageInfo(context.getPackageName(), 64);
            } catch (PackageManager.NameNotFoundException unused) {
                packageInfo = null;
            }
        }
        packageInfo = this.zze;
        long longVersionCode = packageInfo.getLongVersionCode();
        AssetManager assetManager = (AssetManager) zzbk.zzc(AssetManager.class);
        int length = fileArr.length;
        do {
            length--;
            if (length < 0) {
                return true;
            }
            XmlResourceParser xmlResourceParserOpenXmlResourceParser = assetManager.openXmlResourceParser(com.google.android.play.core.splitcompat.zza.zzc(assetManager, fileArr[length]), "AndroidManifest.xml");
            zzal zzalVar = this.zzd;
            zzalVar.zzb = xmlResourceParserOpenXmlResourceParser;
            if (xmlResourceParserOpenXmlResourceParser == null) {
                throw new XmlPullParserException("Manifest file needs to be loaded before parsing.");
            }
            while (true) {
                int next = zzalVar.zzb.next();
                if (next != 2) {
                    if (next != 1) {
                    }
                }
                throw new XmlPullParserException("Couldn't find manifest entry at top-level.");
            }
            if (!zzalVar.zzb.getName().equals("manifest")) {
                throw new XmlPullParserException("Couldn't find manifest entry at top-level.");
            }
            String attributeValue = zzalVar.zzb.getAttributeValue("http://schemas.android.com/apk/res/android", "versionCode");
            String attributeValue2 = zzalVar.zzb.getAttributeValue("http://schemas.android.com/apk/res/android", "versionCodeMajor");
            if (attributeValue == null) {
                throw new XmlPullParserException("Manifest entry doesn't contain 'versionCode' attribute.");
            }
            try {
                int i2 = Integer.parseInt(attributeValue);
                if (attributeValue2 == null) {
                    j2 = i2;
                } else {
                    try {
                        j2 = (((long) Integer.parseInt(attributeValue2)) << 32) | (((long) i2) & 4294967295L);
                    } catch (NumberFormatException e2) {
                        throw new XmlPullParserException(TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("Couldn't parse versionCodeMajor to int: ", e2.getMessage()));
                    }
                }
            } catch (NumberFormatException e3) {
                throw new XmlPullParserException(TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("Couldn't parse versionCode to int: ", e3.getMessage()));
            }
        } while (longVersionCode == j2);
        return false;
    }

    public final boolean zzc(File[] fileArr) throws Throwable {
        PackageInfo packageInfo;
        String absolutePath;
        Context context = this.zzc;
        ArrayList<X509Certificate> arrayList = null;
        if (this.zze == null) {
            try {
                this.zze = context.getPackageManager().getPackageInfo(context.getPackageName(), 64);
            } catch (PackageManager.NameNotFoundException unused) {
                packageInfo = null;
            }
        }
        packageInfo = this.zze;
        if (packageInfo != null && packageInfo.signatures != null) {
            arrayList = new ArrayList();
            for (Signature signature : packageInfo.signatures) {
                X509Certificate x509CertificateZze = zze(signature);
                if (x509CertificateZze != null) {
                    arrayList.add(x509CertificateZze);
                }
            }
        }
        if (arrayList == null || arrayList.isEmpty()) {
            Log.e("SplitCompat", "No app certificates found.");
            return false;
        }
        int length = fileArr.length;
        while (true) {
            length--;
            if (length < 0) {
                return true;
            }
            try {
                absolutePath = fileArr[length].getAbsolutePath();
                try {
                    X509Certificate[][] x509CertificateArrZza = zzi.zza(absolutePath);
                    if (x509CertificateArrZza == null || x509CertificateArrZza.length == 0 || x509CertificateArrZza[0].length == 0) {
                        break;
                    }
                    if (arrayList.isEmpty()) {
                        Log.e("SplitCompat", "No certificates found for app.");
                    } else {
                        for (X509Certificate x509Certificate : arrayList) {
                            int length2 = x509CertificateArrZza.length;
                            int i2 = 0;
                            while (true) {
                                if (i2 >= length2) {
                                    Log.i("SplitCompat", "There's an app certificate that doesn't sign the split.");
                                } else if (!x509CertificateArrZza[i2][0].equals(x509Certificate)) {
                                    i2++;
                                }
                            }
                        }
                    }
                } catch (Exception e2) {
                    Log.e("SplitCompat", "Downloaded split " + absolutePath + " is not signed.", e2);
                }
                Log.e("SplitCompat", "Split verification failure.");
                return false;
            } catch (Exception e3) {
                Log.e("SplitCompat", "Split verification error.", e3);
                return false;
            }
        }
        Log.e("SplitCompat", "Downloaded split " + absolutePath + " is not signed.");
        Log.e("SplitCompat", "Split verification failure.");
        return false;
    }
}
