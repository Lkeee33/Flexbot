package aws.smithy.kotlin.runtime.serde.xml;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: XmlToken.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class XmlTokenKt {
    public static final boolean isNotTerminal(XmlToken xmlToken, int i2) {
        return !isTerminal(xmlToken, i2);
    }

    public static /* synthetic */ boolean isNotTerminal$default(XmlToken xmlToken, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = 0;
        }
        return isNotTerminal(xmlToken, i2);
    }

    public static final boolean isTerminal(XmlToken xmlToken, int i2) {
        return xmlToken == null || Intrinsics.areEqual(xmlToken, XmlToken.EndDocument.INSTANCE) || xmlToken.getDepth() < i2;
    }

    public static /* synthetic */ boolean isTerminal$default(XmlToken xmlToken, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = 0;
        }
        return isTerminal(xmlToken, i2);
    }

    public static final boolean terminates(XmlToken xmlToken, XmlToken xmlToken2) {
        if (xmlToken == null || xmlToken2 == null || !(xmlToken instanceof XmlToken.EndElement) || !(xmlToken2 instanceof XmlToken.BeginElement)) {
            return false;
        }
        XmlToken.EndElement endElement = (XmlToken.EndElement) xmlToken;
        XmlToken.BeginElement beginElement = (XmlToken.BeginElement) xmlToken2;
        return endElement.depth == beginElement.depth && Intrinsics.areEqual(endElement.name, beginElement.name);
    }
}
