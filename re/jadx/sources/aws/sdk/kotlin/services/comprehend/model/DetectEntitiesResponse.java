package aws.sdk.kotlin.services.comprehend.model;

import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DetectEntitiesResponse.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class DetectEntitiesResponse {
    public static final Companion Companion = new Companion(0);
    public final ArrayList blocks;
    public final DocumentMetadata documentMetadata;
    public final ArrayList documentType;
    public final ArrayList entities;
    public final ArrayList errors;

    /* JADX INFO: compiled from: DetectEntitiesResponse.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/DetectEntitiesResponse$Builder;", "", "<init>", "()V", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public ArrayList blocks;
        public DocumentMetadata documentMetadata;
        public ArrayList documentType;
        public ArrayList entities;
        public ArrayList errors;
    }

    /* JADX INFO: compiled from: DetectEntitiesResponse.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/services/comprehend/model/DetectEntitiesResponse$Companion;", "", "<init>", "()V", "comprehend"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public DetectEntitiesResponse(Builder builder) {
        this.blocks = builder.blocks;
        this.documentMetadata = builder.documentMetadata;
        this.documentType = builder.documentType;
        this.entities = builder.entities;
        this.errors = builder.errors;
    }

    public static DetectEntitiesResponse copy$default(DetectEntitiesResponse x2, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: aws.sdk.kotlin.services.comprehend.model.DetectEntitiesResponse$copy$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(DetectEntitiesResponse.Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(x2, "x");
        Builder builder = new Builder();
        builder.blocks = x2.blocks;
        builder.documentMetadata = x2.documentMetadata;
        builder.documentType = x2.documentType;
        builder.entities = x2.entities;
        builder.errors = x2.errors;
        block.invoke(builder);
        return new DetectEntitiesResponse(builder);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || DetectEntitiesResponse.class != obj.getClass()) {
            return false;
        }
        DetectEntitiesResponse detectEntitiesResponse = (DetectEntitiesResponse) obj;
        return Intrinsics.areEqual(this.blocks, detectEntitiesResponse.blocks) && Intrinsics.areEqual(this.documentMetadata, detectEntitiesResponse.documentMetadata) && Intrinsics.areEqual(this.documentType, detectEntitiesResponse.documentType) && Intrinsics.areEqual(this.entities, detectEntitiesResponse.entities) && Intrinsics.areEqual(this.errors, detectEntitiesResponse.errors);
    }

    public final int hashCode() {
        ArrayList arrayList = this.blocks;
        int iHashCode = (arrayList != null ? arrayList.hashCode() : 0) * 31;
        DocumentMetadata documentMetadata = this.documentMetadata;
        int iHashCode2 = (iHashCode + (documentMetadata != null ? documentMetadata.hashCode() : 0)) * 31;
        ArrayList arrayList2 = this.documentType;
        int iHashCode3 = (iHashCode2 + (arrayList2 != null ? arrayList2.hashCode() : 0)) * 31;
        ArrayList arrayList3 = this.entities;
        int iHashCode4 = (iHashCode3 + (arrayList3 != null ? arrayList3.hashCode() : 0)) * 31;
        ArrayList arrayList4 = this.errors;
        return iHashCode4 + (arrayList4 != null ? arrayList4.hashCode() : 0);
    }

    public final String toString() {
        return "DetectEntitiesResponse(*** Sensitive Data Redacted ***)";
    }
}
