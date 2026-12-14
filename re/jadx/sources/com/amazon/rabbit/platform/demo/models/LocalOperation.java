package com.amazon.rabbit.platform.demo.models;

import com.amazon.rabbit.android.guidance.DriverGuidanceExecutorFragmentKt;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.platform.tasks.HistoryManagerImpl;
import com.google.gson.JsonObject;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LocalOperation.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0002\n\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/platform/demo/models/LocalOperation;", "", DriverGuidanceExecutorFragmentKt.STATE_MACHINE_NAME, "", "<init>", "(Ljava/lang/String;)V", "getStateMachineName", "()Ljava/lang/String;", "Remove", "Add", "Lcom/amazon/rabbit/platform/demo/models/LocalOperation$Add;", "Lcom/amazon/rabbit/platform/demo/models/LocalOperation$Remove;", "RabbitPlatformDemoLib-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class LocalOperation {
    private final String stateMachineName;

    /* JADX INFO: compiled from: LocalOperation.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/platform/demo/models/LocalOperation$Add;", "Lcom/amazon/rabbit/platform/demo/models/LocalOperation;", DriverGuidanceExecutorFragmentKt.STATE_MACHINE_NAME, "", HistoryManagerImpl.INPUT_KEY, "Lcom/google/gson/JsonObject;", "<init>", "(Ljava/lang/String;Lcom/google/gson/JsonObject;)V", "getStateMachineName", "()Ljava/lang/String;", "getInput", "()Lcom/google/gson/JsonObject;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitPlatformDemoLib-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Add extends LocalOperation {
        private final JsonObject input;
        private final String stateMachineName;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Add(String stateMachineName, JsonObject input) {
            super(stateMachineName, null);
            Intrinsics.checkNotNullParameter(stateMachineName, "stateMachineName");
            Intrinsics.checkNotNullParameter(input, "input");
            this.stateMachineName = stateMachineName;
            this.input = input;
        }

        public static /* synthetic */ Add copy$default(Add add, String str, JsonObject jsonObject, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = add.stateMachineName;
            }
            if ((i2 & 2) != 0) {
                jsonObject = add.input;
            }
            return add.copy(str, jsonObject);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStateMachineName() {
            return this.stateMachineName;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final JsonObject getInput() {
            return this.input;
        }

        public final Add copy(String stateMachineName, JsonObject input) {
            Intrinsics.checkNotNullParameter(stateMachineName, "stateMachineName");
            Intrinsics.checkNotNullParameter(input, "input");
            return new Add(stateMachineName, input);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Add)) {
                return false;
            }
            Add add = (Add) other;
            return Intrinsics.areEqual(this.stateMachineName, add.stateMachineName) && Intrinsics.areEqual(this.input, add.input);
        }

        public final JsonObject getInput() {
            return this.input;
        }

        @Override // com.amazon.rabbit.platform.demo.models.LocalOperation
        public String getStateMachineName() {
            return this.stateMachineName;
        }

        public int hashCode() {
            return this.input.hashCode() + (this.stateMachineName.hashCode() * 31);
        }

        public String toString() {
            return "Add(stateMachineName=" + this.stateMachineName + ", input=" + this.input + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: LocalOperation.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/platform/demo/models/LocalOperation$Remove;", "Lcom/amazon/rabbit/platform/demo/models/LocalOperation;", DriverGuidanceExecutorFragmentKt.STATE_MACHINE_NAME, "", "<init>", "(Ljava/lang/String;)V", "getStateMachineName", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitPlatformDemoLib-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Remove extends LocalOperation {
        private final String stateMachineName;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Remove(String stateMachineName) {
            super(stateMachineName, null);
            Intrinsics.checkNotNullParameter(stateMachineName, "stateMachineName");
            this.stateMachineName = stateMachineName;
        }

        public static /* synthetic */ Remove copy$default(Remove remove, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = remove.stateMachineName;
            }
            return remove.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStateMachineName() {
            return this.stateMachineName;
        }

        public final Remove copy(String stateMachineName) {
            Intrinsics.checkNotNullParameter(stateMachineName, "stateMachineName");
            return new Remove(stateMachineName);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Remove) && Intrinsics.areEqual(this.stateMachineName, ((Remove) other).stateMachineName);
        }

        @Override // com.amazon.rabbit.platform.demo.models.LocalOperation
        public String getStateMachineName() {
            return this.stateMachineName;
        }

        public int hashCode() {
            return this.stateMachineName.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("Remove(stateMachineName=", this.stateMachineName, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private LocalOperation(String str) {
        this.stateMachineName = str;
    }

    public /* synthetic */ LocalOperation(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    public String getStateMachineName() {
        return this.stateMachineName;
    }
}
