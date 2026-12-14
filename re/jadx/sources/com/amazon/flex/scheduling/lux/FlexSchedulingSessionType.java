package com.amazon.flex.scheduling.lux;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.lux.api.model.LuxSessionType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: FlexSchedulingSessionType.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0002\n\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/flex/scheduling/lux/FlexSchedulingSessionType;", "Lcom/amazon/lux/api/model/LuxSessionType;", "value", "", "<init>", "(Ljava/lang/String;)V", "getValue", "()Ljava/lang/String;", "FlexOfferList", "FlexOfferDetails", "Lcom/amazon/flex/scheduling/lux/FlexSchedulingSessionType$FlexOfferDetails;", "Lcom/amazon/flex/scheduling/lux/FlexSchedulingSessionType$FlexOfferList;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class FlexSchedulingSessionType implements LuxSessionType {
    public static final int $stable = 0;
    private final String value;

    /* JADX INFO: compiled from: FlexSchedulingSessionType.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/lux/FlexSchedulingSessionType$FlexOfferDetails;", "Lcom/amazon/flex/scheduling/lux/FlexSchedulingSessionType;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class FlexOfferDetails extends FlexSchedulingSessionType {
        public static final int $stable = 0;
        public static final FlexOfferDetails INSTANCE = new FlexOfferDetails();

        private FlexOfferDetails() {
            super("FlexOfferDetails", null);
        }
    }

    /* JADX INFO: compiled from: FlexSchedulingSessionType.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/lux/FlexSchedulingSessionType$FlexOfferList;", "Lcom/amazon/flex/scheduling/lux/FlexSchedulingSessionType;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class FlexOfferList extends FlexSchedulingSessionType {
        public static final int $stable = 0;
        public static final FlexOfferList INSTANCE = new FlexOfferList();

        private FlexOfferList() {
            super("FlexOfferList", null);
        }
    }

    private FlexSchedulingSessionType(String str) {
        this.value = str;
    }

    public /* synthetic */ FlexSchedulingSessionType(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    @Override // com.amazon.lux.api.model.LuxSessionType
    public String getValue() {
        return this.value;
    }
}
