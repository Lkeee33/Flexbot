package aws.sdk.kotlin.services.rekognition.model;

import androidx.compose.runtime.ProduceFrameSignal$$ExternalSyntheticOutline0;
import aws.sdk.kotlin.services.comprehend.model.DocumentReaderConfig$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: RecognizeCelebritiesResponse.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class RecognizeCelebritiesResponse {
    public static final Companion Companion = new Companion(0);
    public final ArrayList celebrityFaces;
    public final OrientationCorrection orientationCorrection;
    public final ArrayList unrecognizedFaces;

    /* JADX INFO: compiled from: RecognizeCelebritiesResponse.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/RecognizeCelebritiesResponse$Builder;", "", "<init>", "()V", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public ArrayList celebrityFaces;
        public OrientationCorrection orientationCorrection;
        public ArrayList unrecognizedFaces;
    }

    /* JADX INFO: compiled from: RecognizeCelebritiesResponse.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/RecognizeCelebritiesResponse$Companion;", "", "<init>", "()V", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public RecognizeCelebritiesResponse(Builder builder) {
        this.celebrityFaces = builder.celebrityFaces;
        this.orientationCorrection = builder.orientationCorrection;
        this.unrecognizedFaces = builder.unrecognizedFaces;
    }

    public static RecognizeCelebritiesResponse copy$default(RecognizeCelebritiesResponse x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.rekognition.model.RecognizeCelebritiesResponse$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(RecognizeCelebritiesResponse.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.celebrityFaces = x2.celebrityFaces;
        builder.orientationCorrection = x2.orientationCorrection;
        builder.unrecognizedFaces = x2.unrecognizedFaces;
        block.invoke(builder);
        return new RecognizeCelebritiesResponse(builder);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || RecognizeCelebritiesResponse.class != obj.getClass()) {
            return false;
        }
        RecognizeCelebritiesResponse recognizeCelebritiesResponse = (RecognizeCelebritiesResponse) obj;
        return Intrinsics.areEqual(this.celebrityFaces, recognizeCelebritiesResponse.celebrityFaces) && Intrinsics.areEqual(this.orientationCorrection, recognizeCelebritiesResponse.orientationCorrection) && Intrinsics.areEqual(this.unrecognizedFaces, recognizeCelebritiesResponse.unrecognizedFaces);
    }

    public final int hashCode() {
        ArrayList arrayList = this.celebrityFaces;
        int iHashCode = (arrayList != null ? arrayList.hashCode() : 0) * 31;
        OrientationCorrection orientationCorrection = this.orientationCorrection;
        int iHashCode2 = (iHashCode + (orientationCorrection != null ? orientationCorrection.hashCode() : 0)) * 31;
        ArrayList arrayList2 = this.unrecognizedFaces;
        return iHashCode2 + (arrayList2 != null ? arrayList2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RecognizeCelebritiesResponse(");
        StringBuilder sbM = ProduceFrameSignal$$ExternalSyntheticOutline0.m(new StringBuilder("celebrityFaces="), this.celebrityFaces, AbstractJsonLexerKt.COMMA, sb, "orientationCorrection=");
        sbM.append(this.orientationCorrection);
        sbM.append(AbstractJsonLexerKt.COMMA);
        sb.append(sbM.toString());
        return DocumentReaderConfig$$ExternalSyntheticOutline0.m(new StringBuilder("unrecognizedFaces="), this.unrecognizedFaces, sb, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
