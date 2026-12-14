package aws.smithy.kotlin.runtime.serde.xml;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: XmlStreamReader.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface XmlStreamReader {

    /* JADX INFO: compiled from: XmlStreamReader.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Laws/smithy/kotlin/runtime/serde/xml/XmlStreamReader$SubtreeStartDepth;", "", "<init>", "(Ljava/lang/String;I)V", "CURRENT", "CHILD", "serde-xml"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum SubtreeStartDepth {
        CURRENT,
        CHILD;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<SubtreeStartDepth> getEntries() {
            return $ENTRIES;
        }
    }

    static /* synthetic */ XmlToken peek$default(XmlStreamReader xmlStreamReader, int i2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: peek");
        }
        if ((i3 & 1) != 0) {
            i2 = 1;
        }
        return xmlStreamReader.peek(i2);
    }

    static /* synthetic */ XmlStreamReader subTreeReader$default(XmlStreamReader xmlStreamReader, SubtreeStartDepth subtreeStartDepth, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: subTreeReader");
        }
        if ((i2 & 1) != 0) {
            subtreeStartDepth = SubtreeStartDepth.CHILD;
        }
        return xmlStreamReader.subTreeReader(subtreeStartDepth);
    }

    XmlToken getLastToken();

    XmlToken nextToken();

    XmlToken peek(int i2);

    XmlStreamReader subTreeReader(SubtreeStartDepth subtreeStartDepth);
}
