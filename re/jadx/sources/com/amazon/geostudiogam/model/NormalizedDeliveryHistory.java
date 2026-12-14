package com.amazon.geostudiogam.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NormalizedDeliveryHistory.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u001d2\u00020\u0001:\u0002\u001d\u001eB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0013\u001a\u00020\u00002\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00110\u0010H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014R\u001f\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001f\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001c\u0010\u001a\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u001f"}, d2 = {"Lcom/amazon/geostudiogam/model/NormalizedDeliveryHistory;", "", "Lcom/amazon/geostudiogam/model/NormalizedDeliveryHistory$Builder;", "builder", "<init>", "(Lcom/amazon/geostudiogam/model/NormalizedDeliveryHistory$Builder;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lkotlin/Function1;", "", "block", "copy", "(Lkotlin/jvm/functions/Function1;)Lcom/amazon/geostudiogam/model/NormalizedDeliveryHistory;", "", "Lcom/amazon/geostudiogam/model/DeliveryEvent;", "complexLevel", "Ljava/util/List;", "getComplexLevel", "()Ljava/util/List;", "houseLevel", "getHouseLevel", "Companion", "Builder", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NormalizedDeliveryHistory {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final List<DeliveryEvent> complexLevel;
    private final List<DeliveryEvent> houseLevel;

    /* JADX INFO: compiled from: NormalizedDeliveryHistory.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0011\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0002\u0010\u0006J\b\u0010\u0011\u001a\u00020\u0005H\u0001J\r\u0010\u0012\u001a\u00020\u0000H\u0000¢\u0006\u0002\b\u0013R\"\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\"\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0010\u0010\r¨\u0006\u0014"}, d2 = {"Lcom/amazon/geostudiogam/model/NormalizedDeliveryHistory$Builder;", "", "<init>", "()V", "x", "Lcom/amazon/geostudiogam/model/NormalizedDeliveryHistory;", "(Lcom/amazon/geostudiogam/model/NormalizedDeliveryHistory;)V", "complexLevel", "", "Lcom/amazon/geostudiogam/model/DeliveryEvent;", "getComplexLevel", "()Ljava/util/List;", "setComplexLevel", "(Ljava/util/List;)V", "houseLevel", "getHouseLevel", "setHouseLevel", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "correctErrors", "correctErrors$GeoStudioGAMKotlinClient", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private List<DeliveryEvent> complexLevel;
        private List<DeliveryEvent> houseLevel;

        public Builder() {
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Builder(NormalizedDeliveryHistory x2) {
            this();
            Intrinsics.checkNotNullParameter(x2, "x");
            this.complexLevel = x2.getComplexLevel();
            this.houseLevel = x2.getHouseLevel();
        }

        public final NormalizedDeliveryHistory build() {
            return new NormalizedDeliveryHistory(this, null);
        }

        public final Builder correctErrors$GeoStudioGAMKotlinClient() {
            return this;
        }

        public final List<DeliveryEvent> getComplexLevel() {
            return this.complexLevel;
        }

        public final List<DeliveryEvent> getHouseLevel() {
            return this.houseLevel;
        }

        public final void setComplexLevel(List<DeliveryEvent> list) {
            this.complexLevel = list;
        }

        public final void setHouseLevel(List<DeliveryEvent> list) {
            this.houseLevel = list;
        }
    }

    /* JADX INFO: compiled from: NormalizedDeliveryHistory.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\t\u001a\u00020\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0086\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/geostudiogam/model/NormalizedDeliveryHistory$Companion;", "", "<init>", "()V", "Lkotlin/Function1;", "Lcom/amazon/geostudiogam/model/NormalizedDeliveryHistory$Builder;", "", "block", "Lcom/amazon/geostudiogam/model/NormalizedDeliveryHistory;", "invoke", "(Lkotlin/jvm/functions/Function1;)Lcom/amazon/geostudiogam/model/NormalizedDeliveryHistory;", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final NormalizedDeliveryHistory invoke(Function1<? super Builder, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            Builder builder = new Builder();
            block.invoke(builder);
            return builder.build();
        }
    }

    private NormalizedDeliveryHistory(Builder builder) {
        this.complexLevel = builder.getComplexLevel();
        this.houseLevel = builder.getHouseLevel();
    }

    public /* synthetic */ NormalizedDeliveryHistory(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public static /* synthetic */ NormalizedDeliveryHistory copy$default(NormalizedDeliveryHistory normalizedDeliveryHistory, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: com.amazon.geostudiogam.model.NormalizedDeliveryHistory.copy.1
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
        Builder builder = new Builder(normalizedDeliveryHistory);
        block.invoke(builder);
        return builder.build();
    }

    public final NormalizedDeliveryHistory copy(Function1<? super Builder, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        Builder builder = new Builder(this);
        block.invoke(builder);
        return builder.build();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || NormalizedDeliveryHistory.class != other.getClass()) {
            return false;
        }
        NormalizedDeliveryHistory normalizedDeliveryHistory = (NormalizedDeliveryHistory) other;
        return Intrinsics.areEqual(this.complexLevel, normalizedDeliveryHistory.complexLevel) && Intrinsics.areEqual(this.houseLevel, normalizedDeliveryHistory.houseLevel);
    }

    public final List<DeliveryEvent> getComplexLevel() {
        return this.complexLevel;
    }

    public final List<DeliveryEvent> getHouseLevel() {
        return this.houseLevel;
    }

    public int hashCode() {
        List<DeliveryEvent> list = this.complexLevel;
        int iHashCode = (list != null ? list.hashCode() : 0) * 31;
        List<DeliveryEvent> list2 = this.houseLevel;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("NormalizedDeliveryHistory(");
        AttributeData$$ExternalSyntheticOutline0.m("complexLevel=", ",", sb, this.complexLevel);
        return AttributeSummary$$ExternalSyntheticOutline0.m("houseLevel=", CrashDetailKeys.CLOSED_PARENTHESIS, sb, this.houseLevel);
    }
}
