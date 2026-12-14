package com.amazon.rabbit.dvic.kmp.impl.ui;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.communication.business.CommunicationMetricFailedReason;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: RabbitAlertBox.kt */
/* JADX INFO: loaded from: classes15.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/amazon/rabbit/dvic/kmp/impl/ui/RabbitAlertBox;", "", "<init>", "()V", "Type", "dvic-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RabbitAlertBox {
    public static final int $stable = 0;
    public static final RabbitAlertBox INSTANCE = new RabbitAlertBox();

    /* JADX INFO: compiled from: RabbitAlertBox.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/dvic/kmp/impl/ui/RabbitAlertBox$Type;", "", "<init>", "(Ljava/lang/String;I)V", "Error", "Warning", "Info", CommunicationMetricFailedReason.SUCCESS, "dvic-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum Type {
        Error,
        Warning,
        Info,
        Success;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }
    }

    private RabbitAlertBox() {
    }
}
