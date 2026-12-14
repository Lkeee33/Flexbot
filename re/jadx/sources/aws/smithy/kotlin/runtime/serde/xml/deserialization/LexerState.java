package aws.smithy.kotlin.runtime.serde.xml.deserialization;

import androidx.media3.common.audio.DefaultGainProvider$$ExternalSyntheticLambda0;
import aws.smithy.kotlin.runtime.serde.xml.XmlToken;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LexerState.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Laws/smithy/kotlin/runtime/serde/xml/deserialization/LexerState;", "", "<init>", "()V", "Initial", "BeforeRootTag", "Tag", "EndOfDocument", "Laws/smithy/kotlin/runtime/serde/xml/deserialization/LexerState$BeforeRootTag;", "Laws/smithy/kotlin/runtime/serde/xml/deserialization/LexerState$EndOfDocument;", "Laws/smithy/kotlin/runtime/serde/xml/deserialization/LexerState$Initial;", "Laws/smithy/kotlin/runtime/serde/xml/deserialization/LexerState$Tag;", "serde-xml"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class LexerState {

    /* JADX INFO: compiled from: LexerState.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Laws/smithy/kotlin/runtime/serde/xml/deserialization/LexerState$BeforeRootTag;", "Laws/smithy/kotlin/runtime/serde/xml/deserialization/LexerState;", "<init>", "()V", "depth", "", "getDepth", "()I", "serde-xml"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class BeforeRootTag extends LexerState {
        public static final BeforeRootTag INSTANCE = new BeforeRootTag();
        private static final int depth = 0;

        private BeforeRootTag() {
            super(0);
        }

        @Override // aws.smithy.kotlin.runtime.serde.xml.deserialization.LexerState
        public final int getDepth() {
            throw null;
        }
    }

    /* JADX INFO: compiled from: LexerState.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Laws/smithy/kotlin/runtime/serde/xml/deserialization/LexerState$EndOfDocument;", "Laws/smithy/kotlin/runtime/serde/xml/deserialization/LexerState;", "<init>", "()V", "depth", "", "getDepth", "()I", "serde-xml"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class EndOfDocument extends LexerState {
        public static final EndOfDocument INSTANCE = new EndOfDocument();
        private static final int depth = 0;

        private EndOfDocument() {
            super(0);
        }

        @Override // aws.smithy.kotlin.runtime.serde.xml.deserialization.LexerState
        public final int getDepth() {
            throw null;
        }
    }

    /* JADX INFO: compiled from: LexerState.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Laws/smithy/kotlin/runtime/serde/xml/deserialization/LexerState$Initial;", "Laws/smithy/kotlin/runtime/serde/xml/deserialization/LexerState;", "<init>", "()V", "depth", "", "getDepth", "()I", "serde-xml"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Initial extends LexerState {
        public static final Initial INSTANCE = new Initial();
        private static final int depth = 0;

        private Initial() {
            super(0);
        }

        @Override // aws.smithy.kotlin.runtime.serde.xml.deserialization.LexerState
        public final int getDepth() {
            throw null;
        }
    }

    /* JADX INFO: compiled from: LexerState.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Laws/smithy/kotlin/runtime/serde/xml/deserialization/LexerState$Tag;", "Laws/smithy/kotlin/runtime/serde/xml/deserialization/LexerState;", "<init>", "()V", "OpenTag", "EmptyTag", "Laws/smithy/kotlin/runtime/serde/xml/deserialization/LexerState$Tag$EmptyTag;", "Laws/smithy/kotlin/runtime/serde/xml/deserialization/LexerState$Tag$OpenTag;", "serde-xml"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class Tag extends LexerState {

        /* JADX INFO: compiled from: LexerState.kt */
        public static final class EmptyTag extends Tag {
            public final int depth;
            public final XmlToken.QualifiedName name;
            public final OpenTag parent;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public EmptyTag(XmlToken.QualifiedName name, OpenTag openTag) {
                super(0);
                Intrinsics.checkNotNullParameter(name, "name");
                this.name = name;
                this.parent = openTag;
                this.depth = (openTag != null ? openTag.depth : 0) + 1;
            }

            public static EmptyTag copy$default(EmptyTag emptyTag, XmlToken.QualifiedName name, OpenTag openTag, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    name = emptyTag.name;
                }
                if ((i2 & 2) != 0) {
                    openTag = emptyTag.parent;
                }
                emptyTag.getClass();
                Intrinsics.checkNotNullParameter(name, "name");
                return new EmptyTag(name, openTag);
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof EmptyTag)) {
                    return false;
                }
                EmptyTag emptyTag = (EmptyTag) obj;
                return Intrinsics.areEqual(this.name, emptyTag.name) && Intrinsics.areEqual(this.parent, emptyTag.parent);
            }

            @Override // aws.smithy.kotlin.runtime.serde.xml.deserialization.LexerState
            public final int getDepth() {
                return this.depth;
            }

            public final int hashCode() {
                int iHashCode = this.name.hashCode() * 31;
                OpenTag openTag = this.parent;
                return iHashCode + (openTag == null ? 0 : openTag.hashCode());
            }

            public final String toString() {
                return "EmptyTag(name=" + this.name + ", parent=" + this.parent + ')';
            }
        }

        /* JADX INFO: compiled from: LexerState.kt */
        public static final class OpenTag extends Tag {
            public final int depth;
            public final XmlToken.QualifiedName name;
            public final OpenTag parent;
            public final boolean seenChildren;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OpenTag(XmlToken.QualifiedName name, OpenTag openTag, boolean z2) {
                super(0);
                Intrinsics.checkNotNullParameter(name, "name");
                this.name = name;
                this.parent = openTag;
                this.seenChildren = z2;
                this.depth = (openTag != null ? openTag.depth : 0) + 1;
            }

            public static OpenTag copy$default(OpenTag openTag, XmlToken.QualifiedName name, OpenTag openTag2, boolean z2, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    name = openTag.name;
                }
                if ((i2 & 2) != 0) {
                    openTag2 = openTag.parent;
                }
                if ((i2 & 4) != 0) {
                    z2 = openTag.seenChildren;
                }
                openTag.getClass();
                Intrinsics.checkNotNullParameter(name, "name");
                return new OpenTag(name, openTag2, z2);
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof OpenTag)) {
                    return false;
                }
                OpenTag openTag = (OpenTag) obj;
                return Intrinsics.areEqual(this.name, openTag.name) && Intrinsics.areEqual(this.parent, openTag.parent) && this.seenChildren == openTag.seenChildren;
            }

            @Override // aws.smithy.kotlin.runtime.serde.xml.deserialization.LexerState
            public final int getDepth() {
                return this.depth;
            }

            public final int hashCode() {
                int iHashCode = this.name.hashCode() * 31;
                OpenTag openTag = this.parent;
                return Boolean.hashCode(this.seenChildren) + ((iHashCode + (openTag == null ? 0 : openTag.hashCode())) * 31);
            }

            public final String toString() {
                StringBuilder sb = new StringBuilder("OpenTag(name=");
                sb.append(this.name);
                sb.append(", parent=");
                sb.append(this.parent);
                sb.append(", seenChildren=");
                return DefaultGainProvider$$ExternalSyntheticLambda0.m(')', sb, this.seenChildren);
            }
        }

        private Tag() {
            super(0);
        }

        public /* synthetic */ Tag(int i2) {
            this();
        }
    }

    private LexerState() {
    }

    public /* synthetic */ LexerState(int i2) {
        this();
    }

    public abstract int getDepth();
}
