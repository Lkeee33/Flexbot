package com.amazon.rabbit.returns.business.revy.adolselection.taskhandler;

import com.amazon.rabbit.returns.business.revy.adolselection.ADOLSelectionContract;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: ADOLSelectionActivityLauncher.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00030\u0007H&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/returns/business/revy/adolselection/taskhandler/ADOLSelectionActivityLauncher;", "", "launch", "", "contract", "Lcom/amazon/rabbit/returns/business/revy/adolselection/ADOLSelectionContract;", "onResult", "Lkotlin/Function1;", "Lcom/amazon/rabbit/returns/business/revy/adolselection/taskhandler/ADOLSelectionAction;", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ADOLSelectionActivityLauncher {
    void launch(ADOLSelectionContract contract, Function1<? super ADOLSelectionAction, Unit> onResult);
}
