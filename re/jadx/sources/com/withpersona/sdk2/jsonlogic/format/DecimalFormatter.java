package com.withpersona.sdk2.jsonlogic.format;

import com.withpersona.sdk2.jsonlogic.utils.AnyUtilsKt;
import com.withpersona.sdk2.jsonlogic.utils.ListUtilsKt;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;

/* JADX INFO: compiled from: DecimalFormatter.kt */
/* JADX INFO: loaded from: classes19.dex */
public interface DecimalFormatter {
    default String formatDecimal(Object obj, Function2 formatFloatingPoint) {
        Object objM21538constructorimpl;
        Double doubleOrNull;
        Intrinsics.checkNotNullParameter(formatFloatingPoint, "formatFloatingPoint");
        List<Object> asList = AnyUtilsKt.getAsList(obj);
        String strValueOf = String.valueOf(CollectionsKt___CollectionsKt.firstOrNull((List) asList));
        String strValueOf2 = String.valueOf(ListUtilsKt.secondOrNull(asList));
        try {
            Result.Companion companion = Result.Companion;
            objM21538constructorimpl = Result.m21538constructorimpl((!new Regex("%[\\d|.]*[f]").matches(strValueOf) || (doubleOrNull = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(strValueOf2)) == null) ? null : (String) formatFloatingPoint.invoke(strValueOf, Double.valueOf(doubleOrNull.doubleValue())));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            objM21538constructorimpl = Result.m21538constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m21541exceptionOrNullimpl(objM21538constructorimpl) == null) {
            return (String) objM21538constructorimpl;
        }
        return null;
    }
}
