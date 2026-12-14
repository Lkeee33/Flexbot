package com.amazon.rabbit.lasthundredyards.models;

import com.amazon.device.crashmanager.processor.JavaCrashArtifactProcessor$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JobMethodAttributes.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0006\" \u0010\u0007\u001a\n \b*\u0004\u0018\u00010\u00010\u0001*\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"attribute", "", "Lcom/amazon/rabbit/lasthundredyards/models/PickupJobMethod;", "getAttribute", "(Lcom/amazon/rabbit/lasthundredyards/models/PickupJobMethod;)Ljava/lang/String;", "Lcom/amazon/rabbit/lasthundredyards/models/DeliveryJobMethod;", "(Lcom/amazon/rabbit/lasthundredyards/models/DeliveryJobMethod;)Ljava/lang/String;", "name", "kotlin.jvm.PlatformType", "", "getName", "(Ljava/lang/Object;)Ljava/lang/String;", "LastHundredYardsModels-Kotlin"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class JobMethodAttributesKt {
    public static final String getAttribute(DeliveryJobMethod deliveryJobMethod) {
        Intrinsics.checkNotNullParameter(deliveryJobMethod, "<this>");
        if (deliveryJobMethod instanceof DeliveryJobMethod.Standard) {
            boolean zIsRedirected = ((DeliveryJobMethod.Standard) deliveryJobMethod).isRedirected();
            String name = getName(deliveryJobMethod);
            if (zIsRedirected) {
                return JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(name, "_REDIRECTED");
            }
            Intrinsics.checkNotNullExpressionValue(name, "<get-name>(...)");
            return name;
        }
        if (deliveryJobMethod instanceof DeliveryJobMethod.Locker) {
            boolean zIsEverywhereLocker = ((DeliveryJobMethod.Locker) deliveryJobMethod).isEverywhereLocker();
            String name2 = getName(deliveryJobMethod);
            if (zIsEverywhereLocker) {
                return JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(name2, "_EVERYWHERE");
            }
            Intrinsics.checkNotNullExpressionValue(name2, "<get-name>(...)");
            return name2;
        }
        if (!(deliveryJobMethod instanceof DeliveryJobMethod.NonAmazonLocker) && !(deliveryJobMethod instanceof DeliveryJobMethod.ThirdPartyLocker) && !(deliveryJobMethod instanceof DeliveryJobMethod.InHome) && !(deliveryJobMethod instanceof DeliveryJobMethod.InGarage) && !(deliveryJobMethod instanceof DeliveryJobMethod.InBox) && !(deliveryJobMethod instanceof DeliveryJobMethod.Secure) && !(deliveryJobMethod instanceof DeliveryJobMethod.AmazonShipping) && !(deliveryJobMethod instanceof DeliveryJobMethod.Store) && !(deliveryJobMethod instanceof DeliveryJobMethod.Hub) && !(deliveryJobMethod instanceof DeliveryJobMethod.AnchorPoint) && !(deliveryJobMethod instanceof DeliveryJobMethod.VasAttended) && !(deliveryJobMethod instanceof DeliveryJobMethod.Counter) && !(deliveryJobMethod instanceof DeliveryJobMethod.Robot)) {
            throw new NoWhenBranchMatchedException();
        }
        String name3 = getName(deliveryJobMethod);
        Intrinsics.checkNotNullExpressionValue(name3, "<get-name>(...)");
        return name3;
    }

    public static final String getAttribute(PickupJobMethod pickupJobMethod) {
        Intrinsics.checkNotNullParameter(pickupJobMethod, "<this>");
        if (pickupJobMethod instanceof PickupJobMethod.Locker) {
            boolean zIsEverywhereLocker = ((PickupJobMethod.Locker) pickupJobMethod).isEverywhereLocker();
            String name = getName(pickupJobMethod);
            if (zIsEverywhereLocker) {
                return JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(name, "_EVERYWHERE");
            }
            Intrinsics.checkNotNullExpressionValue(name, "<get-name>(...)");
            return name;
        }
        if (!(pickupJobMethod instanceof PickupJobMethod.Standard) && !(pickupJobMethod instanceof PickupJobMethod.CustomerReturn) && !(pickupJobMethod instanceof PickupJobMethod.Merchant) && !(pickupJobMethod instanceof PickupJobMethod.Station) && !(pickupJobMethod instanceof PickupJobMethod.Shop) && !(pickupJobMethod instanceof PickupJobMethod.Counter) && !(pickupJobMethod instanceof PickupJobMethod.CustomerPickup)) {
            throw new NoWhenBranchMatchedException();
        }
        String name2 = getName(pickupJobMethod);
        Intrinsics.checkNotNullExpressionValue(name2, "<get-name>(...)");
        return name2;
    }

    private static final String getName(Object obj) {
        return obj.getClass().getSimpleName();
    }
}
