package com.amazon.geostudiogam.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BusinessHour.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u001e2\u00020\u0001:\u0002\u001e\u001fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0013\u001a\u00020\u00002\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00110\u0010H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014R%\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR%\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u001d\u0010\u001b\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006 "}, d2 = {"Lcom/amazon/geostudiogam/model/BusinessHour;", "", "Lcom/amazon/geostudiogam/model/BusinessHour$Builder;", "builder", "<init>", "(Lcom/amazon/geostudiogam/model/BusinessHour$Builder;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lkotlin/Function1;", "", "block", "copy", "(Lkotlin/jvm/functions/Function1;)Lcom/amazon/geostudiogam/model/BusinessHour;", "", "Lcom/amazon/geostudiogam/model/DayOfWeek;", "Lcom/amazon/geostudiogam/model/HoursOfOperation;", "businessHoursMap", "Ljava/util/Map;", "getBusinessHoursMap", "()Ljava/util/Map;", "exceptionDatesMap", "getExceptionDatesMap", "Companion", "Builder", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BusinessHour {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Map<DayOfWeek, HoursOfOperation> businessHoursMap;
    private final Map<String, HoursOfOperation> exceptionDatesMap;

    /* JADX INFO: compiled from: BusinessHour.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0011\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0002\u0010\u0006J\b\u0010\u0013\u001a\u00020\u0005H\u0001J\r\u0010\u0014\u001a\u00020\u0000H\u0000¢\u0006\u0002\b\u0015R(\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR(\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\n\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000e¨\u0006\u0016"}, d2 = {"Lcom/amazon/geostudiogam/model/BusinessHour$Builder;", "", "<init>", "()V", "x", "Lcom/amazon/geostudiogam/model/BusinessHour;", "(Lcom/amazon/geostudiogam/model/BusinessHour;)V", "businessHoursMap", "", "Lcom/amazon/geostudiogam/model/DayOfWeek;", "Lcom/amazon/geostudiogam/model/HoursOfOperation;", "getBusinessHoursMap", "()Ljava/util/Map;", "setBusinessHoursMap", "(Ljava/util/Map;)V", "exceptionDatesMap", "", "getExceptionDatesMap", "setExceptionDatesMap", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "correctErrors", "correctErrors$GeoStudioGAMKotlinClient", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private Map<DayOfWeek, HoursOfOperation> businessHoursMap;
        private Map<String, HoursOfOperation> exceptionDatesMap;

        public Builder() {
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Builder(BusinessHour x2) {
            this();
            Intrinsics.checkNotNullParameter(x2, "x");
            this.businessHoursMap = x2.getBusinessHoursMap();
            this.exceptionDatesMap = x2.getExceptionDatesMap();
        }

        public final BusinessHour build() {
            return new BusinessHour(this, null);
        }

        public final Builder correctErrors$GeoStudioGAMKotlinClient() {
            return this;
        }

        public final Map<DayOfWeek, HoursOfOperation> getBusinessHoursMap() {
            return this.businessHoursMap;
        }

        public final Map<String, HoursOfOperation> getExceptionDatesMap() {
            return this.exceptionDatesMap;
        }

        public final void setBusinessHoursMap(Map<DayOfWeek, HoursOfOperation> map) {
            this.businessHoursMap = map;
        }

        public final void setExceptionDatesMap(Map<String, HoursOfOperation> map) {
            this.exceptionDatesMap = map;
        }
    }

    /* JADX INFO: compiled from: BusinessHour.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\t\u001a\u00020\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0086\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/geostudiogam/model/BusinessHour$Companion;", "", "<init>", "()V", "Lkotlin/Function1;", "Lcom/amazon/geostudiogam/model/BusinessHour$Builder;", "", "block", "Lcom/amazon/geostudiogam/model/BusinessHour;", "invoke", "(Lkotlin/jvm/functions/Function1;)Lcom/amazon/geostudiogam/model/BusinessHour;", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final BusinessHour invoke(Function1<? super Builder, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            Builder builder = new Builder();
            block.invoke(builder);
            return builder.build();
        }
    }

    private BusinessHour(Builder builder) {
        this.businessHoursMap = builder.getBusinessHoursMap();
        this.exceptionDatesMap = builder.getExceptionDatesMap();
    }

    public /* synthetic */ BusinessHour(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public static /* synthetic */ BusinessHour copy$default(BusinessHour businessHour, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: com.amazon.geostudiogam.model.BusinessHour.copy.1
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
        Builder builder = new Builder(businessHour);
        block.invoke(builder);
        return builder.build();
    }

    public final BusinessHour copy(Function1<? super Builder, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        Builder builder = new Builder(this);
        block.invoke(builder);
        return builder.build();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || BusinessHour.class != other.getClass()) {
            return false;
        }
        BusinessHour businessHour = (BusinessHour) other;
        return Intrinsics.areEqual(this.businessHoursMap, businessHour.businessHoursMap) && Intrinsics.areEqual(this.exceptionDatesMap, businessHour.exceptionDatesMap);
    }

    public final Map<DayOfWeek, HoursOfOperation> getBusinessHoursMap() {
        return this.businessHoursMap;
    }

    public final Map<String, HoursOfOperation> getExceptionDatesMap() {
        return this.exceptionDatesMap;
    }

    public int hashCode() {
        Map<DayOfWeek, HoursOfOperation> map = this.businessHoursMap;
        int iHashCode = (map != null ? map.hashCode() : 0) * 31;
        Map<String, HoursOfOperation> map2 = this.exceptionDatesMap;
        return iHashCode + (map2 != null ? map2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("BusinessHour(");
        sb.append("businessHoursMap=" + this.businessHoursMap + ",");
        sb.append("exceptionDatesMap=" + this.exceptionDatesMap);
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}
