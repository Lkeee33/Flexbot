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

/* JADX INFO: compiled from: ListCollectionsResponse.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class ListCollectionsResponse {
    public static final Companion Companion = new Companion(0);
    public final ArrayList collectionIds;
    public final ArrayList faceModelVersions;
    public final String nextToken;

    /* JADX INFO: compiled from: ListCollectionsResponse.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/ListCollectionsResponse$Builder;", "", "<init>", "()V", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public ArrayList collectionIds;
        public ArrayList faceModelVersions;
        public String nextToken;
    }

    /* JADX INFO: compiled from: ListCollectionsResponse.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/rekognition/model/ListCollectionsResponse$Companion;", "", "<init>", "()V", "rekognition"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public ListCollectionsResponse(Builder builder) {
        this.collectionIds = builder.collectionIds;
        this.faceModelVersions = builder.faceModelVersions;
        this.nextToken = builder.nextToken;
    }

    public static ListCollectionsResponse copy$default(ListCollectionsResponse x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.rekognition.model.ListCollectionsResponse$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(ListCollectionsResponse.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.collectionIds = x2.collectionIds;
        builder.faceModelVersions = x2.faceModelVersions;
        builder.nextToken = x2.nextToken;
        block.invoke(builder);
        return new ListCollectionsResponse(builder);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ListCollectionsResponse.class != obj.getClass()) {
            return false;
        }
        ListCollectionsResponse listCollectionsResponse = (ListCollectionsResponse) obj;
        return Intrinsics.areEqual(this.collectionIds, listCollectionsResponse.collectionIds) && Intrinsics.areEqual(this.faceModelVersions, listCollectionsResponse.faceModelVersions) && Intrinsics.areEqual(this.nextToken, listCollectionsResponse.nextToken);
    }

    public final int hashCode() {
        ArrayList arrayList = this.collectionIds;
        int iHashCode = (arrayList != null ? arrayList.hashCode() : 0) * 31;
        ArrayList arrayList2 = this.faceModelVersions;
        int iHashCode2 = (iHashCode + (arrayList2 != null ? arrayList2.hashCode() : 0)) * 31;
        String str = this.nextToken;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ListCollectionsResponse(");
        return SVGParser$$ExternalSyntheticOutline0.m(ProduceFrameSignal$$ExternalSyntheticOutline0.m(ProduceFrameSignal$$ExternalSyntheticOutline0.m(new StringBuilder("collectionIds="), this.collectionIds, AbstractJsonLexerKt.COMMA, sb, "faceModelVersions="), this.faceModelVersions, AbstractJsonLexerKt.COMMA, sb, "nextToken="), this.nextToken, sb, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
