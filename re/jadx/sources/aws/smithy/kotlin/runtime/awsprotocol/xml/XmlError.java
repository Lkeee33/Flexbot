package aws.smithy.kotlin.runtime.awsprotocol.xml;

import androidx.appcompat.app.TwilightCalculator$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RestXmlErrorDeserializer.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class XmlError {
    public final String code;
    public final String message;
    public final String requestId;

    public XmlError(String str, String str2, String str3) {
        this.requestId = str;
        this.code = str2;
        this.message = str3;
    }

    public static XmlError copy$default(XmlError xmlError, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = xmlError.requestId;
        }
        if ((i2 & 2) != 0) {
            str2 = xmlError.code;
        }
        if ((i2 & 4) != 0) {
            str3 = xmlError.message;
        }
        xmlError.getClass();
        return new XmlError(str, str2, str3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XmlError)) {
            return false;
        }
        XmlError xmlError = (XmlError) obj;
        return Intrinsics.areEqual(this.requestId, xmlError.requestId) && Intrinsics.areEqual(this.code, xmlError.code) && Intrinsics.areEqual(this.message, xmlError.message);
    }

    public final int hashCode() {
        String str = this.requestId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.code;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.message;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("XmlError(requestId=");
        sb.append(this.requestId);
        sb.append(", code=");
        sb.append(this.code);
        sb.append(", message=");
        return TwilightCalculator$$ExternalSyntheticOutline0.m(')', this.message, sb);
    }
}
