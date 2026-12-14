package com.amazon.rabbit.platform.tasks.statemachine;

import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.animation.AnimatedContentKt$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.fragment.app.Fragment;
import com.amazon.rabbit.android.error.ErrorCode;
import com.amazon.rabbit.android.guidance.DriverGuidanceExecutorFragmentKt;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.performance.TtidLifecycleHandler;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p.c$$ExternalSyntheticLambda1;
import p.c$$ExternalSyntheticLambda2;

/* JADX INFO: compiled from: StateMachineLaunchRequest.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b*\b\u0087\b\u0018\u0000 =2\u00020\u0001:\u0001=Bw\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\"\b\u0002\u0010\u0006\u001a\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007j\u0004\u0018\u0001`\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0005HÆ\u0003J#\u00101\u001a\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007j\u0004\u0018\u0001`\u000bHÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u0010\u00104\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0002\u0010$J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00106\u001a\u00020\u0014HÆ\u0003J\u0080\u0001\u00107\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\"\b\u0002\u0010\u0006\u001a\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007j\u0004\u0018\u0001`\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u0014HÆ\u0001¢\u0006\u0002\u00108J\u0014\u00109\u001a\u00020\u00142\b\u0010:\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010;\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010<\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR4\u0010\u0006\u001a\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007j\u0004\u0018\u0001`\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u001e\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u0010\n\u0002\u0010'\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0018\"\u0004\b)\u0010*R\u001a\u0010\u0013\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.¨\u0006>"}, d2 = {"Lcom/amazon/rabbit/platform/tasks/statemachine/StateMachineLaunchRequest;", "", DriverGuidanceExecutorFragmentKt.STATE_MACHINE_NAME, "", DriverGuidanceExecutorFragmentKt.STATE_MACHINE_INPUT, "Lcom/google/gson/JsonObject;", "stateMachineOutput", "Lkotlin/Function1;", "Lkotlin/Result;", "Lcom/google/gson/JsonElement;", "", "Lcom/amazon/rabbit/platform/tasks/statemachine/StateMachineCompleteCallback;", "activity", "Landroidx/appcompat/app/AppCompatActivity;", TtidLifecycleHandler.COMPONENT_FRAGMENT, "Landroidx/fragment/app/Fragment;", "containerId", "", "intrinsicId", "terminateExistingRequest", "", "<init>", "(Ljava/lang/String;Lcom/google/gson/JsonObject;Lkotlin/jvm/functions/Function1;Landroidx/appcompat/app/AppCompatActivity;Landroidx/fragment/app/Fragment;Ljava/lang/Integer;Ljava/lang/String;Z)V", "getStateMachineName", "()Ljava/lang/String;", "getStateMachineInput", "()Lcom/google/gson/JsonObject;", "getStateMachineOutput", "()Lkotlin/jvm/functions/Function1;", "setStateMachineOutput", "(Lkotlin/jvm/functions/Function1;)V", "getActivity", "()Landroidx/appcompat/app/AppCompatActivity;", "getFragment", "()Landroidx/fragment/app/Fragment;", "getContainerId", "()Ljava/lang/Integer;", "setContainerId", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getIntrinsicId", "setIntrinsicId", "(Ljava/lang/String;)V", "getTerminateExistingRequest", "()Z", "setTerminateExistingRequest", "(Z)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Lcom/google/gson/JsonObject;Lkotlin/jvm/functions/Function1;Landroidx/appcompat/app/AppCompatActivity;Landroidx/fragment/app/Fragment;Ljava/lang/Integer;Ljava/lang/String;Z)Lcom/amazon/rabbit/platform/tasks/statemachine/StateMachineLaunchRequest;", "equals", "other", "hashCode", "toString", "Companion", "RabbitPlatform-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class StateMachineLaunchRequest {
    private final AppCompatActivity activity;
    private Integer containerId;
    private final Fragment fragment;
    private String intrinsicId;
    private final JsonObject stateMachineInput;
    private final String stateMachineName;
    private Function1<? super Result<? extends JsonElement>, Unit> stateMachineOutput;
    private boolean terminateExistingRequest;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: StateMachineLaunchRequest.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J;\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0004\b\u000e\u0010\u000fJ;\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0004\b\u000e\u0010\u0012J)\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000e\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/platform/tasks/statemachine/StateMachineLaunchRequest$Companion;", "", "<init>", "()V", "", DriverGuidanceExecutorFragmentKt.STATE_MACHINE_NAME, "Lcom/google/gson/JsonObject;", DriverGuidanceExecutorFragmentKt.STATE_MACHINE_INPUT, "Landroidx/fragment/app/Fragment;", TtidLifecycleHandler.COMPONENT_FRAGMENT, "Lkotlin/Function1;", "Lcom/amazon/rabbit/platform/tasks/statemachine/StateMachineLaunchRequest;", "", "initializer", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "(Ljava/lang/String;Lcom/google/gson/JsonObject;Landroidx/fragment/app/Fragment;Lkotlin/jvm/functions/Function1;)Lcom/amazon/rabbit/platform/tasks/statemachine/StateMachineLaunchRequest;", "Landroidx/appcompat/app/AppCompatActivity;", "activity", "(Ljava/lang/String;Lcom/google/gson/JsonObject;Landroidx/appcompat/app/AppCompatActivity;Lkotlin/jvm/functions/Function1;)Lcom/amazon/rabbit/platform/tasks/statemachine/StateMachineLaunchRequest;", "intrinsicId", "(Ljava/lang/String;Lcom/google/gson/JsonObject;Ljava/lang/String;)Lcom/amazon/rabbit/platform/tasks/statemachine/StateMachineLaunchRequest;", "RabbitPlatform-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ StateMachineLaunchRequest build$default(Companion companion, String str, JsonObject jsonObject, AppCompatActivity appCompatActivity, Function1 function1, int i2, Object obj) {
            if ((i2 & 8) != 0) {
                function1 = new c$$ExternalSyntheticLambda1(5);
            }
            return companion.build(str, jsonObject, appCompatActivity, (Function1<? super StateMachineLaunchRequest, Unit>) function1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ StateMachineLaunchRequest build$default(Companion companion, String str, JsonObject jsonObject, Fragment fragment, Function1 function1, int i2, Object obj) {
            if ((i2 & 8) != 0) {
                function1 = new c$$ExternalSyntheticLambda2(5);
            }
            return companion.build(str, jsonObject, fragment, (Function1<? super StateMachineLaunchRequest, Unit>) function1);
        }

        public static /* synthetic */ StateMachineLaunchRequest build$default(Companion companion, String str, JsonObject jsonObject, String str2, int i2, Object obj) {
            if ((i2 & 4) != 0) {
                str2 = null;
            }
            return companion.build(str, jsonObject, str2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit build$lambda$0(StateMachineLaunchRequest stateMachineLaunchRequest) {
            Intrinsics.checkNotNullParameter(stateMachineLaunchRequest, "<this>");
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit build$lambda$1(StateMachineLaunchRequest stateMachineLaunchRequest) {
            Intrinsics.checkNotNullParameter(stateMachineLaunchRequest, "<this>");
            return Unit.INSTANCE;
        }

        public final StateMachineLaunchRequest build(String stateMachineName, JsonObject stateMachineInput, AppCompatActivity activity, Function1<? super StateMachineLaunchRequest, Unit> initializer) {
            Intrinsics.checkNotNullParameter(stateMachineName, "stateMachineName");
            Intrinsics.checkNotNullParameter(stateMachineInput, "stateMachineInput");
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(initializer, "initializer");
            StateMachineLaunchRequest stateMachineLaunchRequest = new StateMachineLaunchRequest(stateMachineName, stateMachineInput, null, activity, null, null, null, false, ErrorCode.TE_PROVIDER_PREFERENCES_GENERIC, null);
            initializer.invoke(stateMachineLaunchRequest);
            return stateMachineLaunchRequest;
        }

        public final StateMachineLaunchRequest build(String stateMachineName, JsonObject stateMachineInput, Fragment fragment, Function1<? super StateMachineLaunchRequest, Unit> initializer) {
            Intrinsics.checkNotNullParameter(stateMachineName, "stateMachineName");
            Intrinsics.checkNotNullParameter(stateMachineInput, "stateMachineInput");
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            Intrinsics.checkNotNullParameter(initializer, "initializer");
            StateMachineLaunchRequest stateMachineLaunchRequest = new StateMachineLaunchRequest(stateMachineName, stateMachineInput, null, null, fragment, null, null, false, 236, null);
            initializer.invoke(stateMachineLaunchRequest);
            return stateMachineLaunchRequest;
        }

        public final StateMachineLaunchRequest build(String stateMachineName, JsonObject stateMachineInput, String intrinsicId) {
            Intrinsics.checkNotNullParameter(stateMachineName, "stateMachineName");
            Intrinsics.checkNotNullParameter(stateMachineInput, "stateMachineInput");
            return new StateMachineLaunchRequest(stateMachineName, stateMachineInput, null, null, null, null, intrinsicId, false, 188, null);
        }
    }

    private StateMachineLaunchRequest(String str, JsonObject jsonObject, Function1<? super Result<? extends JsonElement>, Unit> function1, AppCompatActivity appCompatActivity, Fragment fragment, Integer num, String str2, boolean z2) {
        this.stateMachineName = str;
        this.stateMachineInput = jsonObject;
        this.stateMachineOutput = function1;
        this.activity = appCompatActivity;
        this.fragment = fragment;
        this.containerId = num;
        this.intrinsicId = str2;
        this.terminateExistingRequest = z2;
    }

    public /* synthetic */ StateMachineLaunchRequest(String str, JsonObject jsonObject, Function1 function1, AppCompatActivity appCompatActivity, Fragment fragment, Integer num, String str2, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, jsonObject, (i2 & 4) != 0 ? null : function1, (i2 & 8) != 0 ? null : appCompatActivity, (i2 & 16) != 0 ? null : fragment, (i2 & 32) != 0 ? null : num, (i2 & 64) != 0 ? null : str2, (i2 & 128) != 0 ? false : z2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StateMachineLaunchRequest copy$default(StateMachineLaunchRequest stateMachineLaunchRequest, String str, JsonObject jsonObject, Function1 function1, AppCompatActivity appCompatActivity, Fragment fragment, Integer num, String str2, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = stateMachineLaunchRequest.stateMachineName;
        }
        if ((i2 & 2) != 0) {
            jsonObject = stateMachineLaunchRequest.stateMachineInput;
        }
        if ((i2 & 4) != 0) {
            function1 = stateMachineLaunchRequest.stateMachineOutput;
        }
        if ((i2 & 8) != 0) {
            appCompatActivity = stateMachineLaunchRequest.activity;
        }
        if ((i2 & 16) != 0) {
            fragment = stateMachineLaunchRequest.fragment;
        }
        if ((i2 & 32) != 0) {
            num = stateMachineLaunchRequest.containerId;
        }
        if ((i2 & 64) != 0) {
            str2 = stateMachineLaunchRequest.intrinsicId;
        }
        if ((i2 & 128) != 0) {
            z2 = stateMachineLaunchRequest.terminateExistingRequest;
        }
        String str3 = str2;
        boolean z3 = z2;
        Fragment fragment2 = fragment;
        Integer num2 = num;
        return stateMachineLaunchRequest.copy(str, jsonObject, function1, appCompatActivity, fragment2, num2, str3, z3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStateMachineName() {
        return this.stateMachineName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final JsonObject getStateMachineInput() {
        return this.stateMachineInput;
    }

    public final Function1<Result<? extends JsonElement>, Unit> component3() {
        return this.stateMachineOutput;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final AppCompatActivity getActivity() {
        return this.activity;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Fragment getFragment() {
        return this.fragment;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getContainerId() {
        return this.containerId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getIntrinsicId() {
        return this.intrinsicId;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getTerminateExistingRequest() {
        return this.terminateExistingRequest;
    }

    public final StateMachineLaunchRequest copy(String stateMachineName, JsonObject stateMachineInput, Function1<? super Result<? extends JsonElement>, Unit> stateMachineOutput, AppCompatActivity activity, Fragment fragment, Integer containerId, String intrinsicId, boolean terminateExistingRequest) {
        Intrinsics.checkNotNullParameter(stateMachineName, "stateMachineName");
        Intrinsics.checkNotNullParameter(stateMachineInput, "stateMachineInput");
        return new StateMachineLaunchRequest(stateMachineName, stateMachineInput, stateMachineOutput, activity, fragment, containerId, intrinsicId, terminateExistingRequest);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StateMachineLaunchRequest)) {
            return false;
        }
        StateMachineLaunchRequest stateMachineLaunchRequest = (StateMachineLaunchRequest) other;
        return Intrinsics.areEqual(this.stateMachineName, stateMachineLaunchRequest.stateMachineName) && Intrinsics.areEqual(this.stateMachineInput, stateMachineLaunchRequest.stateMachineInput) && Intrinsics.areEqual(this.stateMachineOutput, stateMachineLaunchRequest.stateMachineOutput) && Intrinsics.areEqual(this.activity, stateMachineLaunchRequest.activity) && Intrinsics.areEqual(this.fragment, stateMachineLaunchRequest.fragment) && Intrinsics.areEqual(this.containerId, stateMachineLaunchRequest.containerId) && Intrinsics.areEqual(this.intrinsicId, stateMachineLaunchRequest.intrinsicId) && this.terminateExistingRequest == stateMachineLaunchRequest.terminateExistingRequest;
    }

    public final AppCompatActivity getActivity() {
        return this.activity;
    }

    public final Integer getContainerId() {
        return this.containerId;
    }

    public final Fragment getFragment() {
        return this.fragment;
    }

    public final String getIntrinsicId() {
        return this.intrinsicId;
    }

    public final JsonObject getStateMachineInput() {
        return this.stateMachineInput;
    }

    public final String getStateMachineName() {
        return this.stateMachineName;
    }

    public final Function1<Result<? extends JsonElement>, Unit> getStateMachineOutput() {
        return this.stateMachineOutput;
    }

    public final boolean getTerminateExistingRequest() {
        return this.terminateExistingRequest;
    }

    public int hashCode() {
        int iHashCode = (this.stateMachineInput.hashCode() + (this.stateMachineName.hashCode() * 31)) * 31;
        Function1<? super Result<? extends JsonElement>, Unit> function1 = this.stateMachineOutput;
        int iHashCode2 = (iHashCode + (function1 == null ? 0 : function1.hashCode())) * 31;
        AppCompatActivity appCompatActivity = this.activity;
        int iHashCode3 = (iHashCode2 + (appCompatActivity == null ? 0 : appCompatActivity.hashCode())) * 31;
        Fragment fragment = this.fragment;
        int iHashCode4 = (iHashCode3 + (fragment == null ? 0 : fragment.hashCode())) * 31;
        Integer num = this.containerId;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.intrinsicId;
        return Boolean.hashCode(this.terminateExistingRequest) + ((iHashCode5 + (str != null ? str.hashCode() : 0)) * 31);
    }

    public final void setContainerId(Integer num) {
        this.containerId = num;
    }

    public final void setIntrinsicId(String str) {
        this.intrinsicId = str;
    }

    public final void setStateMachineOutput(Function1<? super Result<? extends JsonElement>, Unit> function1) {
        this.stateMachineOutput = function1;
    }

    public final void setTerminateExistingRequest(boolean z2) {
        this.terminateExistingRequest = z2;
    }

    public String toString() {
        String str = this.stateMachineName;
        JsonObject jsonObject = this.stateMachineInput;
        Function1<? super Result<? extends JsonElement>, Unit> function1 = this.stateMachineOutput;
        AppCompatActivity appCompatActivity = this.activity;
        Fragment fragment = this.fragment;
        Integer num = this.containerId;
        String str2 = this.intrinsicId;
        boolean z2 = this.terminateExistingRequest;
        StringBuilder sb = new StringBuilder("StateMachineLaunchRequest(stateMachineName=");
        sb.append(str);
        sb.append(", stateMachineInput=");
        sb.append(jsonObject);
        sb.append(", stateMachineOutput=");
        sb.append(function1);
        sb.append(", activity=");
        sb.append(appCompatActivity);
        sb.append(", fragment=");
        sb.append(fragment);
        sb.append(", containerId=");
        sb.append(num);
        sb.append(", intrinsicId=");
        return AnimatedContentKt$$ExternalSyntheticOutline0.m(str2, ", terminateExistingRequest=", CrashDetailKeys.CLOSED_PARENTHESIS, sb, z2);
    }
}
