package com.amazon.rabbit.returns.business.revy.adolselection.data;

import androidx.camera.camera2.internal.Camera2CameraImpl$$ExternalSyntheticOutline1;
import com.amazon.rabbit.itinerarycontract.tr.TransportObjectReason;
import com.amazon.rabbit.platform.logging.LogExtensionsKt;
import com.amazon.rabbit.platform.logging.Logger;
import com.amazon.rabbit.returns.business.returnsprovider.ReturnableItemType;
import com.amazon.rabbit.returns.business.returnsprovider.ReturnablesListItem;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReturnReasonMapper.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \t2\u00020\u0001:\u0001\tB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/returns/business/revy/adolselection/data/ReturnReasonMapper;", "", "<init>", "()V", "toReason", "", "item", "Lcom/amazon/rabbit/returns/business/returnsprovider/ReturnablesListItem;", "defaultReason", "Companion", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ReturnReasonMapper {
    private static final String CUSTOMER_RETURN = "CUSTOMER_RETURN";
    private static final String DAMAGED = "DAMAGED";
    private static final String DEFAULT_REASON = "UNDELIVERABLE";
    private static final String UNDELIVERABLE = "UNDELIVERABLE";

    /* JADX INFO: compiled from: ReturnReasonMapper.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[TransportObjectReason.values().length];
            try {
                iArr[TransportObjectReason.DAMAGED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TransportObjectReason.PRODUCT_DAMAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[ReturnableItemType.values().length];
            try {
                iArr2[ReturnableItemType.CRETURNS.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[ReturnableItemType.CRETURNS_PICKUP_LABEL.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[ReturnableItemType.UNDELIVERABLES.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    @Inject
    public ReturnReasonMapper() {
    }

    private final String defaultReason(ReturnablesListItem item) {
        Logger platformLogger = LogExtensionsKt.getPlatformLogger();
        Intrinsics.checkNotNullExpressionValue("ReturnReasonMapper", "getSimpleName(...)");
        String strName = item.getReturnableItemType().name();
        TransportObjectReason objectReason = item.getObjectReason();
        platformLogger.i("ReturnReasonMapper", Camera2CameraImpl$$ExternalSyntheticOutline1.m("[Revy][ADOL] No specific return reason mapping; using default. returnableItemType=", strName, ", objectReason=", objectReason != null ? objectReason.name() : null), null);
        return "UNDELIVERABLE";
    }

    public final String toReason(ReturnablesListItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.isDamaged()) {
            return "DAMAGED";
        }
        TransportObjectReason objectReason = item.getObjectReason();
        int i2 = objectReason == null ? -1 : WhenMappings.$EnumSwitchMapping$0[objectReason.ordinal()];
        if (i2 == 1 || i2 == 2) {
            return "DAMAGED";
        }
        int i3 = WhenMappings.$EnumSwitchMapping$1[item.getReturnableItemType().ordinal()];
        if (i3 == 1 || i3 == 2) {
            return "CUSTOMER_RETURN";
        }
        return i3 != 3 ? defaultReason(item) : "UNDELIVERABLE";
    }
}
