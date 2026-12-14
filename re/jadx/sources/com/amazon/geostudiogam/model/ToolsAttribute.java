package com.amazon.geostudiogam.model;

import androidx.room.util.FtsTableInfo$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.data.deg.PlaceEnrichmentDaoImpl;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ToolsAttribute.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0018\n\u0002\u0010\t\n\u0002\b\u0007\u0018\u0000 /2\u00020\u0001:\u0002/0B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0013\u001a\u00020\u00002\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00110\u0010H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\bR\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\bR\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001b\u0010\bR\u0019\u0010\u001c\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010 \u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b \u0010\u0016\u001a\u0004\b!\u0010\bR\u0019\u0010\"\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010\u0016\u001a\u0004\b#\u0010\bR\u0019\u0010$\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b$\u0010\u0016\u001a\u0004\b%\u0010\bR\u0019\u0010&\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b&\u0010\u0016\u001a\u0004\b'\u0010\bR\u0019\u0010(\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b(\u0010\u001d\u001a\u0004\b)\u0010\u001fR\u0019\u0010+\u001a\u0004\u0018\u00010*8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u00061"}, d2 = {"Lcom/amazon/geostudiogam/model/ToolsAttribute;", "", "Lcom/amazon/geostudiogam/model/ToolsAttribute$Builder;", "builder", "<init>", "(Lcom/amazon/geostudiogam/model/ToolsAttribute$Builder;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lkotlin/Function1;", "", "block", "copy", "(Lkotlin/jvm/functions/Function1;)Lcom/amazon/geostudiogam/model/ToolsAttribute;", "attrActualValue", "Ljava/lang/String;", "getAttrActualValue", "attrDisplayValue", "getAttrDisplayValue", "attributeName", "getAttributeName", "deleted", "Ljava/lang/Boolean;", "getDeleted", "()Ljava/lang/Boolean;", PlaceEnrichmentDaoImpl.COL_PLACE_ID, "getPlaceId", "placeIdType", "getPlaceIdType", "sourceId", "getSourceId", "sourceName", "getSourceName", "staged", "getStaged", "", "updatedTimeStamp", "Ljava/lang/Long;", "getUpdatedTimeStamp", "()Ljava/lang/Long;", "Companion", "Builder", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ToolsAttribute {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String attrActualValue;
    private final String attrDisplayValue;
    private final String attributeName;
    private final Boolean deleted;
    private final String placeId;
    private final String placeIdType;
    private final String sourceId;
    private final String sourceName;
    private final Boolean staged;
    private final Long updatedTimeStamp;

    /* JADX INFO: compiled from: ToolsAttribute.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\t\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0011\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0002\u0010\u0006J\b\u00100\u001a\u00020\u0005H\u0001J\r\u00101\u001a\u00020\u0000H\u0000¢\u0006\u0002\b2R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\r\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\n\"\u0004\b\u000f\u0010\fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\fR\u001e\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\n\"\u0004\b\u001c\u0010\fR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\n\"\u0004\b\u001f\u0010\fR\u001c\u0010 \u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\n\"\u0004\b\"\u0010\fR\u001c\u0010#\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\n\"\u0004\b%\u0010\fR\u001e\u0010&\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\b'\u0010\u0016\"\u0004\b(\u0010\u0018R\u001e\u0010)\u001a\u0004\u0018\u00010*X\u0086\u000e¢\u0006\u0010\n\u0002\u0010/\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.¨\u00063"}, d2 = {"Lcom/amazon/geostudiogam/model/ToolsAttribute$Builder;", "", "<init>", "()V", "x", "Lcom/amazon/geostudiogam/model/ToolsAttribute;", "(Lcom/amazon/geostudiogam/model/ToolsAttribute;)V", "attrActualValue", "", "getAttrActualValue", "()Ljava/lang/String;", "setAttrActualValue", "(Ljava/lang/String;)V", "attrDisplayValue", "getAttrDisplayValue", "setAttrDisplayValue", "attributeName", "getAttributeName", "setAttributeName", "deleted", "", "getDeleted", "()Ljava/lang/Boolean;", "setDeleted", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", PlaceEnrichmentDaoImpl.COL_PLACE_ID, "getPlaceId", "setPlaceId", "placeIdType", "getPlaceIdType", "setPlaceIdType", "sourceId", "getSourceId", "setSourceId", "sourceName", "getSourceName", "setSourceName", "staged", "getStaged", "setStaged", "updatedTimeStamp", "", "getUpdatedTimeStamp", "()Ljava/lang/Long;", "setUpdatedTimeStamp", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "correctErrors", "correctErrors$GeoStudioGAMKotlinClient", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private String attrActualValue;
        private String attrDisplayValue;
        private String attributeName;
        private Boolean deleted;
        private String placeId;
        private String placeIdType;
        private String sourceId;
        private String sourceName;
        private Boolean staged;
        private Long updatedTimeStamp;

        public Builder() {
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Builder(ToolsAttribute x2) {
            this();
            Intrinsics.checkNotNullParameter(x2, "x");
            this.attrActualValue = x2.getAttrActualValue();
            this.attrDisplayValue = x2.getAttrDisplayValue();
            this.attributeName = x2.getAttributeName();
            this.deleted = x2.getDeleted();
            this.placeId = x2.getPlaceId();
            this.placeIdType = x2.getPlaceIdType();
            this.sourceId = x2.getSourceId();
            this.sourceName = x2.getSourceName();
            this.staged = x2.getStaged();
            this.updatedTimeStamp = x2.getUpdatedTimeStamp();
        }

        public final ToolsAttribute build() {
            return new ToolsAttribute(this, null);
        }

        public final Builder correctErrors$GeoStudioGAMKotlinClient() {
            return this;
        }

        public final String getAttrActualValue() {
            return this.attrActualValue;
        }

        public final String getAttrDisplayValue() {
            return this.attrDisplayValue;
        }

        public final String getAttributeName() {
            return this.attributeName;
        }

        public final Boolean getDeleted() {
            return this.deleted;
        }

        public final String getPlaceId() {
            return this.placeId;
        }

        public final String getPlaceIdType() {
            return this.placeIdType;
        }

        public final String getSourceId() {
            return this.sourceId;
        }

        public final String getSourceName() {
            return this.sourceName;
        }

        public final Boolean getStaged() {
            return this.staged;
        }

        public final Long getUpdatedTimeStamp() {
            return this.updatedTimeStamp;
        }

        public final void setAttrActualValue(String str) {
            this.attrActualValue = str;
        }

        public final void setAttrDisplayValue(String str) {
            this.attrDisplayValue = str;
        }

        public final void setAttributeName(String str) {
            this.attributeName = str;
        }

        public final void setDeleted(Boolean bool) {
            this.deleted = bool;
        }

        public final void setPlaceId(String str) {
            this.placeId = str;
        }

        public final void setPlaceIdType(String str) {
            this.placeIdType = str;
        }

        public final void setSourceId(String str) {
            this.sourceId = str;
        }

        public final void setSourceName(String str) {
            this.sourceName = str;
        }

        public final void setStaged(Boolean bool) {
            this.staged = bool;
        }

        public final void setUpdatedTimeStamp(Long l2) {
            this.updatedTimeStamp = l2;
        }
    }

    /* JADX INFO: compiled from: ToolsAttribute.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\t\u001a\u00020\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0086\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/geostudiogam/model/ToolsAttribute$Companion;", "", "<init>", "()V", "Lkotlin/Function1;", "Lcom/amazon/geostudiogam/model/ToolsAttribute$Builder;", "", "block", "Lcom/amazon/geostudiogam/model/ToolsAttribute;", "invoke", "(Lkotlin/jvm/functions/Function1;)Lcom/amazon/geostudiogam/model/ToolsAttribute;", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ToolsAttribute invoke(Function1<? super Builder, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            Builder builder = new Builder();
            block.invoke(builder);
            return builder.build();
        }
    }

    private ToolsAttribute(Builder builder) {
        this.attrActualValue = builder.getAttrActualValue();
        this.attrDisplayValue = builder.getAttrDisplayValue();
        this.attributeName = builder.getAttributeName();
        this.deleted = builder.getDeleted();
        this.placeId = builder.getPlaceId();
        this.placeIdType = builder.getPlaceIdType();
        this.sourceId = builder.getSourceId();
        this.sourceName = builder.getSourceName();
        this.staged = builder.getStaged();
        this.updatedTimeStamp = builder.getUpdatedTimeStamp();
    }

    public /* synthetic */ ToolsAttribute(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public static /* synthetic */ ToolsAttribute copy$default(ToolsAttribute toolsAttribute, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: com.amazon.geostudiogam.model.ToolsAttribute.copy.1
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
        Builder builder = new Builder(toolsAttribute);
        block.invoke(builder);
        return builder.build();
    }

    public final ToolsAttribute copy(Function1<? super Builder, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        Builder builder = new Builder(this);
        block.invoke(builder);
        return builder.build();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || ToolsAttribute.class != other.getClass()) {
            return false;
        }
        ToolsAttribute toolsAttribute = (ToolsAttribute) other;
        return Intrinsics.areEqual(this.attrActualValue, toolsAttribute.attrActualValue) && Intrinsics.areEqual(this.attrDisplayValue, toolsAttribute.attrDisplayValue) && Intrinsics.areEqual(this.attributeName, toolsAttribute.attributeName) && Intrinsics.areEqual(this.deleted, toolsAttribute.deleted) && Intrinsics.areEqual(this.placeId, toolsAttribute.placeId) && Intrinsics.areEqual(this.placeIdType, toolsAttribute.placeIdType) && Intrinsics.areEqual(this.sourceId, toolsAttribute.sourceId) && Intrinsics.areEqual(this.sourceName, toolsAttribute.sourceName) && Intrinsics.areEqual(this.staged, toolsAttribute.staged) && Intrinsics.areEqual(this.updatedTimeStamp, toolsAttribute.updatedTimeStamp);
    }

    public final String getAttrActualValue() {
        return this.attrActualValue;
    }

    public final String getAttrDisplayValue() {
        return this.attrDisplayValue;
    }

    public final String getAttributeName() {
        return this.attributeName;
    }

    public final Boolean getDeleted() {
        return this.deleted;
    }

    public final String getPlaceId() {
        return this.placeId;
    }

    public final String getPlaceIdType() {
        return this.placeIdType;
    }

    public final String getSourceId() {
        return this.sourceId;
    }

    public final String getSourceName() {
        return this.sourceName;
    }

    public final Boolean getStaged() {
        return this.staged;
    }

    public final Long getUpdatedTimeStamp() {
        return this.updatedTimeStamp;
    }

    public int hashCode() {
        String str = this.attrActualValue;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.attrDisplayValue;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.attributeName;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        Boolean bool = this.deleted;
        int iHashCode4 = (iHashCode3 + (bool != null ? Boolean.hashCode(bool.booleanValue()) : 0)) * 31;
        String str4 = this.placeId;
        int iHashCode5 = (iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.placeIdType;
        int iHashCode6 = (iHashCode5 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.sourceId;
        int iHashCode7 = (iHashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.sourceName;
        int iHashCode8 = (iHashCode7 + (str7 != null ? str7.hashCode() : 0)) * 31;
        Boolean bool2 = this.staged;
        int iHashCode9 = (iHashCode8 + (bool2 != null ? Boolean.hashCode(bool2.booleanValue()) : 0)) * 31;
        Long l2 = this.updatedTimeStamp;
        return iHashCode9 + (l2 != null ? Long.hashCode(l2.longValue()) : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ToolsAttribute(");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "attrActualValue=", this.attrActualValue, ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "attrDisplayValue=", this.attrDisplayValue, ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "attributeName=", this.attributeName, ",");
        AddressSuggestion$$ExternalSyntheticOutline0.m("deleted=", this.deleted, ",", sb);
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "placeId=", this.placeId, ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "placeIdType=", this.placeIdType, ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "sourceId=", this.sourceId, ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "sourceName=", this.sourceName, ",");
        AddressSuggestion$$ExternalSyntheticOutline0.m("staged=", this.staged, ",", sb);
        sb.append("updatedTimeStamp=" + this.updatedTimeStamp);
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}
