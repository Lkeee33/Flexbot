package aws.sdk.kotlin.services.rekognition.model;

import androidx.compose.runtime.ProduceFrameSignal$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: DetectFacesResponse.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class DetectFacesResponse {
    public static final Companion Companion = new Companion(0);
    public final ArrayList faceDetails;
    public final OrientationCorrection orientationCorrection;

    /* JADX INFO: compiled from: DetectFacesResponse.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/DetectFacesResponse$Builder;", "", "<init>", "()V", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public ArrayList faceDetails;
        public OrientationCorrection orientationCorrection;
    }

    /* JADX INFO: compiled from: DetectFacesResponse.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/DetectFacesResponse$Companion;", "", "<init>", "()V", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public DetectFacesResponse(Builder builder) {
        this.faceDetails = builder.faceDetails;
        this.orientationCorrection = builder.orientationCorrection;
    }

    public static DetectFacesResponse copy$default(DetectFacesResponse x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.rekognition.model.DetectFacesResponse$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(DetectFacesResponse.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.faceDetails = x2.faceDetails;
        builder.orientationCorrection = x2.orientationCorrection;
        block.invoke(builder);
        return new DetectFacesResponse(builder);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || DetectFacesResponse.class != obj.getClass()) {
            return false;
        }
        DetectFacesResponse detectFacesResponse = (DetectFacesResponse) obj;
        return Intrinsics.areEqual(this.faceDetails, detectFacesResponse.faceDetails) && Intrinsics.areEqual(this.orientationCorrection, detectFacesResponse.orientationCorrection);
    }

    public final int hashCode() {
        ArrayList arrayList = this.faceDetails;
        int iHashCode = (arrayList != null ? arrayList.hashCode() : 0) * 31;
        OrientationCorrection orientationCorrection = this.orientationCorrection;
        return iHashCode + (orientationCorrection != null ? orientationCorrection.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DetectFacesResponse(");
        StringBuilder sbM = ProduceFrameSignal$$ExternalSyntheticOutline0.m(new StringBuilder("faceDetails="), this.faceDetails, AbstractJsonLexerKt.COMMA, sb, "orientationCorrection=");
        sbM.append(this.orientationCorrection);
        sb.append(sbM.toString());
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}
