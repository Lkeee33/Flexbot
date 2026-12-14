package com.amazon.rabbit.android.thirdpartylockers.presentation.slotaccess;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: SlotAccessInteractor.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/thirdpartylockers/presentation/slotaccess/SlotAccessCommand;", "", "<init>", "()V", "Complete", "RecordDisplayMetric", "RecordAcknowledgeMetric", "Lcom/amazon/rabbit/android/thirdpartylockers/presentation/slotaccess/SlotAccessCommand$Complete;", "Lcom/amazon/rabbit/android/thirdpartylockers/presentation/slotaccess/SlotAccessCommand$RecordAcknowledgeMetric;", "Lcom/amazon/rabbit/android/thirdpartylockers/presentation/slotaccess/SlotAccessCommand$RecordDisplayMetric;", "RabbitAndroid3PLockers_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class SlotAccessCommand {

    /* JADX INFO: compiled from: SlotAccessInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/thirdpartylockers/presentation/slotaccess/SlotAccessCommand$Complete;", "Lcom/amazon/rabbit/android/thirdpartylockers/presentation/slotaccess/SlotAccessCommand;", "<init>", "()V", "RabbitAndroid3PLockers_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Complete extends SlotAccessCommand {
        public static final Complete INSTANCE = new Complete();

        private Complete() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: SlotAccessInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/thirdpartylockers/presentation/slotaccess/SlotAccessCommand$RecordAcknowledgeMetric;", "Lcom/amazon/rabbit/android/thirdpartylockers/presentation/slotaccess/SlotAccessCommand;", "<init>", "()V", "RabbitAndroid3PLockers_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class RecordAcknowledgeMetric extends SlotAccessCommand {
        public static final RecordAcknowledgeMetric INSTANCE = new RecordAcknowledgeMetric();

        private RecordAcknowledgeMetric() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: SlotAccessInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/thirdpartylockers/presentation/slotaccess/SlotAccessCommand$RecordDisplayMetric;", "Lcom/amazon/rabbit/android/thirdpartylockers/presentation/slotaccess/SlotAccessCommand;", "<init>", "()V", "RabbitAndroid3PLockers_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class RecordDisplayMetric extends SlotAccessCommand {
        public static final RecordDisplayMetric INSTANCE = new RecordDisplayMetric();

        private RecordDisplayMetric() {
            super(null);
        }
    }

    private SlotAccessCommand() {
    }

    public /* synthetic */ SlotAccessCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
