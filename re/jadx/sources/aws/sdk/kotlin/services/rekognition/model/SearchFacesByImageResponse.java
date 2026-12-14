package aws.sdk.kotlin.services.rekognition.model;

import androidx.compose.runtime.ProduceFrameSignal$$ExternalSyntheticOutline0;
import androidx.media3.common.util.Util$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: SearchFacesByImageResponse.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class SearchFacesByImageResponse {
    public static final Companion Companion = new Companion(0);
    public final ArrayList faceMatches;
    public final String faceModelVersion;
    public final BoundingBox searchedFaceBoundingBox;
    public final Float searchedFaceConfidence;

    /* JADX INFO: compiled from: SearchFacesByImageResponse.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/SearchFacesByImageResponse$Builder;", "", "<init>", "()V", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public ArrayList faceMatches;
        public String faceModelVersion;
        public BoundingBox searchedFaceBoundingBox;
        public Float searchedFaceConfidence;
    }

    /* JADX INFO: compiled from: SearchFacesByImageResponse.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/SearchFacesByImageResponse$Companion;", "", "<init>", "()V", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public SearchFacesByImageResponse(Builder builder) {
        this.faceMatches = builder.faceMatches;
        this.faceModelVersion = builder.faceModelVersion;
        this.searchedFaceBoundingBox = builder.searchedFaceBoundingBox;
        this.searchedFaceConfidence = builder.searchedFaceConfidence;
    }

    public static SearchFacesByImageResponse copy$default(SearchFacesByImageResponse x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.rekognition.model.SearchFacesByImageResponse$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(SearchFacesByImageResponse.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.faceMatches = x2.faceMatches;
        builder.faceModelVersion = x2.faceModelVersion;
        builder.searchedFaceBoundingBox = x2.searchedFaceBoundingBox;
        builder.searchedFaceConfidence = x2.searchedFaceConfidence;
        block.invoke(builder);
        return new SearchFacesByImageResponse(builder);
    }

    public final boolean equals(Object obj) {
        boolean zEquals;
        if (this != obj) {
            if (obj != null && SearchFacesByImageResponse.class == obj.getClass()) {
                SearchFacesByImageResponse searchFacesByImageResponse = (SearchFacesByImageResponse) obj;
                Float f2 = searchFacesByImageResponse.searchedFaceConfidence;
                if (Intrinsics.areEqual(this.faceMatches, searchFacesByImageResponse.faceMatches) && Intrinsics.areEqual(this.faceModelVersion, searchFacesByImageResponse.faceModelVersion) && Intrinsics.areEqual(this.searchedFaceBoundingBox, searchFacesByImageResponse.searchedFaceBoundingBox)) {
                    Float f3 = this.searchedFaceConfidence;
                    if (f3 != null) {
                        zEquals = f3.equals(f2);
                    } else {
                        zEquals = f2 == null;
                    }
                    if (!zEquals) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        ArrayList arrayList = this.faceMatches;
        int iHashCode = (arrayList != null ? arrayList.hashCode() : 0) * 31;
        String str = this.faceModelVersion;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        BoundingBox boundingBox = this.searchedFaceBoundingBox;
        int iHashCode3 = (iHashCode2 + (boundingBox != null ? boundingBox.hashCode() : 0)) * 31;
        Float f2 = this.searchedFaceConfidence;
        return iHashCode3 + (f2 != null ? f2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SearchFacesByImageResponse(");
        StringBuilder sbM = Util$$ExternalSyntheticOutline0.m(ProduceFrameSignal$$ExternalSyntheticOutline0.m(new StringBuilder("faceMatches="), this.faceMatches, AbstractJsonLexerKt.COMMA, sb, "faceModelVersion="), this.faceModelVersion, AbstractJsonLexerKt.COMMA, sb, "searchedFaceBoundingBox=");
        sbM.append(this.searchedFaceBoundingBox);
        sbM.append(AbstractJsonLexerKt.COMMA);
        sb.append(sbM.toString());
        sb.append("searchedFaceConfidence=" + this.searchedFaceConfidence);
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}
