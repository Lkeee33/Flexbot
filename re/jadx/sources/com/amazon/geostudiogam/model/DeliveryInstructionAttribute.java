package com.amazon.geostudiogam.model;

import a.c$$ExternalSyntheticOutline0;
import androidx.room.util.FtsTableInfo$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeliveryInstructionAttribute.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\t\u0018\u0000 #2\u00020\u0001:\u0002#$B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0013\u001a\u00020\u00002\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00110\u0010H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\bR\u0017\u0010\u0018\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\bR\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001b\u0010\bR\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010!\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b!\u0010\u0016\u001a\u0004\b\"\u0010\b\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006%"}, d2 = {"Lcom/amazon/geostudiogam/model/DeliveryInstructionAttribute;", "", "Lcom/amazon/geostudiogam/model/DeliveryInstructionAttribute$Builder;", "builder", "<init>", "(Lcom/amazon/geostudiogam/model/DeliveryInstructionAttribute$Builder;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lkotlin/Function1;", "", "block", "copy", "(Lkotlin/jvm/functions/Function1;)Lcom/amazon/geostudiogam/model/DeliveryInstructionAttribute;", "source", "Ljava/lang/String;", "getSource", "type", "getType", "unitType", "getUnitType", "", "updatedAt", "Ljava/lang/Long;", "getUpdatedAt", "()Ljava/lang/Long;", "value", "getValue", "Companion", "Builder", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DeliveryInstructionAttribute {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String source;
    private final String type;
    private final String unitType;
    private final Long updatedAt;
    private final String value;

    /* JADX INFO: compiled from: DeliveryInstructionAttribute.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0011\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0002\u0010\u0006J\b\u0010\u001d\u001a\u00020\u0005H\u0001J\r\u0010\u001e\u001a\u00020\u0000H\u0000¢\u0006\u0002\b\u001fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\n\"\u0004\b\u000f\u0010\fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\fR\u001e\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\n\"\u0004\b\u001c\u0010\f¨\u0006 "}, d2 = {"Lcom/amazon/geostudiogam/model/DeliveryInstructionAttribute$Builder;", "", "<init>", "()V", "x", "Lcom/amazon/geostudiogam/model/DeliveryInstructionAttribute;", "(Lcom/amazon/geostudiogam/model/DeliveryInstructionAttribute;)V", "source", "", "getSource", "()Ljava/lang/String;", "setSource", "(Ljava/lang/String;)V", "type", "getType", "setType", "unitType", "getUnitType", "setUnitType", "updatedAt", "", "getUpdatedAt", "()Ljava/lang/Long;", "setUpdatedAt", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "value", "getValue", "setValue", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "correctErrors", "correctErrors$GeoStudioGAMKotlinClient", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private String source;
        private String type;
        private String unitType;
        private Long updatedAt;
        private String value;

        public Builder() {
            this.type = "DELIVERY_HINT";
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Builder(DeliveryInstructionAttribute x2) {
            this();
            Intrinsics.checkNotNullParameter(x2, "x");
            this.source = x2.getSource();
            this.type = x2.getType();
            this.unitType = x2.getUnitType();
            this.updatedAt = x2.getUpdatedAt();
            this.value = x2.getValue();
        }

        public final DeliveryInstructionAttribute build() {
            return new DeliveryInstructionAttribute(this, null);
        }

        public final Builder correctErrors$GeoStudioGAMKotlinClient() {
            if (this.value == null) {
                this.value = "";
            }
            return this;
        }

        public final String getSource() {
            return this.source;
        }

        public final String getType() {
            return this.type;
        }

        public final String getUnitType() {
            return this.unitType;
        }

        public final Long getUpdatedAt() {
            return this.updatedAt;
        }

        public final String getValue() {
            return this.value;
        }

        public final void setSource(String str) {
            this.source = str;
        }

        public final void setType(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.type = str;
        }

        public final void setUnitType(String str) {
            this.unitType = str;
        }

        public final void setUpdatedAt(Long l2) {
            this.updatedAt = l2;
        }

        public final void setValue(String str) {
            this.value = str;
        }
    }

    /* JADX INFO: compiled from: DeliveryInstructionAttribute.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\t\u001a\u00020\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0086\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/geostudiogam/model/DeliveryInstructionAttribute$Companion;", "", "<init>", "()V", "Lkotlin/Function1;", "Lcom/amazon/geostudiogam/model/DeliveryInstructionAttribute$Builder;", "", "block", "Lcom/amazon/geostudiogam/model/DeliveryInstructionAttribute;", "invoke", "(Lkotlin/jvm/functions/Function1;)Lcom/amazon/geostudiogam/model/DeliveryInstructionAttribute;", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final DeliveryInstructionAttribute invoke(Function1<? super Builder, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            Builder builder = new Builder();
            block.invoke(builder);
            return builder.build();
        }
    }

    private DeliveryInstructionAttribute(Builder builder) {
        this.source = builder.getSource();
        this.type = builder.getType();
        this.unitType = builder.getUnitType();
        this.updatedAt = builder.getUpdatedAt();
        String value = builder.getValue();
        if (value == null) {
            throw new IllegalArgumentException("A non-null value must be provided for value");
        }
        this.value = value;
    }

    public /* synthetic */ DeliveryInstructionAttribute(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public static /* synthetic */ DeliveryInstructionAttribute copy$default(DeliveryInstructionAttribute deliveryInstructionAttribute, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: com.amazon.geostudiogam.model.DeliveryInstructionAttribute.copy.1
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
        Builder builder = new Builder(deliveryInstructionAttribute);
        block.invoke(builder);
        return builder.build();
    }

    public final DeliveryInstructionAttribute copy(Function1<? super Builder, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        Builder builder = new Builder(this);
        block.invoke(builder);
        return builder.build();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || DeliveryInstructionAttribute.class != other.getClass()) {
            return false;
        }
        DeliveryInstructionAttribute deliveryInstructionAttribute = (DeliveryInstructionAttribute) other;
        return Intrinsics.areEqual(this.source, deliveryInstructionAttribute.source) && Intrinsics.areEqual(this.type, deliveryInstructionAttribute.type) && Intrinsics.areEqual(this.unitType, deliveryInstructionAttribute.unitType) && Intrinsics.areEqual(this.updatedAt, deliveryInstructionAttribute.updatedAt) && Intrinsics.areEqual(this.value, deliveryInstructionAttribute.value);
    }

    public final String getSource() {
        return this.source;
    }

    public final String getType() {
        return this.type;
    }

    public final String getUnitType() {
        return this.unitType;
    }

    public final Long getUpdatedAt() {
        return this.updatedAt;
    }

    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        String str = this.source;
        int iM = c$$ExternalSyntheticOutline0.m((str != null ? str.hashCode() : 0) * 31, 31, this.type);
        String str2 = this.unitType;
        int iHashCode = (iM + (str2 != null ? str2.hashCode() : 0)) * 31;
        Long l2 = this.updatedAt;
        return this.value.hashCode() + ((iHashCode + (l2 != null ? Long.hashCode(l2.longValue()) : 0)) * 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("DeliveryInstructionAttribute(");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "source=", this.source, ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "type=", this.type, ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "unitType=", this.unitType, ",");
        sb.append("updatedAt=" + this.updatedAt + ",");
        return AccessAttributeData$$ExternalSyntheticOutline0.m(sb, "value=", this.value, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
