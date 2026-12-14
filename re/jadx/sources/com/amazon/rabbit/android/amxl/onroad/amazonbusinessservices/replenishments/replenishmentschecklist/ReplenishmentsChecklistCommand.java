package com.amazon.rabbit.android.amxl.onroad.amazonbusinessservices.replenishments.replenishmentschecklist;

import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReplenishmentsChecklistInteractor.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/amazonbusinessservices/replenishments/replenishmentschecklist/ReplenishmentsChecklistCommand;", "", "<init>", "()V", "ReplenishmentCompleted", "Lcom/amazon/rabbit/android/amxl/onroad/amazonbusinessservices/replenishments/replenishmentschecklist/ReplenishmentsChecklistCommand$ReplenishmentCompleted;", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ReplenishmentsChecklistCommand {

    /* JADX INFO: compiled from: ReplenishmentsChecklistInteractor.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/amazonbusinessservices/replenishments/replenishmentschecklist/ReplenishmentsChecklistCommand$ReplenishmentCompleted;", "Lcom/amazon/rabbit/android/amxl/onroad/amazonbusinessservices/replenishments/replenishmentschecklist/ReplenishmentsChecklistCommand;", "output", "", "Lcom/amazon/rabbit/android/amxl/onroad/amazonbusinessservices/replenishments/replenishmentschecklist/ReplenishmentsChecklistOutput;", "<init>", "(Ljava/util/List;)V", "getOutput", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ReplenishmentCompleted extends ReplenishmentsChecklistCommand {
        private final List<ReplenishmentsChecklistOutput> output;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ReplenishmentCompleted(List<ReplenishmentsChecklistOutput> output) {
            super(null);
            Intrinsics.checkNotNullParameter(output, "output");
            this.output = output;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ReplenishmentCompleted copy$default(ReplenishmentCompleted replenishmentCompleted, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                list = replenishmentCompleted.output;
            }
            return replenishmentCompleted.copy(list);
        }

        public final List<ReplenishmentsChecklistOutput> component1() {
            return this.output;
        }

        public final ReplenishmentCompleted copy(List<ReplenishmentsChecklistOutput> output) {
            Intrinsics.checkNotNullParameter(output, "output");
            return new ReplenishmentCompleted(output);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ReplenishmentCompleted) && Intrinsics.areEqual(this.output, ((ReplenishmentCompleted) other).output);
        }

        public final List<ReplenishmentsChecklistOutput> getOutput() {
            return this.output;
        }

        public int hashCode() {
            return this.output.hashCode();
        }

        public String toString() {
            return j$a$$ExternalSyntheticOutline1.m("ReplenishmentCompleted(output=", CrashDetailKeys.CLOSED_PARENTHESIS, this.output);
        }
    }

    private ReplenishmentsChecklistCommand() {
    }

    public /* synthetic */ ReplenishmentsChecklistCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
