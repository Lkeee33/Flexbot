package aws.smithy.kotlin.runtime.serde.xml;

import androidx.appcompat.app.TwilightCalculator$$ExternalSyntheticOutline0;
import androidx.collection.DoubleList$$ExternalSyntheticOutline0;
import androidx.collection.SieveCache$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: XmlToken.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0007\u0004\u0005\u0006\u0007\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\u000b\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Laws/smithy/kotlin/runtime/serde/xml/XmlToken;", "", "<init>", "()V", "Namespace", "QualifiedName", "BeginElement", "EndElement", "Text", "StartDocument", "EndDocument", "Laws/smithy/kotlin/runtime/serde/xml/XmlToken$BeginElement;", "Laws/smithy/kotlin/runtime/serde/xml/XmlToken$EndDocument;", "Laws/smithy/kotlin/runtime/serde/xml/XmlToken$EndElement;", "Laws/smithy/kotlin/runtime/serde/xml/XmlToken$StartDocument;", "Laws/smithy/kotlin/runtime/serde/xml/XmlToken$Text;", "serde-xml"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class XmlToken {

    /* JADX INFO: compiled from: XmlToken.kt */
    public static final class BeginElement extends XmlToken {
        public final Map<QualifiedName, String> attributes;
        public final int depth;
        public final QualifiedName name;
        public final List<Namespace> nsDeclarations;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BeginElement(int i2, QualifiedName name, Map<QualifiedName, String> attributes, List<Namespace> nsDeclarations) {
            super(0);
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(attributes, "attributes");
            Intrinsics.checkNotNullParameter(nsDeclarations, "nsDeclarations");
            this.depth = i2;
            this.name = name;
            this.attributes = attributes;
            this.nsDeclarations = nsDeclarations;
        }

        public static BeginElement copy$default(BeginElement beginElement, int i2, QualifiedName name, Map attributes, List nsDeclarations, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i2 = beginElement.depth;
            }
            if ((i3 & 2) != 0) {
                name = beginElement.name;
            }
            if ((i3 & 4) != 0) {
                attributes = beginElement.attributes;
            }
            if ((i3 & 8) != 0) {
                nsDeclarations = beginElement.nsDeclarations;
            }
            beginElement.getClass();
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(attributes, "attributes");
            Intrinsics.checkNotNullParameter(nsDeclarations, "nsDeclarations");
            return new BeginElement(i2, name, attributes, nsDeclarations);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof BeginElement)) {
                return false;
            }
            BeginElement beginElement = (BeginElement) obj;
            return this.depth == beginElement.depth && Intrinsics.areEqual(this.name, beginElement.name) && Intrinsics.areEqual(this.attributes, beginElement.attributes) && Intrinsics.areEqual(this.nsDeclarations, beginElement.nsDeclarations);
        }

        @Override // aws.smithy.kotlin.runtime.serde.xml.XmlToken
        public final int getDepth() {
            return this.depth;
        }

        public final int hashCode() {
            return this.nsDeclarations.hashCode() + DoubleList$$ExternalSyntheticOutline0.m(this.attributes, (this.name.hashCode() + (Integer.hashCode(this.depth) * 31)) * 31, 31);
        }

        @Override // aws.smithy.kotlin.runtime.serde.xml.XmlToken
        public final String toString() {
            StringBuilder sb = new StringBuilder("<");
            sb.append(this.name);
            sb.append(" (");
            return ExifInterface$$ExternalSyntheticOutline0.m(")>", this.depth, sb);
        }
    }

    /* JADX INFO: compiled from: XmlToken.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/smithy/kotlin/runtime/serde/xml/XmlToken$EndDocument;", "Laws/smithy/kotlin/runtime/serde/xml/XmlToken;", "<init>", "()V", "serde-xml"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class EndDocument extends XmlToken {
        public static final EndDocument INSTANCE = new EndDocument();

        private EndDocument() {
            super(0);
        }

        @Override // aws.smithy.kotlin.runtime.serde.xml.XmlToken
        public final int getDepth() {
            return 0;
        }
    }

    /* JADX INFO: compiled from: XmlToken.kt */
    public static final class EndElement extends XmlToken {
        public final int depth;
        public final QualifiedName name;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EndElement(int i2, QualifiedName name) {
            super(0);
            Intrinsics.checkNotNullParameter(name, "name");
            this.depth = i2;
            this.name = name;
        }

        public static EndElement copy$default(EndElement endElement, int i2, QualifiedName name, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i2 = endElement.depth;
            }
            if ((i3 & 2) != 0) {
                name = endElement.name;
            }
            endElement.getClass();
            Intrinsics.checkNotNullParameter(name, "name");
            return new EndElement(i2, name);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof EndElement)) {
                return false;
            }
            EndElement endElement = (EndElement) obj;
            return this.depth == endElement.depth && Intrinsics.areEqual(this.name, endElement.name);
        }

        @Override // aws.smithy.kotlin.runtime.serde.xml.XmlToken
        public final int getDepth() {
            return this.depth;
        }

        public final int hashCode() {
            return this.name.hashCode() + (Integer.hashCode(this.depth) * 31);
        }

        @Override // aws.smithy.kotlin.runtime.serde.xml.XmlToken
        public final String toString() {
            StringBuilder sb = new StringBuilder("</");
            sb.append(this.name);
            sb.append("> (");
            return SieveCache$$ExternalSyntheticOutline0.m(sb, this.depth, ')');
        }
    }

    /* JADX INFO: compiled from: XmlToken.kt */
    public static final class Namespace {
        public final String prefix;
        public final String uri;

        public Namespace(String uri, String str) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            this.uri = uri;
            this.prefix = str;
        }

        public static Namespace copy$default(Namespace namespace, String uri, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                uri = namespace.uri;
            }
            if ((i2 & 2) != 0) {
                str = namespace.prefix;
            }
            namespace.getClass();
            Intrinsics.checkNotNullParameter(uri, "uri");
            return new Namespace(uri, str);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Namespace)) {
                return false;
            }
            Namespace namespace = (Namespace) obj;
            return Intrinsics.areEqual(this.uri, namespace.uri) && Intrinsics.areEqual(this.prefix, namespace.prefix);
        }

        public final int hashCode() {
            int iHashCode = this.uri.hashCode() * 31;
            String str = this.prefix;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("Namespace(uri=");
            sb.append(this.uri);
            sb.append(", prefix=");
            return TwilightCalculator$$ExternalSyntheticOutline0.m(')', this.prefix, sb);
        }
    }

    /* JADX INFO: compiled from: XmlToken.kt */
    public static final class QualifiedName {
        public static final Companion Companion = new Companion(0);
        public final String local;
        public final String prefix;

        /* JADX INFO: compiled from: XmlToken.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/smithy/kotlin/runtime/serde/xml/XmlToken$QualifiedName$Companion;", "", "<init>", "()V", "serde-xml"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(int i2) {
                this();
            }
        }

        public QualifiedName(String local, String str) {
            Intrinsics.checkNotNullParameter(local, "local");
            this.local = local;
            this.prefix = str;
        }

        public static QualifiedName copy$default(QualifiedName qualifiedName, String local, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                local = qualifiedName.local;
            }
            if ((i2 & 2) != 0) {
                str = qualifiedName.prefix;
            }
            qualifiedName.getClass();
            Intrinsics.checkNotNullParameter(local, "local");
            return new QualifiedName(local, str);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof QualifiedName)) {
                return false;
            }
            QualifiedName qualifiedName = (QualifiedName) obj;
            return Intrinsics.areEqual(this.local, qualifiedName.local) && Intrinsics.areEqual(this.prefix, qualifiedName.prefix);
        }

        public final int hashCode() {
            int iHashCode = this.local.hashCode() * 31;
            String str = this.prefix;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public final String toString() {
            String str = this.local;
            String str2 = this.prefix;
            if (str2 == null) {
                return str;
            }
            return str2 + AbstractJsonLexerKt.COLON + str;
        }
    }

    /* JADX INFO: compiled from: XmlToken.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Laws/smithy/kotlin/runtime/serde/xml/XmlToken$StartDocument;", "Laws/smithy/kotlin/runtime/serde/xml/XmlToken;", "<init>", "()V", "depth", "", "getDepth", "()I", "serde-xml"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class StartDocument extends XmlToken {
        public static final StartDocument INSTANCE = new StartDocument();
        private static final int depth = 0;

        private StartDocument() {
            super(0);
        }

        @Override // aws.smithy.kotlin.runtime.serde.xml.XmlToken
        public final int getDepth() {
            return depth;
        }
    }

    /* JADX INFO: compiled from: XmlToken.kt */
    public static final class Text extends XmlToken {
        public final int depth;
        public final String value;

        public Text(int i2, String str) {
            super(0);
            this.depth = i2;
            this.value = str;
        }

        public static Text copy$default(Text text, int i2, String str, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i2 = text.depth;
            }
            if ((i3 & 2) != 0) {
                str = text.value;
            }
            text.getClass();
            return new Text(i2, str);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Text)) {
                return false;
            }
            Text text = (Text) obj;
            return this.depth == text.depth && Intrinsics.areEqual(this.value, text.value);
        }

        @Override // aws.smithy.kotlin.runtime.serde.xml.XmlToken
        public final int getDepth() {
            return this.depth;
        }

        public final int hashCode() {
            int iHashCode = Integer.hashCode(this.depth) * 31;
            String str = this.value;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @Override // aws.smithy.kotlin.runtime.serde.xml.XmlToken
        public final String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(this.value);
            sb.append(" (");
            return SieveCache$$ExternalSyntheticOutline0.m(sb, this.depth, ')');
        }
    }

    private XmlToken() {
    }

    public /* synthetic */ XmlToken(int i2) {
        this();
    }

    public abstract int getDepth();

    public String toString() {
        if (this instanceof BeginElement) {
            return "<" + ((BeginElement) this).name + '>';
        }
        if (this instanceof EndElement) {
            return "</" + ((EndElement) this).name + '>';
        }
        if (this instanceof Text) {
            return String.valueOf(((Text) this).value);
        }
        if (Intrinsics.areEqual(this, StartDocument.INSTANCE)) {
            return "[StartDocument]";
        }
        if (Intrinsics.areEqual(this, EndDocument.INSTANCE)) {
            return "[EndDocument]";
        }
        throw new NoWhenBranchMatchedException();
    }
}
