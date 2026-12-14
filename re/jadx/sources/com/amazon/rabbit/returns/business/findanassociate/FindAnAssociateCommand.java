package com.amazon.rabbit.returns.business.findanassociate;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: FindAnAssociateInteractor.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/returns/business/findanassociate/FindAnAssociateCommand;", "", "<init>", "()V", "ItemsReturnedSuccessfully", "Lcom/amazon/rabbit/returns/business/findanassociate/FindAnAssociateCommand$ItemsReturnedSuccessfully;", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class FindAnAssociateCommand {

    /* JADX INFO: compiled from: FindAnAssociateInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/returns/business/findanassociate/FindAnAssociateCommand$ItemsReturnedSuccessfully;", "Lcom/amazon/rabbit/returns/business/findanassociate/FindAnAssociateCommand;", "<init>", "()V", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ItemsReturnedSuccessfully extends FindAnAssociateCommand {
        public static final ItemsReturnedSuccessfully INSTANCE = new ItemsReturnedSuccessfully();

        private ItemsReturnedSuccessfully() {
            super(null);
        }
    }

    private FindAnAssociateCommand() {
    }

    public /* synthetic */ FindAnAssociateCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
