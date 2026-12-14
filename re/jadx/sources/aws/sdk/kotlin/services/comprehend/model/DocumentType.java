package aws.sdk.kotlin.services.comprehend.model;

import androidx.appcompat.app.TwilightCalculator$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.guidance.MediaType;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DocumentType.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00042\u00020\u0001:\t\u0005\u0006\u0007\b\t\n\u000b\f\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\b\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014¨\u0006\u0015"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/DocumentType;", "", "<init>", "()V", "Companion", "Image", "MsWord", "NativePdf", "PlainText", "ScannedPdf", "TextractAnalyzeDocumentJson", "TextractDetectDocumentTextJson", "SdkUnknown", "Laws/sdk/kotlin/services/comprehend/model/DocumentType$Image;", "Laws/sdk/kotlin/services/comprehend/model/DocumentType$MsWord;", "Laws/sdk/kotlin/services/comprehend/model/DocumentType$NativePdf;", "Laws/sdk/kotlin/services/comprehend/model/DocumentType$PlainText;", "Laws/sdk/kotlin/services/comprehend/model/DocumentType$ScannedPdf;", "Laws/sdk/kotlin/services/comprehend/model/DocumentType$SdkUnknown;", "Laws/sdk/kotlin/services/comprehend/model/DocumentType$TextractAnalyzeDocumentJson;", "Laws/sdk/kotlin/services/comprehend/model/DocumentType$TextractDetectDocumentTextJson;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class DocumentType {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    private static final List<DocumentType> values = CollectionsKt__CollectionsKt.listOf((Object[]) new DocumentType[]{Image.INSTANCE, MsWord.INSTANCE, NativePdf.INSTANCE, PlainText.INSTANCE, ScannedPdf.INSTANCE, TextractAnalyzeDocumentJson.INSTANCE, TextractDetectDocumentTextJson.INSTANCE});

    /* JADX INFO: compiled from: DocumentType.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/DocumentType$Companion;", "", "<init>", "()V", "", "Laws/sdk/kotlin/services/comprehend/model/DocumentType;", "values", "Ljava/util/List;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    /* JADX INFO: compiled from: DocumentType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/DocumentType$Image;", "Laws/sdk/kotlin/services/comprehend/model/DocumentType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Image extends DocumentType {
        public static final Image INSTANCE = new Image();
        private static final String value = MediaType.IMAGE;

        private Image() {
            super(0);
        }

        public final String toString() {
            return "Image";
        }
    }

    /* JADX INFO: compiled from: DocumentType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/DocumentType$MsWord;", "Laws/sdk/kotlin/services/comprehend/model/DocumentType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class MsWord extends DocumentType {
        public static final MsWord INSTANCE = new MsWord();
        private static final String value = "MS_WORD";

        private MsWord() {
            super(0);
        }

        public final String toString() {
            return "MsWord";
        }
    }

    /* JADX INFO: compiled from: DocumentType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/DocumentType$NativePdf;", "Laws/sdk/kotlin/services/comprehend/model/DocumentType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class NativePdf extends DocumentType {
        public static final NativePdf INSTANCE = new NativePdf();
        private static final String value = "NATIVE_PDF";

        private NativePdf() {
            super(0);
        }

        public final String toString() {
            return "NativePdf";
        }
    }

    /* JADX INFO: compiled from: DocumentType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/DocumentType$PlainText;", "Laws/sdk/kotlin/services/comprehend/model/DocumentType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class PlainText extends DocumentType {
        public static final PlainText INSTANCE = new PlainText();
        private static final String value = "PLAIN_TEXT";

        private PlainText() {
            super(0);
        }

        public final String toString() {
            return "PlainText";
        }
    }

    /* JADX INFO: compiled from: DocumentType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/DocumentType$ScannedPdf;", "Laws/sdk/kotlin/services/comprehend/model/DocumentType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ScannedPdf extends DocumentType {
        public static final ScannedPdf INSTANCE = new ScannedPdf();
        private static final String value = "SCANNED_PDF";

        private ScannedPdf() {
            super(0);
        }

        public final String toString() {
            return "ScannedPdf";
        }
    }

    /* JADX INFO: compiled from: DocumentType.kt */
    public static final class SdkUnknown extends DocumentType {
        public final String value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SdkUnknown(String value) {
            super(0);
            Intrinsics.checkNotNullParameter(value, "value");
            this.value = value;
        }

        public static SdkUnknown copy$default(SdkUnknown sdkUnknown, String value, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                value = sdkUnknown.value;
            }
            sdkUnknown.getClass();
            Intrinsics.checkNotNullParameter(value, "value");
            return new SdkUnknown(value);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof SdkUnknown) && Intrinsics.areEqual(this.value, ((SdkUnknown) obj).value);
        }

        public final int hashCode() {
            return this.value.hashCode();
        }

        public final String toString() {
            return TwilightCalculator$$ExternalSyntheticOutline0.m(')', this.value, new StringBuilder("SdkUnknown("));
        }
    }

    /* JADX INFO: compiled from: DocumentType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/DocumentType$TextractAnalyzeDocumentJson;", "Laws/sdk/kotlin/services/comprehend/model/DocumentType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class TextractAnalyzeDocumentJson extends DocumentType {
        public static final TextractAnalyzeDocumentJson INSTANCE = new TextractAnalyzeDocumentJson();
        private static final String value = "TEXTRACT_ANALYZE_DOCUMENT_JSON";

        private TextractAnalyzeDocumentJson() {
            super(0);
        }

        public final String toString() {
            return "TextractAnalyzeDocumentJson";
        }
    }

    /* JADX INFO: compiled from: DocumentType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/DocumentType$TextractDetectDocumentTextJson;", "Laws/sdk/kotlin/services/comprehend/model/DocumentType;", "<init>", "()V", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class TextractDetectDocumentTextJson extends DocumentType {
        public static final TextractDetectDocumentTextJson INSTANCE = new TextractDetectDocumentTextJson();
        private static final String value = "TEXTRACT_DETECT_DOCUMENT_TEXT_JSON";

        private TextractDetectDocumentTextJson() {
            super(0);
        }

        public final String toString() {
            return "TextractDetectDocumentTextJson";
        }
    }

    private DocumentType() {
    }

    public /* synthetic */ DocumentType(int i2) {
        this();
    }
}
