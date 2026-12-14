package com.google.android.play.core.splitinstall.testing;

import a.Q$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.presentation.reactnative.SandboxScenarioBroadcastReceiver;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Collections;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: compiled from: com.google.android.play:feature-delivery@@2.1.0 */
/* JADX INFO: loaded from: classes12.dex */
public final class zzaa {
    private static final com.google.android.play.core.splitinstall.internal.zzu zza = new com.google.android.play.core.splitinstall.internal.zzu("LocalTestingConfigParser");
    public final XmlPullParser zzb;
    public final zzu zzc = zzv.zzc();

    public zzaa(XmlPullParser xmlPullParser) {
        this.zzb = xmlPullParser;
    }

    public static zzv zza(File file) {
        File file2 = new File(file, "local_testing_config.xml");
        if (!file2.exists()) {
            return zzv.zza;
        }
        try {
            FileReader fileReader = new FileReader(file2);
            try {
                XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
                xmlPullParserNewPullParser.setInput(fileReader);
                zzaa zzaaVar = new zzaa(xmlPullParserNewPullParser);
                zzaaVar.zze("local-testing-config", new zzy(zzaaVar));
                zzu zzuVar = zzaaVar.zzc;
                zzuVar.zzb(Collections.unmodifiableMap(zzuVar.zzd()));
                zza zzaVar = (zza) zzuVar;
                if (zzaVar.zzb == null) {
                    throw new IllegalStateException("Missing required properties: splitInstallErrorCodeByModule");
                }
                zzc zzcVar = new zzc(zzaVar.zzb, zzaVar.zza);
                fileReader.close();
                return zzcVar;
            } catch (Throwable th) {
                try {
                    fileReader.close();
                } catch (Throwable th2) {
                    try {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    } catch (Exception unused) {
                    }
                }
                throw th;
            }
        } catch (IOException | RuntimeException | XmlPullParserException e2) {
            zza.zze("%s can not be parsed, using default. Error: %s", "local_testing_config.xml", e2.getMessage());
            return zzv.zza;
        }
    }

    public static /* synthetic */ void zzb(final zzaa zzaaVar) throws XmlPullParserException, IOException {
        int i2 = 0;
        while (true) {
            XmlPullParser xmlPullParser = zzaaVar.zzb;
            if (i2 >= xmlPullParser.getAttributeCount()) {
                zzaaVar.zze("split-install-error", new zzz() { // from class: com.google.android.play.core.splitinstall.testing.zzw
                    @Override // com.google.android.play.core.splitinstall.testing.zzz
                    public final void zza() throws XmlPullParserException {
                        zzaa.zzc(this.zza);
                    }
                });
                return;
            } else {
                if ("defaultErrorCode".equals(xmlPullParser.getAttributeName(i2))) {
                    zzaaVar.zzc.zza(com.google.android.play.core.splitinstall.model.zza.zza(xmlPullParser.getAttributeValue(i2)));
                }
                i2++;
            }
        }
    }

    public static /* synthetic */ void zzc(zzaa zzaaVar) throws XmlPullParserException {
        XmlPullParser xmlPullParser;
        int i2 = 0;
        String attributeValue = null;
        String attributeValue2 = null;
        while (true) {
            xmlPullParser = zzaaVar.zzb;
            if (i2 >= xmlPullParser.getAttributeCount()) {
                break;
            }
            if (SandboxScenarioBroadcastReceiver.EXTRA_MODULE.equals(xmlPullParser.getAttributeName(i2))) {
                attributeValue = xmlPullParser.getAttributeValue(i2);
            }
            if ("errorCode".equals(xmlPullParser.getAttributeName(i2))) {
                attributeValue2 = xmlPullParser.getAttributeValue(i2);
            }
            i2++;
        }
        if (attributeValue == null || attributeValue2 == null) {
            throw new XmlPullParserException("'split-install-error' element does not contain 'module'/'errorCode' attributes.", xmlPullParser, null);
        }
        zzaaVar.zzc.zzd().put(attributeValue, Integer.valueOf(com.google.android.play.core.splitinstall.model.zza.zza(attributeValue2)));
        while (xmlPullParser.next() != 3) {
        }
    }

    public final void zze(String str, zzz zzzVar) throws XmlPullParserException, IOException {
        while (true) {
            XmlPullParser xmlPullParser = this.zzb;
            int next = xmlPullParser.next();
            if (next == 3 || next == 1) {
                return;
            }
            if (xmlPullParser.getEventType() == 2) {
                if (!xmlPullParser.getName().equals(str)) {
                    throw new XmlPullParserException(Q$$ExternalSyntheticOutline0.m("Expected '", str, "' tag but found '", xmlPullParser.getName(), "'."), xmlPullParser, null);
                }
                zzzVar.zza();
            }
        }
    }
}
