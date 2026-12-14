package com.amazon.rabbit.android.onroad.reasoncode.localization;

import android.content.Context;
import androidx.work.impl.model.Preference$$ExternalSyntheticOutline0;
import com.amazon.android.dagger.DaggerAndroid;
import com.amazon.lastmile.itinerary.models.FulfillmentReason;
import com.amazon.rabbit.android.itinerary.models.extensions.FulfillmentReasonHelper;
import com.amazon.rabbit.platform.scope.Scope;
import com.amazon.rabbit.platform.tasks.HistoryManagerImpl;
import com.amazon.rabbit.platform.tasks.Task;
import com.google.firebase.messaging.MessagingAnalytics$$ExternalSyntheticLambda0;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReasonCodeToLocalizedStringMappingTask.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/amazon/rabbit/android/onroad/reasoncode/localization/ReasonCodeToLocalizedStringMappingTask;", "Lcom/amazon/rabbit/platform/tasks/Task;", "<init>", "()V", "context", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", "gson", "Lcom/google/gson/Gson;", "execute", "Lcom/google/gson/JsonElement;", HistoryManagerImpl.INPUT_KEY, "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ReasonCodeToLocalizedStringMappingTask implements Task {

    @Inject
    public Context context;
    private final Gson gson = new Gson();

    public ReasonCodeToLocalizedStringMappingTask() {
        DaggerAndroid.inject(this);
    }

    @Override // com.amazon.rabbit.platform.tasks.Task
    public JsonElement execute(JsonElement input) {
        FulfillmentReason fulfillmentReason;
        FulfillmentReason fulfillmentReason2;
        Intrinsics.checkNotNullParameter(input, "input");
        List<String> fulfillmentReasons = ((ReasonCodeToLocalizedStringMappingContract) this.gson.fromJson(input, ReasonCodeToLocalizedStringMappingContract.class)).getFulfillmentReasons();
        ArrayList<FulfillmentReason> arrayList = new ArrayList();
        for (String str : fulfillmentReasons) {
            FulfillmentReason[] fulfillmentReasonArrValues = FulfillmentReason.values();
            int length = fulfillmentReasonArrValues.length;
            int i2 = 0;
            while (true) {
                fulfillmentReason = null;
                if (i2 >= length) {
                    fulfillmentReason2 = null;
                    break;
                }
                fulfillmentReason2 = fulfillmentReasonArrValues[i2];
                if (Intrinsics.areEqual(fulfillmentReason2.name(), str)) {
                    break;
                }
                i2++;
            }
            if (fulfillmentReason2 == null) {
                Preference$$ExternalSyntheticOutline0.m("Failed to parse fulfillment reason code ", str, "ReasonCodeToLocalizedStringMappingTask", null);
            } else {
                fulfillmentReason = fulfillmentReason2;
            }
            if (fulfillmentReason != null) {
                arrayList.add(fulfillmentReason);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(MessagingAnalytics$$ExternalSyntheticLambda0.m(arrayList, 10, 16));
        for (FulfillmentReason fulfillmentReason3 : arrayList) {
            linkedHashMap.put(fulfillmentReason3, getContext().getString(FulfillmentReasonHelper.getDisplayString(fulfillmentReason3)));
        }
        JsonElement jsonTree = this.gson.toJsonTree(linkedHashMap);
        Intrinsics.checkNotNullExpressionValue(jsonTree, "toJsonTree(...)");
        return jsonTree;
    }

    @Override // com.amazon.rabbit.platform.tasks.Task
    public /* bridge */ Object execute(JsonElement jsonElement, Scope scope, Continuation<? super JsonElement> continuation) {
        return super.execute(jsonElement, scope, continuation);
    }

    public final Context getContext() {
        Context context = this.context;
        if (context != null) {
            return context;
        }
        Intrinsics.throwUninitializedPropertyAccessException("context");
        return null;
    }

    public final void setContext(Context context) {
        Intrinsics.checkNotNullParameter(context, "<set-?>");
        this.context = context;
    }
}
