package com.amazon.geostudiogam.model;

import a.c$$ExternalSyntheticOutline0;
import androidx.room.util.FtsTableInfo$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.data.deg.PlaceEnrichmentDaoImpl;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AccessAttributeData.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0013\u0018\u0000 \"2\u00020\u0001:\u0002\"#B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0013\u001a\u00020\u00002\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00110\u0010H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\bR\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\bR\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001b\u0010\bR\u0017\u0010\u001c\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u001d\u0010\bR\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0016\u001a\u0004\b\u001f\u0010\bR\u0019\u0010 \u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b \u0010\u0016\u001a\u0004\b!\u0010\b\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006$"}, d2 = {"Lcom/amazon/geostudiogam/model/AccessAttributeData;", "", "Lcom/amazon/geostudiogam/model/AccessAttributeData$Builder;", "builder", "<init>", "(Lcom/amazon/geostudiogam/model/AccessAttributeData$Builder;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lkotlin/Function1;", "", "block", "copy", "(Lkotlin/jvm/functions/Function1;)Lcom/amazon/geostudiogam/model/AccessAttributeData;", PlaceEnrichmentDaoImpl.COL_PLACE_ACCESS_CODES, "Ljava/lang/String;", "getAccessCodes", "buzzerCodes", "getBuzzerCodes", "callBoxNumbers", "getCallBoxNumbers", "gatecode", "getGatecode", "lockboxCodes", "getLockboxCodes", "lockerCodes", "getLockerCodes", "Companion", "Builder", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AccessAttributeData {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String accessCodes;
    private final String buzzerCodes;
    private final String callBoxNumbers;
    private final String gatecode;
    private final String lockboxCodes;
    private final String lockerCodes;

    /* JADX INFO: compiled from: AccessAttributeData.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0017\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0011\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0002\u0010\u0006J\b\u0010\u001c\u001a\u00020\u0005H\u0001J\r\u0010\u001d\u001a\u00020\u0000H\u0000¢\u0006\u0002\b\u001eR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\r\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\n\"\u0004\b\u000f\u0010\fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\fR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\n\"\u0004\b\u0015\u0010\fR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\n\"\u0004\b\u0018\u0010\fR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\n\"\u0004\b\u001b\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/amazon/geostudiogam/model/AccessAttributeData$Builder;", "", "<init>", "()V", "x", "Lcom/amazon/geostudiogam/model/AccessAttributeData;", "(Lcom/amazon/geostudiogam/model/AccessAttributeData;)V", PlaceEnrichmentDaoImpl.COL_PLACE_ACCESS_CODES, "", "getAccessCodes", "()Ljava/lang/String;", "setAccessCodes", "(Ljava/lang/String;)V", "buzzerCodes", "getBuzzerCodes", "setBuzzerCodes", "callBoxNumbers", "getCallBoxNumbers", "setCallBoxNumbers", "gatecode", "getGatecode", "setGatecode", "lockboxCodes", "getLockboxCodes", "setLockboxCodes", "lockerCodes", "getLockerCodes", "setLockerCodes", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "correctErrors", "correctErrors$GeoStudioGAMKotlinClient", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private String accessCodes;
        private String buzzerCodes;
        private String callBoxNumbers;
        private String gatecode;
        private String lockboxCodes;
        private String lockerCodes;

        public Builder() {
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Builder(AccessAttributeData x2) {
            this();
            Intrinsics.checkNotNullParameter(x2, "x");
            this.accessCodes = x2.getAccessCodes();
            this.buzzerCodes = x2.getBuzzerCodes();
            this.callBoxNumbers = x2.getCallBoxNumbers();
            this.gatecode = x2.getGatecode();
            this.lockboxCodes = x2.getLockboxCodes();
            this.lockerCodes = x2.getLockerCodes();
        }

        public final AccessAttributeData build() {
            return new AccessAttributeData(this, null);
        }

        public final Builder correctErrors$GeoStudioGAMKotlinClient() {
            if (this.gatecode == null) {
                this.gatecode = "";
            }
            return this;
        }

        public final String getAccessCodes() {
            return this.accessCodes;
        }

        public final String getBuzzerCodes() {
            return this.buzzerCodes;
        }

        public final String getCallBoxNumbers() {
            return this.callBoxNumbers;
        }

        public final String getGatecode() {
            return this.gatecode;
        }

        public final String getLockboxCodes() {
            return this.lockboxCodes;
        }

        public final String getLockerCodes() {
            return this.lockerCodes;
        }

        public final void setAccessCodes(String str) {
            this.accessCodes = str;
        }

        public final void setBuzzerCodes(String str) {
            this.buzzerCodes = str;
        }

        public final void setCallBoxNumbers(String str) {
            this.callBoxNumbers = str;
        }

        public final void setGatecode(String str) {
            this.gatecode = str;
        }

        public final void setLockboxCodes(String str) {
            this.lockboxCodes = str;
        }

        public final void setLockerCodes(String str) {
            this.lockerCodes = str;
        }
    }

    /* JADX INFO: compiled from: AccessAttributeData.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\t\u001a\u00020\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0086\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/geostudiogam/model/AccessAttributeData$Companion;", "", "<init>", "()V", "Lkotlin/Function1;", "Lcom/amazon/geostudiogam/model/AccessAttributeData$Builder;", "", "block", "Lcom/amazon/geostudiogam/model/AccessAttributeData;", "invoke", "(Lkotlin/jvm/functions/Function1;)Lcom/amazon/geostudiogam/model/AccessAttributeData;", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AccessAttributeData invoke(Function1<? super Builder, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            Builder builder = new Builder();
            block.invoke(builder);
            return builder.build();
        }
    }

    private AccessAttributeData(Builder builder) {
        this.accessCodes = builder.getAccessCodes();
        this.buzzerCodes = builder.getBuzzerCodes();
        this.callBoxNumbers = builder.getCallBoxNumbers();
        String gatecode = builder.getGatecode();
        if (gatecode == null) {
            throw new IllegalArgumentException("A non-null value must be provided for gatecode");
        }
        this.gatecode = gatecode;
        this.lockboxCodes = builder.getLockboxCodes();
        this.lockerCodes = builder.getLockerCodes();
    }

    public /* synthetic */ AccessAttributeData(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public static /* synthetic */ AccessAttributeData copy$default(AccessAttributeData accessAttributeData, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: com.amazon.geostudiogam.model.AccessAttributeData.copy.1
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
        Builder builder = new Builder(accessAttributeData);
        block.invoke(builder);
        return builder.build();
    }

    public final AccessAttributeData copy(Function1<? super Builder, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        Builder builder = new Builder(this);
        block.invoke(builder);
        return builder.build();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || AccessAttributeData.class != other.getClass()) {
            return false;
        }
        AccessAttributeData accessAttributeData = (AccessAttributeData) other;
        return Intrinsics.areEqual(this.accessCodes, accessAttributeData.accessCodes) && Intrinsics.areEqual(this.buzzerCodes, accessAttributeData.buzzerCodes) && Intrinsics.areEqual(this.callBoxNumbers, accessAttributeData.callBoxNumbers) && Intrinsics.areEqual(this.gatecode, accessAttributeData.gatecode) && Intrinsics.areEqual(this.lockboxCodes, accessAttributeData.lockboxCodes) && Intrinsics.areEqual(this.lockerCodes, accessAttributeData.lockerCodes);
    }

    public final String getAccessCodes() {
        return this.accessCodes;
    }

    public final String getBuzzerCodes() {
        return this.buzzerCodes;
    }

    public final String getCallBoxNumbers() {
        return this.callBoxNumbers;
    }

    public final String getGatecode() {
        return this.gatecode;
    }

    public final String getLockboxCodes() {
        return this.lockboxCodes;
    }

    public final String getLockerCodes() {
        return this.lockerCodes;
    }

    public int hashCode() {
        String str = this.accessCodes;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.buzzerCodes;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.callBoxNumbers;
        int iM = c$$ExternalSyntheticOutline0.m((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31, 31, this.gatecode);
        String str4 = this.lockboxCodes;
        int iHashCode3 = (iM + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.lockerCodes;
        return iHashCode3 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AccessAttributeData(");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "accessCodes=", this.accessCodes, ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "buzzerCodes=", this.buzzerCodes, ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "callBoxNumbers=", this.callBoxNumbers, ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "gatecode=", this.gatecode, ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "lockboxCodes=", this.lockboxCodes, ",");
        return AccessAttributeData$$ExternalSyntheticOutline0.m(sb, "lockerCodes=", this.lockerCodes, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
