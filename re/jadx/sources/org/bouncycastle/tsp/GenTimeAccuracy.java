package org.bouncycastle.tsp;

import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazonaws.services.s3.model.InstructionFileId;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.tsp.Accuracy;
import org.webrtc.WebrtcBuildVersion;

/* JADX INFO: loaded from: classes21.dex */
public class GenTimeAccuracy {
    private Accuracy accuracy;

    public GenTimeAccuracy(Accuracy accuracy) {
        this.accuracy = accuracy;
    }

    private String format(int i2) {
        String str;
        if (i2 < 10) {
            str = "00";
        } else {
            if (i2 >= 100) {
                return Integer.toString(i2);
            }
            str = WebrtcBuildVersion.maint_version;
        }
        return j$a$$ExternalSyntheticOutline1.m(i2, str);
    }

    private int getTimeComponent(ASN1Integer aSN1Integer) {
        if (aSN1Integer != null) {
            return aSN1Integer.intValueExact();
        }
        return 0;
    }

    public int getMicros() {
        return getTimeComponent(this.accuracy.getMicros());
    }

    public int getMillis() {
        return getTimeComponent(this.accuracy.getMillis());
    }

    public int getSeconds() {
        return getTimeComponent(this.accuracy.getSeconds());
    }

    public String toString() {
        return getSeconds() + InstructionFileId.DOT + format(getMillis()) + format(getMicros());
    }
}
