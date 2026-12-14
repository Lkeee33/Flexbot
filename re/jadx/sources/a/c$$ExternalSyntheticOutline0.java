package a;

import androidx.activity.result.ActivityResultCallback;
import com.withpersona.sdk2.inquiry.nfc.PassportNfcReaderLauncherModuleKt;
import com.withpersona.sdk2.inquiry.nfc.PassportNfcReaderOutput;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c$$ExternalSyntheticOutline0 implements ActivityResultCallback {
    public static int m(int i2, int i3, String str) {
        return (str.hashCode() + i2) * i3;
    }

    public static String m(Class cls, StringBuilder sb, String str) {
        sb.append(cls.getName());
        sb.append(str);
        return sb.toString();
    }

    @Override // androidx.activity.result.ActivityResultCallback
    public void onActivityResult(Object obj) {
        PassportNfcReaderLauncherModuleKt.createPassportNfcReaderLauncher$lambda$0((PassportNfcReaderOutput) obj);
    }
}
