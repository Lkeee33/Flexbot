package aws.sdk.kotlin.services.rekognition.model;

import androidx.compose.runtime.ProduceFrameSignal$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.caverock.androidsvg.SVGParser$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: DetectTextResponse.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class DetectTextResponse {
    public static final Companion Companion = new Companion(0);
    public final ArrayList textDetections;
    public final String textModelVersion;

    /* JADX INFO: compiled from: DetectTextResponse.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/DetectTextResponse$Builder;", "", "<init>", "()V", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public ArrayList textDetections;
        public String textModelVersion;
    }

    /* JADX INFO: compiled from: DetectTextResponse.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/DetectTextResponse$Companion;", "", "<init>", "()V", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public DetectTextResponse(Builder builder) {
        this.textDetections = builder.textDetections;
        this.textModelVersion = builder.textModelVersion;
    }

    public static DetectTextResponse copy$default(DetectTextResponse x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.rekognition.model.DetectTextResponse$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(DetectTextResponse.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.textDetections = x2.textDetections;
        builder.textModelVersion = x2.textModelVersion;
        block.invoke(builder);
        return new DetectTextResponse(builder);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || DetectTextResponse.class != obj.getClass()) {
            return false;
        }
        DetectTextResponse detectTextResponse = (DetectTextResponse) obj;
        return Intrinsics.areEqual(this.textDetections, detectTextResponse.textDetections) && Intrinsics.areEqual(this.textModelVersion, detectTextResponse.textModelVersion);
    }

    public final int hashCode() {
        ArrayList arrayList = this.textDetections;
        int iHashCode = (arrayList != null ? arrayList.hashCode() : 0) * 31;
        String str = this.textModelVersion;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DetectTextResponse(");
        return SVGParser$$ExternalSyntheticOutline0.m(ProduceFrameSignal$$ExternalSyntheticOutline0.m(new StringBuilder("textDetections="), this.textDetections, AbstractJsonLexerKt.COMMA, sb, "textModelVersion="), this.textModelVersion, sb, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
