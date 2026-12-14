package com.amazon.rabbit.android.presentation;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.alert.notification.RabbitNotificationType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NotificationUIData.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ$\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/presentation/NotificationUIData;", "", "rabbitNotificationType", "Lcom/amazon/rabbit/android/presentation/alert/notification/RabbitNotificationType;", "errorCode", "", "<init>", "(Lcom/amazon/rabbit/android/presentation/alert/notification/RabbitNotificationType;Ljava/lang/Integer;)V", "getRabbitNotificationType", "()Lcom/amazon/rabbit/android/presentation/alert/notification/RabbitNotificationType;", "getErrorCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "copy", "(Lcom/amazon/rabbit/android/presentation/alert/notification/RabbitNotificationType;Ljava/lang/Integer;)Lcom/amazon/rabbit/android/presentation/NotificationUIData;", "equals", "", "other", "hashCode", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class NotificationUIData {
    public static final int $stable = 0;
    private final Integer errorCode;
    private final RabbitNotificationType rabbitNotificationType;

    public NotificationUIData(RabbitNotificationType rabbitNotificationType, Integer num) {
        Intrinsics.checkNotNullParameter(rabbitNotificationType, "rabbitNotificationType");
        this.rabbitNotificationType = rabbitNotificationType;
        this.errorCode = num;
    }

    public /* synthetic */ NotificationUIData(RabbitNotificationType rabbitNotificationType, Integer num, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(rabbitNotificationType, (i2 & 2) != 0 ? null : num);
    }

    public static /* synthetic */ NotificationUIData copy$default(NotificationUIData notificationUIData, RabbitNotificationType rabbitNotificationType, Integer num, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            rabbitNotificationType = notificationUIData.rabbitNotificationType;
        }
        if ((i2 & 2) != 0) {
            num = notificationUIData.errorCode;
        }
        return notificationUIData.copy(rabbitNotificationType, num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final RabbitNotificationType getRabbitNotificationType() {
        return this.rabbitNotificationType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getErrorCode() {
        return this.errorCode;
    }

    public final NotificationUIData copy(RabbitNotificationType rabbitNotificationType, Integer errorCode) {
        Intrinsics.checkNotNullParameter(rabbitNotificationType, "rabbitNotificationType");
        return new NotificationUIData(rabbitNotificationType, errorCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NotificationUIData)) {
            return false;
        }
        NotificationUIData notificationUIData = (NotificationUIData) other;
        return this.rabbitNotificationType == notificationUIData.rabbitNotificationType && Intrinsics.areEqual(this.errorCode, notificationUIData.errorCode);
    }

    public final Integer getErrorCode() {
        return this.errorCode;
    }

    public final RabbitNotificationType getRabbitNotificationType() {
        return this.rabbitNotificationType;
    }

    public int hashCode() {
        int iHashCode = this.rabbitNotificationType.hashCode() * 31;
        Integer num = this.errorCode;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public String toString() {
        return "NotificationUIData(rabbitNotificationType=" + this.rabbitNotificationType + ", errorCode=" + this.errorCode + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
