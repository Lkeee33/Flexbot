package com.amazon.rabbit.asl.interpreter;

import androidx.camera.core.impl.AutoValue_Config_Option$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.asl.interpreter.internal.JsonObjectContext;
import com.amazon.rabbit.asl.model.StateMachine;
import com.amazon.rabbit.platform.tasks.HistoryManagerImpl;
import com.google.gson.JsonElement;
import java.util.Date;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: Interpreter.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u0000 \r2\u00020\u0001:\u0005\r\u000e\u000f\u0010\u0011J\u0018\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0007H¦@¢\u0006\u0002\u0010\tJ\u0016\u0010\u0006\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH¦@¢\u0006\u0002\u0010\fR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/asl/interpreter/Interpreter;", "", "parameterParser", "Lcom/amazon/rabbit/asl/interpreter/JsonPathParameterParser;", "getParameterParser", "()Lcom/amazon/rabbit/asl/interpreter/JsonPathParameterParser;", "execute", "Lcom/google/gson/JsonElement;", HistoryManagerImpl.INPUT_KEY, "(Lcom/google/gson/JsonElement;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/amazon/rabbit/asl/interpreter/Interpreter$Step;", "step", "(Lcom/amazon/rabbit/asl/interpreter/Interpreter$Step;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "Step", "TaskDispatcher", "IntrinsicFunctionDispatcher", "Context", "RabbitAndroidStatesLanguage_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface Interpreter {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: Interpreter.kt */
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\\\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0017\u001a\u00020\u0018¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/asl/interpreter/Interpreter$Companion;", "", "<init>", "()V", "from", "Lcom/amazon/rabbit/asl/interpreter/Interpreter;", "stateMachine", "Lcom/amazon/rabbit/asl/model/StateMachine;", "taskDispatcher", "Lcom/amazon/rabbit/asl/interpreter/Interpreter$TaskDispatcher;", "intrinsicFunctionDispatcher", "Lcom/amazon/rabbit/asl/interpreter/Interpreter$IntrinsicFunctionDispatcher;", "historyListener", "Lcom/amazon/rabbit/asl/interpreter/StateMachineHistoryListener;", "listener", "Lcom/amazon/rabbit/asl/interpreter/StateMachineListener;", "context", "Lcom/amazon/rabbit/asl/interpreter/Interpreter$Context;", "jsonPathParser", "Lcom/amazon/rabbit/asl/interpreter/JsonPathParser;", "currentTime", "Lkotlin/Function0;", "Ljava/util/Date;", "interpreterId", "", "RabbitAndroidStatesLanguage_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Date from$lambda$0() {
            return new Date();
        }

        public final Interpreter from(StateMachine stateMachine, TaskDispatcher taskDispatcher, IntrinsicFunctionDispatcher intrinsicFunctionDispatcher, StateMachineHistoryListener historyListener, StateMachineListener listener, Context context, JsonPathParser jsonPathParser, Function0<? extends Date> currentTime, String interpreterId) {
            Intrinsics.checkNotNullParameter(stateMachine, "stateMachine");
            Intrinsics.checkNotNullParameter(taskDispatcher, "taskDispatcher");
            Intrinsics.checkNotNullParameter(historyListener, "historyListener");
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(jsonPathParser, "jsonPathParser");
            Intrinsics.checkNotNullParameter(currentTime, "currentTime");
            Intrinsics.checkNotNullParameter(interpreterId, "interpreterId");
            return new InterpreterInternal(stateMachine, taskDispatcher, context, historyListener, listener, JsonPathKt.parameterParser(jsonPathParser, intrinsicFunctionDispatcher), currentTime, interpreterId);
        }
    }

    /* JADX INFO: compiled from: Interpreter.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012Jl\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2.\b\u0002\u0010\r\u001a(\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u000ej\u0004\u0018\u0001`\u0010H¦@¢\u0006\u0002\u0010\u0011¨\u0006\u0013À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/asl/interpreter/Interpreter$Context;", "", "getValue", "Lkotlin/Pair;", "Lcom/google/gson/JsonElement;", "Lkotlinx/coroutines/flow/Flow;", "", "jsonPath", "", "jsonPathParser", "Lcom/amazon/rabbit/asl/interpreter/JsonPathParser;", "asFlow", "", "parameterParser", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "Lcom/amazon/rabbit/asl/interpreter/ParameterParser;", "(Ljava/lang/String;Lcom/amazon/rabbit/asl/interpreter/JsonPathParser;ZLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "RabbitAndroidStatesLanguage_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Context {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = Companion.$$INSTANCE;

        /* JADX INFO: compiled from: Interpreter.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/asl/interpreter/Interpreter$Context$Companion;", "", "<init>", "()V", "from", "Lcom/amazon/rabbit/asl/interpreter/Interpreter$Context;", "jsonObject", "Lcom/google/gson/JsonElement;", "RabbitAndroidStatesLanguage_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();

            private Companion() {
            }

            public final Context from(JsonElement jsonObject) {
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                return new JsonObjectContext(jsonObject);
            }
        }

        /* JADX INFO: compiled from: Interpreter.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class DefaultImpls {
        }

        /* JADX WARN: Multi-variable type inference failed */
        static /* synthetic */ Object getValue$default(Context context, String str, JsonPathParser jsonPathParser, boolean z2, Function2 function2, Continuation continuation, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getValue");
            }
            if ((i2 & 4) != 0) {
                z2 = false;
            }
            boolean z3 = z2;
            if ((i2 & 8) != 0) {
                function2 = null;
            }
            return context.getValue(str, jsonPathParser, z3, function2, continuation);
        }

        Object getValue(String str, JsonPathParser jsonPathParser, boolean z2, Function2<? super JsonElement, ? super Continuation<? super JsonElement>, ? extends Object> function2, Continuation<? super Pair<? extends JsonElement, ? extends Flow<Unit>>> continuation);
    }

    /* JADX INFO: compiled from: Interpreter.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J,\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\u0006\u0010\b\u001a\u00020\tH¦@¢\u0006\u0002\u0010\n¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/asl/interpreter/Interpreter$IntrinsicFunctionDispatcher;", "", "invokeFunction", "Lcom/google/gson/JsonElement;", "name", "", "arguments", "", "parameterParser", "Lcom/amazon/rabbit/asl/interpreter/JsonPathParameterParser;", "(Ljava/lang/String;[Lcom/google/gson/JsonElement;Lcom/amazon/rabbit/asl/interpreter/JsonPathParameterParser;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "RabbitAndroidStatesLanguage_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface IntrinsicFunctionDispatcher {
        Object invokeFunction(String str, JsonElement[] jsonElementArr, JsonPathParameterParser jsonPathParameterParser, Continuation<? super JsonElement> continuation);
    }

    /* JADX INFO: compiled from: Interpreter.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÆ\u0003J+\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/asl/interpreter/Interpreter$Step;", "", "state", "", HistoryManagerImpl.INPUT_KEY, "Lcom/google/gson/JsonElement;", HistoryManagerImpl.DATA_KEY, "<init>", "(Ljava/lang/String;Lcom/google/gson/JsonElement;Ljava/lang/Object;)V", "getState", "()Ljava/lang/String;", "getInput", "()Lcom/google/gson/JsonElement;", "getDispatcherData", "()Ljava/lang/Object;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidStatesLanguage_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Step {
        private final Object dispatcherData;
        private final JsonElement input;
        private final String state;

        public Step(String str, JsonElement input, Object obj) {
            Intrinsics.checkNotNullParameter(input, "input");
            this.state = str;
            this.input = input;
            this.dispatcherData = obj;
        }

        public /* synthetic */ Step(String str, JsonElement jsonElement, Object obj, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, jsonElement, (i2 & 4) != 0 ? null : obj);
        }

        public static /* synthetic */ Step copy$default(Step step, String str, JsonElement jsonElement, Object obj, int i2, Object obj2) {
            if ((i2 & 1) != 0) {
                str = step.state;
            }
            if ((i2 & 2) != 0) {
                jsonElement = step.input;
            }
            if ((i2 & 4) != 0) {
                obj = step.dispatcherData;
            }
            return step.copy(str, jsonElement, obj);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getState() {
            return this.state;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final JsonElement getInput() {
            return this.input;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Object getDispatcherData() {
            return this.dispatcherData;
        }

        public final Step copy(String state, JsonElement input, Object dispatcherData) {
            Intrinsics.checkNotNullParameter(input, "input");
            return new Step(state, input, dispatcherData);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Step)) {
                return false;
            }
            Step step = (Step) other;
            return Intrinsics.areEqual(this.state, step.state) && Intrinsics.areEqual(this.input, step.input) && Intrinsics.areEqual(this.dispatcherData, step.dispatcherData);
        }

        public final Object getDispatcherData() {
            return this.dispatcherData;
        }

        public final JsonElement getInput() {
            return this.input;
        }

        public final String getState() {
            return this.state;
        }

        public int hashCode() {
            String str = this.state;
            int iHashCode = (this.input.hashCode() + ((str == null ? 0 : str.hashCode()) * 31)) * 31;
            Object obj = this.dispatcherData;
            return iHashCode + (obj != null ? obj.hashCode() : 0);
        }

        public String toString() {
            String str = this.state;
            JsonElement jsonElement = this.input;
            Object obj = this.dispatcherData;
            StringBuilder sb = new StringBuilder("Step(state=");
            sb.append(str);
            sb.append(", input=");
            sb.append(jsonElement);
            sb.append(", dispatcherData=");
            return AutoValue_Config_Option$$ExternalSyntheticOutline0.m(sb, obj, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: Interpreter.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\bf\u0018\u00002\u00020\u0001J`\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u000728\u0010\b\u001a4\b\u0001\u0012\u0004\u0012\u00020\n\u0012 \u0012\u001e\u0012\u001a\u0012\u0018\u0012\u0004\u0012\u00020\u0003\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\r0\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\t2\u0006\u0010\u000e\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H&¨\u0006\u0014À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/asl/interpreter/Interpreter$TaskDispatcher;", "", "executeTask", "Lcom/google/gson/JsonElement;", "step", "Lcom/amazon/rabbit/asl/interpreter/Interpreter$Step;", "resource", "", HistoryManagerImpl.INPUT_KEY, "Lkotlin/Function2;", "", "Lkotlin/coroutines/Continuation;", "Lkotlin/Pair;", "Lkotlinx/coroutines/flow/Flow;", "interpreterId", "(Lcom/amazon/rabbit/asl/interpreter/Interpreter$Step;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cancelTask", "", "throwable", "", "RabbitAndroidStatesLanguage_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface TaskDispatcher {
        void cancelTask(Throwable throwable);

        Object executeTask(Step step, String str, Function2<? super Boolean, ? super Continuation<? super Pair<? extends JsonElement, ? extends Flow<? extends JsonElement>>>, ? extends Object> function2, String str2, Continuation<? super JsonElement> continuation);
    }

    Object execute(Step step, Continuation<? super Step> continuation);

    Object execute(JsonElement jsonElement, Continuation<? super JsonElement> continuation);

    JsonPathParameterParser getParameterParser();
}
