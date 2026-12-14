package com.amazon.transporteractivity.arrivingshortly;

import androidx.collection.DoubleList$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ArrivingShortlyNotificationDecoratorPayload.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u001f\u0010\n\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0004HÖ\u0081\u0004R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0011"}, d2 = {"Lcom/amazon/transporteractivity/arrivingshortly/NavigationNotificationMetadata;", "", "scannableToClientOrderIdMap", "", "", "<init>", "(Ljava/util/Map;)V", "getScannableToClientOrderIdMap", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidMapsIntegration_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class NavigationNotificationMetadata {
    private final Map<String, String> scannableToClientOrderIdMap;

    public NavigationNotificationMetadata(Map<String, String> scannableToClientOrderIdMap) {
        Intrinsics.checkNotNullParameter(scannableToClientOrderIdMap, "scannableToClientOrderIdMap");
        this.scannableToClientOrderIdMap = scannableToClientOrderIdMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NavigationNotificationMetadata copy$default(NavigationNotificationMetadata navigationNotificationMetadata, Map map, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            map = navigationNotificationMetadata.scannableToClientOrderIdMap;
        }
        return navigationNotificationMetadata.copy(map);
    }

    public final Map<String, String> component1() {
        return this.scannableToClientOrderIdMap;
    }

    public final NavigationNotificationMetadata copy(Map<String, String> scannableToClientOrderIdMap) {
        Intrinsics.checkNotNullParameter(scannableToClientOrderIdMap, "scannableToClientOrderIdMap");
        return new NavigationNotificationMetadata(scannableToClientOrderIdMap);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof NavigationNotificationMetadata) && Intrinsics.areEqual(this.scannableToClientOrderIdMap, ((NavigationNotificationMetadata) other).scannableToClientOrderIdMap);
    }

    public final Map<String, String> getScannableToClientOrderIdMap() {
        return this.scannableToClientOrderIdMap;
    }

    public int hashCode() {
        return this.scannableToClientOrderIdMap.hashCode();
    }

    public String toString() {
        return DoubleList$$ExternalSyntheticOutline1.m("NavigationNotificationMetadata(scannableToClientOrderIdMap=", CrashDetailKeys.CLOSED_PARENTHESIS, this.scannableToClientOrderIdMap);
    }
}
