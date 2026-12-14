package com.amazon.rabbit.lasthundredyards.models;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Job.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/ServiceJobMethod;", "", "<init>", "()V", "Standard", "InventoryReplenishment", "Lcom/amazon/rabbit/lasthundredyards/models/ServiceJobMethod$InventoryReplenishment;", "Lcom/amazon/rabbit/lasthundredyards/models/ServiceJobMethod$Standard;", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ServiceJobMethod {

    /* JADX INFO: compiled from: Job.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/ServiceJobMethod$InventoryReplenishment;", "Lcom/amazon/rabbit/lasthundredyards/models/ServiceJobMethod;", "<init>", "()V", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class InventoryReplenishment extends ServiceJobMethod {
        public static final InventoryReplenishment INSTANCE = new InventoryReplenishment();

        private InventoryReplenishment() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Job.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/ServiceJobMethod$Standard;", "Lcom/amazon/rabbit/lasthundredyards/models/ServiceJobMethod;", "<init>", "()V", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Standard extends ServiceJobMethod {
        public static final Standard INSTANCE = new Standard();

        private Standard() {
            super(null);
        }
    }

    private ServiceJobMethod() {
    }

    public /* synthetic */ ServiceJobMethod(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
