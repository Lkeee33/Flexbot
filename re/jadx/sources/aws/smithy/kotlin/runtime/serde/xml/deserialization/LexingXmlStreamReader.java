package aws.smithy.kotlin.runtime.serde.xml.deserialization;

import aws.smithy.kotlin.runtime.serde.xml.XmlStreamReader;
import aws.smithy.kotlin.runtime.serde.xml.XmlToken;
import aws.smithy.kotlin.runtime.serde.xml.XmlTokenKt;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LexingXmlStreamReader.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class LexingXmlStreamReader implements XmlStreamReader {
    public XmlToken lastToken;
    public final ArrayDeque<XmlToken> peekQueue;
    public final XmlLexer source;

    public LexingXmlStreamReader(XmlLexer source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.source = source;
        this.peekQueue = new ArrayDeque<>();
    }

    @Override // aws.smithy.kotlin.runtime.serde.xml.XmlStreamReader
    public final XmlToken getLastToken() {
        return this.lastToken;
    }

    @Override // aws.smithy.kotlin.runtime.serde.xml.XmlStreamReader
    public final XmlToken nextToken() {
        XmlToken xmlTokenRemoveFirstOrNull = this.peekQueue.removeFirstOrNull();
        if (xmlTokenRemoveFirstOrNull == null) {
            xmlTokenRemoveFirstOrNull = this.source.parseNext();
        }
        this.lastToken = xmlTokenRemoveFirstOrNull;
        return xmlTokenRemoveFirstOrNull;
    }

    @Override // aws.smithy.kotlin.runtime.serde.xml.XmlStreamReader
    public final XmlToken peek(int i2) {
        ArrayDeque<XmlToken> arrayDeque;
        while (true) {
            arrayDeque = this.peekQueue;
            if (i2 <= arrayDeque.size()) {
                break;
            }
            XmlLexer xmlLexer = this.source;
            if (Intrinsics.areEqual(xmlLexer.state, LexerState.EndOfDocument.INSTANCE)) {
                break;
            }
            XmlToken next = xmlLexer.parseNext();
            Intrinsics.checkNotNull(next);
            arrayDeque.addLast(next);
        }
        return (XmlToken) LexingXmlStreamReaderKt.getOrNull(arrayDeque, i2 - 1);
    }

    @Override // aws.smithy.kotlin.runtime.serde.xml.XmlStreamReader
    public final XmlStreamReader subTreeReader(XmlStreamReader.SubtreeStartDepth subtreeStartDepth) {
        Intrinsics.checkNotNullParameter(subtreeStartDepth, "subtreeStartDepth");
        if (!XmlTokenKt.terminates(peek(1), this.lastToken)) {
            return new ChildXmlStreamReader(this, subtreeStartDepth);
        }
        nextToken();
        return new EmptyXmlStreamReader(this);
    }
}
