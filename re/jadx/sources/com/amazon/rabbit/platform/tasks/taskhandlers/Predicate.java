package com.amazon.rabbit.platform.tasks.taskhandlers;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.room.AmbiguousColumnResolver$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.JsonAdapter;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelectTask.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@JsonAdapter(PredicateAdapter.class)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0017B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/platform/tasks/taskhandlers/Predicate;", "", "operands", "", "Lcom/google/gson/JsonElement;", "type", "Lcom/amazon/rabbit/platform/tasks/taskhandlers/ComparisonOperationType;", "<init>", "(Ljava/util/List;Lcom/amazon/rabbit/platform/tasks/taskhandlers/ComparisonOperationType;)V", "getOperands", "()Ljava/util/List;", "getType", "()Lcom/amazon/rabbit/platform/tasks/taskhandlers/ComparisonOperationType;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "PredicateAdapter", "RabbitPlatformInternal-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Predicate {
    public static final int $stable = 8;
    private final List<JsonElement> operands;
    private final ComparisonOperationType type;

    /* JADX INFO: compiled from: SelectTask.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\"\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/platform/tasks/taskhandlers/Predicate$PredicateAdapter;", "Lcom/google/gson/JsonDeserializer;", "Lcom/amazon/rabbit/platform/tasks/taskhandlers/Predicate;", "<init>", "()V", "deserialize", "jsonElement", "Lcom/google/gson/JsonElement;", "typeOfT", "Ljava/lang/reflect/Type;", "context", "Lcom/google/gson/JsonDeserializationContext;", "RabbitPlatformInternal-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class PredicateAdapter implements JsonDeserializer<Predicate> {
        public static final int $stable = 0;

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.JsonDeserializer
        public Predicate deserialize(JsonElement jsonElement, Type typeOfT, JsonDeserializationContext context) {
            Intrinsics.checkNotNullParameter(jsonElement, "jsonElement");
            Intrinsics.checkNotNullParameter(context, "context");
            JsonObject asJsonObject = jsonElement.getAsJsonObject();
            JsonArray asJsonArray = asJsonObject.getAsJsonArray("operands");
            Intrinsics.checkNotNullExpressionValue(asJsonArray, "getAsJsonArray(...)");
            List list = CollectionsKt___CollectionsKt.toList(asJsonArray);
            String asString = asJsonObject.getAsJsonPrimitive("type").getAsString();
            Intrinsics.checkNotNull(asString);
            Locale locale = Locale.ENGLISH;
            String strM = AmbiguousColumnResolver$$ExternalSyntheticOutline0.m(locale, "ENGLISH", asString, locale, "toLowerCase(...)");
            return new Predicate(list, Intrinsics.areEqual(strM, "in") ? ComparisonOperationType.IN : ComparisonOperationType.valueOf(strM));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Predicate(List<? extends JsonElement> operands, ComparisonOperationType type) {
        Intrinsics.checkNotNullParameter(operands, "operands");
        Intrinsics.checkNotNullParameter(type, "type");
        this.operands = operands;
        this.type = type;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Predicate copy$default(Predicate predicate, List list, ComparisonOperationType comparisonOperationType, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = predicate.operands;
        }
        if ((i2 & 2) != 0) {
            comparisonOperationType = predicate.type;
        }
        return predicate.copy(list, comparisonOperationType);
    }

    public final List<JsonElement> component1() {
        return this.operands;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ComparisonOperationType getType() {
        return this.type;
    }

    public final Predicate copy(List<? extends JsonElement> operands, ComparisonOperationType type) {
        Intrinsics.checkNotNullParameter(operands, "operands");
        Intrinsics.checkNotNullParameter(type, "type");
        return new Predicate(operands, type);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Predicate)) {
            return false;
        }
        Predicate predicate = (Predicate) other;
        return Intrinsics.areEqual(this.operands, predicate.operands) && this.type == predicate.type;
    }

    public final List<JsonElement> getOperands() {
        return this.operands;
    }

    public final ComparisonOperationType getType() {
        return this.type;
    }

    public int hashCode() {
        return this.type.hashCode() + (this.operands.hashCode() * 31);
    }

    public String toString() {
        return "Predicate(operands=" + this.operands + ", type=" + this.type + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
