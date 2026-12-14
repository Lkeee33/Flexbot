package com.amazon.geostudiogam.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PlaceRelation.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0002\u001f B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0013\u001a\u00020\u00002\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00110\u0010H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0016\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006!"}, d2 = {"Lcom/amazon/geostudiogam/model/PlaceRelation;", "", "Lcom/amazon/geostudiogam/model/PlaceRelation$Builder;", "builder", "<init>", "(Lcom/amazon/geostudiogam/model/PlaceRelation$Builder;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lkotlin/Function1;", "", "block", "copy", "(Lkotlin/jvm/functions/Function1;)Lcom/amazon/geostudiogam/model/PlaceRelation;", "Lcom/amazon/geostudiogam/model/RelationType;", "relationType", "Lcom/amazon/geostudiogam/model/RelationType;", "getRelationType", "()Lcom/amazon/geostudiogam/model/RelationType;", "Lcom/amazon/geostudiogam/model/SourcePlaceNodeIdentifier;", "toNodeIdentifier", "Lcom/amazon/geostudiogam/model/SourcePlaceNodeIdentifier;", "getToNodeIdentifier", "()Lcom/amazon/geostudiogam/model/SourcePlaceNodeIdentifier;", "Companion", "Builder", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PlaceRelation {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final RelationType relationType;
    private final SourcePlaceNodeIdentifier toNodeIdentifier;

    /* JADX INFO: compiled from: PlaceRelation.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0011\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\r\u001a\u00020\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0011\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u000f\u0010\u0010R$\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010\r\u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/amazon/geostudiogam/model/PlaceRelation$Builder;", "", "<init>", "()V", "Lcom/amazon/geostudiogam/model/PlaceRelation;", "x", "(Lcom/amazon/geostudiogam/model/PlaceRelation;)V", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "()Lcom/amazon/geostudiogam/model/PlaceRelation;", "Lkotlin/Function1;", "Lcom/amazon/geostudiogam/model/SourcePlaceNodeIdentifier$Builder;", "", "block", "toNodeIdentifier", "(Lkotlin/jvm/functions/Function1;)V", "correctErrors$GeoStudioGAMKotlinClient", "()Lcom/amazon/geostudiogam/model/PlaceRelation$Builder;", "correctErrors", "Lcom/amazon/geostudiogam/model/RelationType;", "relationType", "Lcom/amazon/geostudiogam/model/RelationType;", "getRelationType", "()Lcom/amazon/geostudiogam/model/RelationType;", "setRelationType", "(Lcom/amazon/geostudiogam/model/RelationType;)V", "Lcom/amazon/geostudiogam/model/SourcePlaceNodeIdentifier;", "Lcom/amazon/geostudiogam/model/SourcePlaceNodeIdentifier;", "getToNodeIdentifier", "()Lcom/amazon/geostudiogam/model/SourcePlaceNodeIdentifier;", "setToNodeIdentifier", "(Lcom/amazon/geostudiogam/model/SourcePlaceNodeIdentifier;)V", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private RelationType relationType;
        private SourcePlaceNodeIdentifier toNodeIdentifier;

        public Builder() {
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Builder(PlaceRelation x2) {
            this();
            Intrinsics.checkNotNullParameter(x2, "x");
            this.relationType = x2.getRelationType();
            this.toNodeIdentifier = x2.getToNodeIdentifier();
        }

        public final PlaceRelation build() {
            return new PlaceRelation(this, null);
        }

        public final Builder correctErrors$GeoStudioGAMKotlinClient() {
            if (this.relationType == null) {
                this.relationType = new RelationType.SdkUnknown("no value provided");
            }
            return this;
        }

        public final RelationType getRelationType() {
            return this.relationType;
        }

        public final SourcePlaceNodeIdentifier getToNodeIdentifier() {
            return this.toNodeIdentifier;
        }

        public final void setRelationType(RelationType relationType) {
            this.relationType = relationType;
        }

        public final void setToNodeIdentifier(SourcePlaceNodeIdentifier sourcePlaceNodeIdentifier) {
            this.toNodeIdentifier = sourcePlaceNodeIdentifier;
        }

        public final void toNodeIdentifier(Function1<? super SourcePlaceNodeIdentifier.Builder, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            this.toNodeIdentifier = PlaceRelationKt.comAmazonGeostudiogamModelSourcePlaceNodeIdentifierDslBuilderRef.invoke(block);
        }
    }

    /* JADX INFO: compiled from: PlaceRelation.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\t\u001a\u00020\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0086\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/geostudiogam/model/PlaceRelation$Companion;", "", "<init>", "()V", "Lkotlin/Function1;", "Lcom/amazon/geostudiogam/model/PlaceRelation$Builder;", "", "block", "Lcom/amazon/geostudiogam/model/PlaceRelation;", "invoke", "(Lkotlin/jvm/functions/Function1;)Lcom/amazon/geostudiogam/model/PlaceRelation;", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final PlaceRelation invoke(Function1<? super Builder, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            Builder builder = new Builder();
            block.invoke(builder);
            return builder.build();
        }
    }

    private PlaceRelation(Builder builder) {
        RelationType relationType = builder.getRelationType();
        if (relationType == null) {
            throw new IllegalArgumentException("A non-null value must be provided for relationType");
        }
        this.relationType = relationType;
        this.toNodeIdentifier = builder.getToNodeIdentifier();
    }

    public /* synthetic */ PlaceRelation(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public static /* synthetic */ PlaceRelation copy$default(PlaceRelation placeRelation, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: com.amazon.geostudiogam.model.PlaceRelation.copy.1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Builder builder) {
                    invoke2(builder);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Builder builder = new Builder(placeRelation);
        block.invoke(builder);
        return builder.build();
    }

    public final PlaceRelation copy(Function1<? super Builder, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        Builder builder = new Builder(this);
        block.invoke(builder);
        return builder.build();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || PlaceRelation.class != other.getClass()) {
            return false;
        }
        PlaceRelation placeRelation = (PlaceRelation) other;
        return Intrinsics.areEqual(this.relationType, placeRelation.relationType) && Intrinsics.areEqual(this.toNodeIdentifier, placeRelation.toNodeIdentifier);
    }

    public final RelationType getRelationType() {
        return this.relationType;
    }

    public final SourcePlaceNodeIdentifier getToNodeIdentifier() {
        return this.toNodeIdentifier;
    }

    public int hashCode() {
        int iHashCode = this.relationType.hashCode() * 31;
        SourcePlaceNodeIdentifier sourcePlaceNodeIdentifier = this.toNodeIdentifier;
        return iHashCode + (sourcePlaceNodeIdentifier != null ? sourcePlaceNodeIdentifier.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("PlaceRelation(");
        sb.append("relationType=" + this.relationType + ",");
        sb.append("toNodeIdentifier=" + this.toNodeIdentifier);
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}
