package com.withpersona.sdk2.inquiry.steps.ui.components.utils;

import androidx.collection.DoubleList$$ExternalSyntheticOutline1;
import com.squareup.workflow1.ui.TextController;
import com.squareup.workflow1.ui.TextControllerKt;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: DateController.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class DateController {
    public final TextController dayController;
    public final TextController monthController;
    public final List<String> monthList;
    public final Flow<String> onChanged;
    public final TextController yearController;

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.steps.ui.components.utils.DateController$1, reason: invalid class name */
    /* JADX INFO: compiled from: DateController.kt */
    @DebugMetadata(c = "com.withpersona.sdk2.inquiry.steps.ui.components.utils.DateController$1", f = "DateController.kt", i = {0}, l = {60}, m = "invokeSuspend", n = {"$this$flow"}, s = {"L$0"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<FlowCollector<? super String>, Continuation<? super Unit>, Object> {
        public /* synthetic */ Object L$0;
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = DateController.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(FlowCollector<? super String> flowCollector, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            final FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                final DateController dateController = DateController.this;
                Flow flowMerge = FlowKt.merge(dateController.yearController.getOnTextChanged(), dateController.monthController.getOnTextChanged(), dateController.dayController.getOnTextChanged());
                FlowCollector flowCollector2 = new FlowCollector() { // from class: com.withpersona.sdk2.inquiry.steps.ui.components.utils.DateController.1.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        Object objEmit = flowCollector.emit(dateController.getValue(), continuation);
                        return objEmit == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
                    }
                };
                this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                this.label = 1;
                if (flowMerge.collect(flowCollector2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public DateController(String str, String str2, List<String> monthList) {
        String str3;
        Intrinsics.checkNotNullParameter(monthList, "monthList");
        this.monthList = monthList;
        List listSplit$default = str != null ? StringsKt__StringsKt.split$default((CharSequence) str, new char[]{'-'}, false, 0, 6, (Object) null) : null;
        listSplit$default = (listSplit$default == null || listSplit$default.size() != 3) ? CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"", "", ""}) : listSplit$default;
        this.yearController = TextControllerKt.TextController((String) listSplit$default.get(0));
        try {
            str3 = monthList.get(Integer.parseInt((String) listSplit$default.get(1)) - 1);
        } catch (NumberFormatException unused) {
            str3 = str2 == null ? "" : str2;
        }
        this.monthController = TextControllerKt.TextController(str3);
        this.dayController = TextControllerKt.TextController((String) listSplit$default.get(2));
        this.onChanged = FlowKt.flow(new AnonymousClass1(null));
    }

    public final Date getDateValue() {
        try {
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) getValue(), new char[]{'-'}, false, 0, 6, (Object) null);
            Calendar calendar = Calendar.getInstance();
            calendar.set(1, Integer.parseInt((String) listSplit$default.get(0)));
            calendar.set(2, Integer.parseInt((String) listSplit$default.get(1)) - 1);
            calendar.set(5, Integer.parseInt((String) listSplit$default.get(2)));
            return calendar.getTime();
        } catch (Exception unused) {
            return null;
        }
    }

    public final String getValue() {
        String textValue = this.yearController.getTextValue();
        String textValue2 = this.monthController.getTextValue();
        String textValue3 = this.dayController.getTextValue();
        int iIndexOf = CollectionsKt___CollectionsKt.indexOf((List<? extends String>) this.monthList, textValue2);
        String strPadStart = iIndexOf > -1 ? StringsKt__StringsKt.padStart(String.valueOf(iIndexOf + 1), 2, '0') : null;
        return (textValue == null || textValue.length() == 0 || strPadStart == null || strPadStart.length() == 0 || textValue3 == null || textValue3.length() == 0) ? "" : DoubleList$$ExternalSyntheticOutline1.m(textValue, "-", strPadStart, "-", textValue3);
    }
}
