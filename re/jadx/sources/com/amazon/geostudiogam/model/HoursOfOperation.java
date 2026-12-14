package com.amazon.geostudiogam.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HoursOfOperation.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0002\u001e\u001fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0013\u001a\u00020\u00002\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00110\u0010H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0015\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u001f\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00188\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006 "}, d2 = {"Lcom/amazon/geostudiogam/model/HoursOfOperation;", "", "Lcom/amazon/geostudiogam/model/HoursOfOperation$Builder;", "builder", "<init>", "(Lcom/amazon/geostudiogam/model/HoursOfOperation$Builder;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lkotlin/Function1;", "", "block", "copy", "(Lkotlin/jvm/functions/Function1;)Lcom/amazon/geostudiogam/model/HoursOfOperation;", "isOpen", "Z", "()Z", "", "Lcom/amazon/geostudiogam/model/TimeInterval;", "openIntervals", "Ljava/util/List;", "getOpenIntervals", "()Ljava/util/List;", "Companion", "Builder", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class HoursOfOperation {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final boolean isOpen;
    private final List<TimeInterval> openIntervals;

    /* JADX INFO: compiled from: HoursOfOperation.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0011\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0002\u0010\u0006J\b\u0010\u0014\u001a\u00020\u0005H\u0001J\r\u0010\u0015\u001a\u00020\u0000H\u0000¢\u0006\u0002\b\u0016R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\f\u001a\u0004\b\u0007\u0010\t\"\u0004\b\n\u0010\u000bR\"\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, d2 = {"Lcom/amazon/geostudiogam/model/HoursOfOperation$Builder;", "", "<init>", "()V", "x", "Lcom/amazon/geostudiogam/model/HoursOfOperation;", "(Lcom/amazon/geostudiogam/model/HoursOfOperation;)V", "isOpen", "", "()Ljava/lang/Boolean;", "setOpen", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "openIntervals", "", "Lcom/amazon/geostudiogam/model/TimeInterval;", "getOpenIntervals", "()Ljava/util/List;", "setOpenIntervals", "(Ljava/util/List;)V", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "correctErrors", "correctErrors$GeoStudioGAMKotlinClient", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private Boolean isOpen;
        private List<TimeInterval> openIntervals;

        public Builder() {
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Builder(HoursOfOperation x2) {
            this();
            Intrinsics.checkNotNullParameter(x2, "x");
            this.isOpen = Boolean.valueOf(x2.getIsOpen());
            this.openIntervals = x2.getOpenIntervals();
        }

        public final HoursOfOperation build() {
            return new HoursOfOperation(this, null);
        }

        public final Builder correctErrors$GeoStudioGAMKotlinClient() {
            if (this.isOpen == null) {
                this.isOpen = Boolean.FALSE;
            }
            return this;
        }

        public final List<TimeInterval> getOpenIntervals() {
            return this.openIntervals;
        }

        /* JADX INFO: renamed from: isOpen, reason: from getter */
        public final Boolean getIsOpen() {
            return this.isOpen;
        }

        public final void setOpen(Boolean bool) {
            this.isOpen = bool;
        }

        public final void setOpenIntervals(List<TimeInterval> list) {
            this.openIntervals = list;
        }
    }

    /* JADX INFO: compiled from: HoursOfOperation.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\t\u001a\u00020\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0086\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/geostudiogam/model/HoursOfOperation$Companion;", "", "<init>", "()V", "Lkotlin/Function1;", "Lcom/amazon/geostudiogam/model/HoursOfOperation$Builder;", "", "block", "Lcom/amazon/geostudiogam/model/HoursOfOperation;", "invoke", "(Lkotlin/jvm/functions/Function1;)Lcom/amazon/geostudiogam/model/HoursOfOperation;", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final HoursOfOperation invoke(Function1<? super Builder, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            Builder builder = new Builder();
            block.invoke(builder);
            return builder.build();
        }
    }

    private HoursOfOperation(Builder builder) {
        Boolean isOpen = builder.getIsOpen();
        if (isOpen == null) {
            throw new IllegalArgumentException("A non-null value must be provided for isOpen");
        }
        this.isOpen = isOpen.booleanValue();
        this.openIntervals = builder.getOpenIntervals();
    }

    public /* synthetic */ HoursOfOperation(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public static /* synthetic */ HoursOfOperation copy$default(HoursOfOperation hoursOfOperation, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: com.amazon.geostudiogam.model.HoursOfOperation.copy.1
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
        Builder builder = new Builder(hoursOfOperation);
        block.invoke(builder);
        return builder.build();
    }

    public final HoursOfOperation copy(Function1<? super Builder, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        Builder builder = new Builder(this);
        block.invoke(builder);
        return builder.build();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || HoursOfOperation.class != other.getClass()) {
            return false;
        }
        HoursOfOperation hoursOfOperation = (HoursOfOperation) other;
        return this.isOpen == hoursOfOperation.isOpen && Intrinsics.areEqual(this.openIntervals, hoursOfOperation.openIntervals);
    }

    public final List<TimeInterval> getOpenIntervals() {
        return this.openIntervals;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isOpen) * 31;
        List<TimeInterval> list = this.openIntervals;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    /* JADX INFO: renamed from: isOpen, reason: from getter */
    public final boolean getIsOpen() {
        return this.isOpen;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("HoursOfOperation(");
        sb.append("isOpen=" + this.isOpen + ",");
        return AttributeSummary$$ExternalSyntheticOutline0.m("openIntervals=", CrashDetailKeys.CLOSED_PARENTHESIS, sb, this.openIntervals);
    }
}
