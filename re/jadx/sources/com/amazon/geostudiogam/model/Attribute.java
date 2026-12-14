package com.amazon.geostudiogam.model;

import androidx.room.util.FtsTableInfo$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbitkirchhoff.database.KirchhoffDaoConstants;
import com.facebook.react.modules.appstate.AppStateModule;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Attribute.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\t\n\u0002\b\t\u0018\u0000 '2\u00020\u0001:\u0002'(B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0013\u001a\u00020\u00002\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00110\u0010H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\bR\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u001d\u0010\bR\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b\u001f\u0010\bR\u0019\u0010!\u001a\u0004\u0018\u00010 8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010%\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b%\u0010\u001a\u001a\u0004\b&\u0010\b\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006)"}, d2 = {"Lcom/amazon/geostudiogam/model/Attribute;", "", "Lcom/amazon/geostudiogam/model/Attribute$Builder;", "builder", "<init>", "(Lcom/amazon/geostudiogam/model/Attribute$Builder;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lkotlin/Function1;", "", "block", "copy", "(Lkotlin/jvm/functions/Function1;)Lcom/amazon/geostudiogam/model/Attribute;", AppStateModule.APP_STATE_ACTIVE, "Ljava/lang/Boolean;", "getActive", "()Ljava/lang/Boolean;", "attributeSrc", "Ljava/lang/String;", "getAttributeSrc", "attributeType", "getAttributeType", "formattedDateTime", "getFormattedDateTime", "", KirchhoffDaoConstants.COLUMN_TIMESTAMP, "Ljava/lang/Long;", "getTimestamp", "()Ljava/lang/Long;", "value", "getValue", "Companion", "Builder", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class Attribute {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Boolean active;
    private final String attributeSrc;
    private final String attributeType;
    private final String formattedDateTime;
    private final Long timestamp;
    private final String value;

    /* JADX INFO: compiled from: Attribute.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0011\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0002\u0010\u0006J\b\u0010$\u001a\u00020\u0005H\u0001J\r\u0010%\u001a\u00020\u0000H\u0000¢\u0006\u0002\b&R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\r\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0011\"\u0004\b\u0016\u0010\u0013R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0011\"\u0004\b\u0019\u0010\u0013R\u001e\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010 \u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001c\u0010!\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0011\"\u0004\b#\u0010\u0013¨\u0006'"}, d2 = {"Lcom/amazon/geostudiogam/model/Attribute$Builder;", "", "<init>", "()V", "x", "Lcom/amazon/geostudiogam/model/Attribute;", "(Lcom/amazon/geostudiogam/model/Attribute;)V", AppStateModule.APP_STATE_ACTIVE, "", "getActive", "()Ljava/lang/Boolean;", "setActive", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "attributeSrc", "", "getAttributeSrc", "()Ljava/lang/String;", "setAttributeSrc", "(Ljava/lang/String;)V", "attributeType", "getAttributeType", "setAttributeType", "formattedDateTime", "getFormattedDateTime", "setFormattedDateTime", KirchhoffDaoConstants.COLUMN_TIMESTAMP, "", "getTimestamp", "()Ljava/lang/Long;", "setTimestamp", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "value", "getValue", "setValue", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "correctErrors", "correctErrors$GeoStudioGAMKotlinClient", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private Boolean active;
        private String attributeSrc;
        private String attributeType;
        private String formattedDateTime;
        private Long timestamp;
        private String value;

        public Builder() {
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Builder(Attribute x2) {
            this();
            Intrinsics.checkNotNullParameter(x2, "x");
            this.active = x2.getActive();
            this.attributeSrc = x2.getAttributeSrc();
            this.attributeType = x2.getAttributeType();
            this.formattedDateTime = x2.getFormattedDateTime();
            this.timestamp = x2.getTimestamp();
            this.value = x2.getValue();
        }

        public final Attribute build() {
            return new Attribute(this, null);
        }

        public final Builder correctErrors$GeoStudioGAMKotlinClient() {
            return this;
        }

        public final Boolean getActive() {
            return this.active;
        }

        public final String getAttributeSrc() {
            return this.attributeSrc;
        }

        public final String getAttributeType() {
            return this.attributeType;
        }

        public final String getFormattedDateTime() {
            return this.formattedDateTime;
        }

        public final Long getTimestamp() {
            return this.timestamp;
        }

        public final String getValue() {
            return this.value;
        }

        public final void setActive(Boolean bool) {
            this.active = bool;
        }

        public final void setAttributeSrc(String str) {
            this.attributeSrc = str;
        }

        public final void setAttributeType(String str) {
            this.attributeType = str;
        }

        public final void setFormattedDateTime(String str) {
            this.formattedDateTime = str;
        }

        public final void setTimestamp(Long l2) {
            this.timestamp = l2;
        }

        public final void setValue(String str) {
            this.value = str;
        }
    }

    /* JADX INFO: compiled from: Attribute.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\t\u001a\u00020\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0086\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/geostudiogam/model/Attribute$Companion;", "", "<init>", "()V", "Lkotlin/Function1;", "Lcom/amazon/geostudiogam/model/Attribute$Builder;", "", "block", "Lcom/amazon/geostudiogam/model/Attribute;", "invoke", "(Lkotlin/jvm/functions/Function1;)Lcom/amazon/geostudiogam/model/Attribute;", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Attribute invoke(Function1<? super Builder, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            Builder builder = new Builder();
            block.invoke(builder);
            return builder.build();
        }
    }

    private Attribute(Builder builder) {
        this.active = builder.getActive();
        this.attributeSrc = builder.getAttributeSrc();
        this.attributeType = builder.getAttributeType();
        this.formattedDateTime = builder.getFormattedDateTime();
        this.timestamp = builder.getTimestamp();
        this.value = builder.getValue();
    }

    public /* synthetic */ Attribute(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public static /* synthetic */ Attribute copy$default(Attribute attribute, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: com.amazon.geostudiogam.model.Attribute.copy.1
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
        Builder builder = new Builder(attribute);
        block.invoke(builder);
        return builder.build();
    }

    public final Attribute copy(Function1<? super Builder, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        Builder builder = new Builder(this);
        block.invoke(builder);
        return builder.build();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || Attribute.class != other.getClass()) {
            return false;
        }
        Attribute attribute = (Attribute) other;
        return Intrinsics.areEqual(this.active, attribute.active) && Intrinsics.areEqual(this.attributeSrc, attribute.attributeSrc) && Intrinsics.areEqual(this.attributeType, attribute.attributeType) && Intrinsics.areEqual(this.formattedDateTime, attribute.formattedDateTime) && Intrinsics.areEqual(this.timestamp, attribute.timestamp) && Intrinsics.areEqual(this.value, attribute.value);
    }

    public final Boolean getActive() {
        return this.active;
    }

    public final String getAttributeSrc() {
        return this.attributeSrc;
    }

    public final String getAttributeType() {
        return this.attributeType;
    }

    public final String getFormattedDateTime() {
        return this.formattedDateTime;
    }

    public final Long getTimestamp() {
        return this.timestamp;
    }

    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        Boolean bool = this.active;
        int iHashCode = (bool != null ? Boolean.hashCode(bool.booleanValue()) : 0) * 31;
        String str = this.attributeSrc;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.attributeType;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.formattedDateTime;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        Long l2 = this.timestamp;
        int iHashCode5 = (iHashCode4 + (l2 != null ? Long.hashCode(l2.longValue()) : 0)) * 31;
        String str4 = this.value;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Attribute(");
        AddressSuggestion$$ExternalSyntheticOutline0.m("active=", this.active, ",", sb);
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "attributeSrc=", this.attributeSrc, ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "attributeType=", this.attributeType, ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "formattedDateTime=", this.formattedDateTime, ",");
        sb.append("timestamp=" + this.timestamp + ",");
        return AccessAttributeData$$ExternalSyntheticOutline0.m(sb, "value=", this.value, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
