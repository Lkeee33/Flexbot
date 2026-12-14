package com.amazon.rabbit.lasthundredyards.models;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.unifiedpickups.metrics.PickupMetricNames;
import com.google.firebase.FirebaseCommonRegistrar$$ExternalSyntheticLambda0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Job.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\b\u0004\u0005\u0006\u0007\b\t\n\u000bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\b\f\r\u000e\u000f\u0010\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/PickupJobMethod;", "", "<init>", "()V", "Standard", "Locker", PickupMetricNames.PICKUP_TYPE_ATTENDED, "CustomerPickup", "Merchant", "Station", "Shop", "Counter", "Lcom/amazon/rabbit/lasthundredyards/models/PickupJobMethod$Counter;", "Lcom/amazon/rabbit/lasthundredyards/models/PickupJobMethod$CustomerPickup;", "Lcom/amazon/rabbit/lasthundredyards/models/PickupJobMethod$CustomerReturn;", "Lcom/amazon/rabbit/lasthundredyards/models/PickupJobMethod$Locker;", "Lcom/amazon/rabbit/lasthundredyards/models/PickupJobMethod$Merchant;", "Lcom/amazon/rabbit/lasthundredyards/models/PickupJobMethod$Shop;", "Lcom/amazon/rabbit/lasthundredyards/models/PickupJobMethod$Standard;", "Lcom/amazon/rabbit/lasthundredyards/models/PickupJobMethod$Station;", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class PickupJobMethod {

    /* JADX INFO: compiled from: Job.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/PickupJobMethod$Counter;", "Lcom/amazon/rabbit/lasthundredyards/models/PickupJobMethod;", "<init>", "()V", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Counter extends PickupJobMethod {
        public static final Counter INSTANCE = new Counter();

        private Counter() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Job.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/PickupJobMethod$CustomerPickup;", "Lcom/amazon/rabbit/lasthundredyards/models/PickupJobMethod;", "inGarage", "", "<init>", "(Z)V", "getInGarage", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class CustomerPickup extends PickupJobMethod {
        private final boolean inGarage;

        public CustomerPickup() {
            this(false, 1, null);
        }

        public CustomerPickup(boolean z2) {
            super(null);
            this.inGarage = z2;
        }

        public /* synthetic */ CustomerPickup(boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? false : z2);
        }

        public static /* synthetic */ CustomerPickup copy$default(CustomerPickup customerPickup, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = customerPickup.inGarage;
            }
            return customerPickup.copy(z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getInGarage() {
            return this.inGarage;
        }

        public final CustomerPickup copy(boolean inGarage) {
            return new CustomerPickup(inGarage);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CustomerPickup) && this.inGarage == ((CustomerPickup) other).inGarage;
        }

        public final boolean getInGarage() {
            return this.inGarage;
        }

        public int hashCode() {
            return Boolean.hashCode(this.inGarage);
        }

        public String toString() {
            return FirebaseCommonRegistrar$$ExternalSyntheticLambda0.m("CustomerPickup(inGarage=", CrashDetailKeys.CLOSED_PARENTHESIS, this.inGarage);
        }
    }

    /* JADX INFO: compiled from: Job.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/PickupJobMethod$CustomerReturn;", "Lcom/amazon/rabbit/lasthundredyards/models/PickupJobMethod;", "<init>", "()V", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class CustomerReturn extends PickupJobMethod {
        public static final CustomerReturn INSTANCE = new CustomerReturn();

        private CustomerReturn() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Job.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0083\u0004J\n\u0010\f\u001a\u00020\rHÖ\u0081\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/PickupJobMethod$Locker;", "Lcom/amazon/rabbit/lasthundredyards/models/PickupJobMethod;", "isEverywhereLocker", "", "<init>", "(Z)V", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Locker extends PickupJobMethod {
        private final boolean isEverywhereLocker;

        public Locker() {
            this(false, 1, null);
        }

        public Locker(boolean z2) {
            super(null);
            this.isEverywhereLocker = z2;
        }

        public /* synthetic */ Locker(boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? false : z2);
        }

        public static /* synthetic */ Locker copy$default(Locker locker, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = locker.isEverywhereLocker;
            }
            return locker.copy(z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getIsEverywhereLocker() {
            return this.isEverywhereLocker;
        }

        public final Locker copy(boolean isEverywhereLocker) {
            return new Locker(isEverywhereLocker);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Locker) && this.isEverywhereLocker == ((Locker) other).isEverywhereLocker;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isEverywhereLocker);
        }

        public final boolean isEverywhereLocker() {
            return this.isEverywhereLocker;
        }

        public String toString() {
            return FirebaseCommonRegistrar$$ExternalSyntheticLambda0.m("Locker(isEverywhereLocker=", CrashDetailKeys.CLOSED_PARENTHESIS, this.isEverywhereLocker);
        }
    }

    /* JADX INFO: compiled from: Job.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/PickupJobMethod$Merchant;", "Lcom/amazon/rabbit/lasthundredyards/models/PickupJobMethod;", "<init>", "()V", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Merchant extends PickupJobMethod {
        public static final Merchant INSTANCE = new Merchant();

        private Merchant() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Job.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/PickupJobMethod$Shop;", "Lcom/amazon/rabbit/lasthundredyards/models/PickupJobMethod;", "<init>", "()V", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Shop extends PickupJobMethod {
        public static final Shop INSTANCE = new Shop();

        private Shop() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Job.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/PickupJobMethod$Standard;", "Lcom/amazon/rabbit/lasthundredyards/models/PickupJobMethod;", "<init>", "()V", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Standard extends PickupJobMethod {
        public static final Standard INSTANCE = new Standard();

        private Standard() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Job.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/PickupJobMethod$Station;", "Lcom/amazon/rabbit/lasthundredyards/models/PickupJobMethod;", "<init>", "()V", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Station extends PickupJobMethod {
        public static final Station INSTANCE = new Station();

        private Station() {
            super(null);
        }
    }

    private PickupJobMethod() {
    }

    public /* synthetic */ PickupJobMethod(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
