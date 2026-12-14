package aws.sdk.kotlin.runtime.auth.credentials.internal.sts.serde;

import aws.smithy.kotlin.runtime.serde.DeserializationException;
import aws.smithy.kotlin.runtime.serde.xml.XmlTagReader;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: XmlErrorUtils.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class XmlErrorUtilsKt {
    public static final XmlTagReader unwrapWrappedXmlErrorResponse(XmlTagReader root) {
        Intrinsics.checkNotNullParameter(root, "root");
        if (!Intrinsics.areEqual(root.getTagName(), "ErrorResponse")) {
            throw new DeserializationException("invalid root, expected <ErrorResponse>; found `" + root.tag + '`');
        }
        XmlTagReader xmlTagReaderNextTag = root.nextTag();
        if (xmlTagReaderNextTag != null && Intrinsics.areEqual(xmlTagReaderNextTag.getTagName(), "Error")) {
            return xmlTagReaderNextTag;
        }
        StringBuilder sb = new StringBuilder("invalid error, expected <Error>; found `");
        sb.append(xmlTagReaderNextTag != null ? xmlTagReaderNextTag.tag : null);
        sb.append('`');
        throw new DeserializationException(sb.toString());
    }
}
