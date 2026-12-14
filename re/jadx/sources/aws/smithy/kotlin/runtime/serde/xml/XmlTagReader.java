package aws.smithy.kotlin.runtime.serde.xml;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: XmlTagReader.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class XmlTagReader {
    public boolean closed;
    public XmlTagReader lastEmitted;
    public final XmlStreamReader reader;
    public final XmlToken.BeginElement tag;

    public XmlTagReader(XmlToken.BeginElement tag, XmlStreamReader reader) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.tag = tag;
        this.reader = reader;
    }

    public final void drop() {
        while (nextToken() != null) {
        }
    }

    public final String getTagName() {
        return this.tag.name.toString();
    }

    public final XmlTagReader nextTag() {
        XmlTagReader xmlTagReader = this.lastEmitted;
        if (xmlTagReader != null) {
            xmlTagReader.drop();
        }
        XmlToken xmlTokenNextToken = nextToken();
        while (xmlTokenNextToken != null && !(xmlTokenNextToken instanceof XmlToken.BeginElement)) {
            xmlTokenNextToken = nextToken();
        }
        XmlToken.BeginElement beginElement = xmlTokenNextToken instanceof XmlToken.BeginElement ? (XmlToken.BeginElement) xmlTokenNextToken : null;
        XmlTagReader xmlTagReaderTagReader = beginElement != null ? XmlTagReaderKt.tagReader(beginElement, this.reader) : null;
        this.lastEmitted = xmlTagReaderTagReader;
        return xmlTagReaderTagReader;
    }

    public final XmlToken nextToken() {
        if (this.closed) {
            return null;
        }
        XmlStreamReader xmlStreamReader = this.reader;
        if (!XmlTokenKt.terminates(XmlStreamReader.peek$default(xmlStreamReader, 0, 1, null), this.tag)) {
            return xmlStreamReader.nextToken();
        }
        xmlStreamReader.nextToken();
        this.closed = true;
        return null;
    }
}
