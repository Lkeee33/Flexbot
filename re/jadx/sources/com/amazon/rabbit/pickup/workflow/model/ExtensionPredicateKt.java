package com.amazon.rabbit.pickup.workflow.model;

import com.google.gson.JsonElement;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExtensionPredicate.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u000b\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001a\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005\u001a\u001e\u0010\u0006\u001a\u00020\u0001*\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0003¨\u0006\t"}, d2 = {"pairwise", "", "", "Lcom/google/gson/JsonElement;", "validation", "Lcom/amazon/rabbit/pickup/workflow/model/ExtensionPredicateValidation;", "compare", "first", "second", "RabbitPickup-Kotlin_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ExtensionPredicateKt {

    /* JADX INFO: compiled from: ExtensionPredicate.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ExtensionPredicateValidation.values().length];
            try {
                iArr[ExtensionPredicateValidation.EQUALS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ExtensionPredicateValidation.NOT_EQUALS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ExtensionPredicateValidation.GREATER_THAN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ExtensionPredicateValidation.GREATER_THAN_OR_EQUAL_TO.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ExtensionPredicateValidation.LESS_THAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ExtensionPredicateValidation.LESS_THAN_OR_EQUAL_TO.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final boolean compare(ExtensionPredicateValidation extensionPredicateValidation, JsonElement jsonElement, JsonElement jsonElement2) {
        Intrinsics.checkNotNullParameter(extensionPredicateValidation, "<this>");
        switch (WhenMappings.$EnumSwitchMapping$0[extensionPredicateValidation.ordinal()]) {
            case 1:
                return Intrinsics.areEqual(jsonElement, jsonElement2);
            case 2:
                return !Intrinsics.areEqual(jsonElement, jsonElement2);
            case 3:
                return (jsonElement == null || jsonElement2 == null || jsonElement.getAsDouble() <= jsonElement2.getAsDouble()) ? false : true;
            case 4:
                return (jsonElement == null || jsonElement2 == null || jsonElement.getAsDouble() < jsonElement2.getAsDouble()) ? false : true;
            case 5:
                return (jsonElement == null || jsonElement2 == null || jsonElement.getAsDouble() >= jsonElement2.getAsDouble()) ? false : true;
            case 6:
                return (jsonElement == null || jsonElement2 == null || jsonElement.getAsDouble() > jsonElement2.getAsDouble()) ? false : true;
            default:
                throw new IllegalArgumentException("Unsupported validation: " + extensionPredicateValidation);
        }
    }

    public static final boolean pairwise(Iterable<? extends JsonElement> iterable, ExtensionPredicateValidation validation) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        Intrinsics.checkNotNullParameter(validation, "validation");
        Iterator<? extends JsonElement> it = iterable.iterator();
        if (!it.hasNext()) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        JsonElement next = it.next();
        while (it.hasNext()) {
            JsonElement next2 = it.next();
            arrayList.add(Boolean.valueOf(compare(validation, next, next2)));
            next = next2;
        }
        if (arrayList.isEmpty()) {
            return true;
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            if (!((Boolean) it2.next()).booleanValue()) {
                return false;
            }
        }
        return true;
    }
}
