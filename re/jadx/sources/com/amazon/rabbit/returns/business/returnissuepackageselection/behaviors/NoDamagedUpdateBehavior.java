package com.amazon.rabbit.returns.business.returnissuepackageselection.behaviors;

import com.amazon.geospatial.ui.MapViewExpandableWidget$$ExternalSyntheticOutline0;
import com.amazon.lastmile.itinerary.models.Item$$ExternalSyntheticLambda1;
import com.amazon.majixplatform.log.LogExtensionsKt;
import com.amazon.majixplatform.log.MLog;
import com.amazon.rabbit.android.shared.deeplinking.DeeplinkManagerKt;
import com.amazon.rabbit.returns.business.returnissuepackageselection.ReturnIssuePackageSelectionContract;
import com.amazon.rabbit.returns.business.returnsprovider.ReturnablesListItem;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.unsigned.UArraysKt___UArraysJvmKt$$ExternalSyntheticOutline3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NoDamagedUpdateBehavior.kt */
/* JADX INFO: loaded from: classes17.dex */
@Singleton
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\fH\u0016¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/returns/business/returnissuepackageselection/behaviors/NoDamagedUpdateBehavior;", "Lcom/amazon/rabbit/returns/business/returnissuepackageselection/behaviors/UpdateDamagedPackageBehavior;", "<init>", "()V", "updatePackages", "", "contract", "Lcom/amazon/rabbit/returns/business/returnissuepackageselection/ReturnIssuePackageSelectionContract;", "packagesToUpdate", "", "Lcom/amazon/rabbit/returns/business/returnsprovider/ReturnablesListItem;", DeeplinkManagerKt.QUERY_PARAM_CALLBACK, "Lcom/amazon/rabbit/returns/business/returnissuepackageselection/behaviors/UpdateDamagedPackageBehaviorCallback;", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NoDamagedUpdateBehavior implements UpdateDamagedPackageBehavior {
    @Inject
    public NoDamagedUpdateBehavior() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String updatePackages$lambda$0() {
        return "[RTS] Returns version does not update DAMAGED packages in the backend";
    }

    @Override // com.amazon.rabbit.returns.business.returnissuepackageselection.behaviors.UpdateDamagedPackageBehavior
    public void updatePackages(ReturnIssuePackageSelectionContract contract, Set<ReturnablesListItem> packagesToUpdate, UpdateDamagedPackageBehaviorCallback callback) {
        String name;
        Intrinsics.checkNotNullParameter(contract, "contract");
        Intrinsics.checkNotNullParameter(packagesToUpdate, "packagesToUpdate");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Item$$ExternalSyntheticLambda1 item$$ExternalSyntheticLambda1 = new Item$$ExternalSyntheticLambda1(7);
        if (NoDamagedUpdateBehavior.class.isAnonymousClass()) {
            name = NoDamagedUpdateBehavior.class.getName();
            if (name.length() > 23) {
                name = UArraysKt___UArraysJvmKt$$ExternalSyntheticOutline3.m(MapViewExpandableWidget$$ExternalSyntheticOutline0.m(23, name), name, "substring(...)");
            }
        } else {
            name = "NoDamagedUpdateBehavior";
        }
        if (name == null) {
            name = "Unknown";
        }
        LogExtensionsKt.doLog(name, null, item$$ExternalSyntheticLambda1, new Function4<String, String, Throwable, String, Unit>() { // from class: com.amazon.rabbit.returns.business.returnissuepackageselection.behaviors.NoDamagedUpdateBehavior$updatePackages$$inlined$logInfo$default$1
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(String str, String str2, Throwable th, String str3) {
                invoke2(str, str2, th, str3);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String tagParam, String messageToShow, Throwable th, String str) {
                Intrinsics.checkNotNullParameter(tagParam, "tagParam");
                Intrinsics.checkNotNullParameter(messageToShow, "messageToShow");
                MLog.INSTANCE.i(tagParam, messageToShow, th, str);
            }
        });
        callback.onSuccess(packagesToUpdate);
    }
}
