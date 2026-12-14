package com.citibox.ble.log;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LogMessage.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\r\u000e\u000f\u0010\u0011\u0012B\u0007\b\u0004¢\u0006\u0002\u0010\u0002R\u0012\u0010\u0003\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0012\u0010\u0007\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u0004\u0018\u00010\nX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f\u0082\u0001\u0006\u0013\u0014\u0015\u0016\u0017\u0018¨\u0006\u0019"}, d2 = {"Lcom/citibox/ble/log/LogMessage;", "", "()V", "message", "", "getMessage", "()Ljava/lang/String;", "tag", "getTag", "throwable", "", "getThrowable", "()Ljava/lang/Throwable;", "Assert", "Debug", "Error", "Info", "Verbose", "Warning", "Lcom/citibox/ble/log/LogMessage$Assert;", "Lcom/citibox/ble/log/LogMessage$Debug;", "Lcom/citibox/ble/log/LogMessage$Error;", "Lcom/citibox/ble/log/LogMessage$Info;", "Lcom/citibox/ble/log/LogMessage$Verbose;", "Lcom/citibox/ble/log/LogMessage$Warning;", "android-ble_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class LogMessage {

    /* JADX INFO: compiled from: LogMessage.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J)\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u0014\u0010\u0006\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/citibox/ble/log/LogMessage$Assert;", "Lcom/citibox/ble/log/LogMessage;", "throwable", "", "tag", "", "message", "(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "getTag", "getThrowable", "()Ljava/lang/Throwable;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "android-ble_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class Assert extends LogMessage {
        public final String message;
        public final String tag;
        public final Throwable throwable;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Assert(Throwable th, String tag, String message) {
            super(null);
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(message, "message");
            this.throwable = th;
            this.tag = tag;
            this.message = message;
        }

        public static /* synthetic */ Assert copy$default(Assert r0, Throwable th, String str, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                th = r0.throwable;
            }
            if ((i2 & 2) != 0) {
                str = r0.tag;
            }
            if ((i2 & 4) != 0) {
                str2 = r0.message;
            }
            return r0.copy(th, str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Throwable getThrowable() {
            return this.throwable;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTag() {
            return this.tag;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        public final Assert copy(Throwable throwable, String tag, String message) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(message, "message");
            return new Assert(throwable, tag, message);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Assert)) {
                return false;
            }
            Assert r5 = (Assert) other;
            return Intrinsics.areEqual(this.throwable, r5.throwable) && Intrinsics.areEqual(this.tag, r5.tag) && Intrinsics.areEqual(this.message, r5.message);
        }

        @Override // com.citibox.ble.log.LogMessage
        public String getMessage() {
            return this.message;
        }

        @Override // com.citibox.ble.log.LogMessage
        public String getTag() {
            return this.tag;
        }

        @Override // com.citibox.ble.log.LogMessage
        public Throwable getThrowable() {
            return this.throwable;
        }

        public int hashCode() {
            Throwable th = this.throwable;
            return this.message.hashCode() + c$$ExternalSyntheticOutline0.m((th == null ? 0 : th.hashCode()) * 31, 31, this.tag);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("Assert(throwable=");
            sb.append(this.throwable);
            sb.append(", tag=");
            sb.append(this.tag);
            sb.append(", message=");
            return G$$ExternalSyntheticOutline0.m(sb, this.message, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: LogMessage.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J)\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u0014\u0010\u0006\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/citibox/ble/log/LogMessage$Debug;", "Lcom/citibox/ble/log/LogMessage;", "throwable", "", "tag", "", "message", "(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "getTag", "getThrowable", "()Ljava/lang/Throwable;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "android-ble_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class Debug extends LogMessage {
        public final String message;
        public final String tag;
        public final Throwable throwable;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Debug(Throwable th, String tag, String message) {
            super(null);
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(message, "message");
            this.throwable = th;
            this.tag = tag;
            this.message = message;
        }

        public static /* synthetic */ Debug copy$default(Debug debug, Throwable th, String str, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                th = debug.throwable;
            }
            if ((i2 & 2) != 0) {
                str = debug.tag;
            }
            if ((i2 & 4) != 0) {
                str2 = debug.message;
            }
            return debug.copy(th, str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Throwable getThrowable() {
            return this.throwable;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTag() {
            return this.tag;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        public final Debug copy(Throwable throwable, String tag, String message) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(message, "message");
            return new Debug(throwable, tag, message);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Debug)) {
                return false;
            }
            Debug debug = (Debug) other;
            return Intrinsics.areEqual(this.throwable, debug.throwable) && Intrinsics.areEqual(this.tag, debug.tag) && Intrinsics.areEqual(this.message, debug.message);
        }

        @Override // com.citibox.ble.log.LogMessage
        public String getMessage() {
            return this.message;
        }

        @Override // com.citibox.ble.log.LogMessage
        public String getTag() {
            return this.tag;
        }

        @Override // com.citibox.ble.log.LogMessage
        public Throwable getThrowable() {
            return this.throwable;
        }

        public int hashCode() {
            Throwable th = this.throwable;
            return this.message.hashCode() + c$$ExternalSyntheticOutline0.m((th == null ? 0 : th.hashCode()) * 31, 31, this.tag);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("Debug(throwable=");
            sb.append(this.throwable);
            sb.append(", tag=");
            sb.append(this.tag);
            sb.append(", message=");
            return G$$ExternalSyntheticOutline0.m(sb, this.message, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: LogMessage.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J)\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u0014\u0010\u0006\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/citibox/ble/log/LogMessage$Error;", "Lcom/citibox/ble/log/LogMessage;", "throwable", "", "tag", "", "message", "(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "getTag", "getThrowable", "()Ljava/lang/Throwable;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "android-ble_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class Error extends LogMessage {
        public final String message;
        public final String tag;
        public final Throwable throwable;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(Throwable th, String tag, String message) {
            super(null);
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(message, "message");
            this.throwable = th;
            this.tag = tag;
            this.message = message;
        }

        public static /* synthetic */ Error copy$default(Error error, Throwable th, String str, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                th = error.throwable;
            }
            if ((i2 & 2) != 0) {
                str = error.tag;
            }
            if ((i2 & 4) != 0) {
                str2 = error.message;
            }
            return error.copy(th, str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Throwable getThrowable() {
            return this.throwable;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTag() {
            return this.tag;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        public final Error copy(Throwable throwable, String tag, String message) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(message, "message");
            return new Error(throwable, tag, message);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Error)) {
                return false;
            }
            Error error = (Error) other;
            return Intrinsics.areEqual(this.throwable, error.throwable) && Intrinsics.areEqual(this.tag, error.tag) && Intrinsics.areEqual(this.message, error.message);
        }

        @Override // com.citibox.ble.log.LogMessage
        public String getMessage() {
            return this.message;
        }

        @Override // com.citibox.ble.log.LogMessage
        public String getTag() {
            return this.tag;
        }

        @Override // com.citibox.ble.log.LogMessage
        public Throwable getThrowable() {
            return this.throwable;
        }

        public int hashCode() {
            Throwable th = this.throwable;
            return this.message.hashCode() + c$$ExternalSyntheticOutline0.m((th == null ? 0 : th.hashCode()) * 31, 31, this.tag);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("Error(throwable=");
            sb.append(this.throwable);
            sb.append(", tag=");
            sb.append(this.tag);
            sb.append(", message=");
            return G$$ExternalSyntheticOutline0.m(sb, this.message, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: LogMessage.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J)\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u0014\u0010\u0006\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/citibox/ble/log/LogMessage$Info;", "Lcom/citibox/ble/log/LogMessage;", "throwable", "", "tag", "", "message", "(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "getTag", "getThrowable", "()Ljava/lang/Throwable;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "android-ble_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class Info extends LogMessage {
        public final String message;
        public final String tag;
        public final Throwable throwable;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Info(Throwable th, String tag, String message) {
            super(null);
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(message, "message");
            this.throwable = th;
            this.tag = tag;
            this.message = message;
        }

        public static /* synthetic */ Info copy$default(Info info, Throwable th, String str, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                th = info.throwable;
            }
            if ((i2 & 2) != 0) {
                str = info.tag;
            }
            if ((i2 & 4) != 0) {
                str2 = info.message;
            }
            return info.copy(th, str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Throwable getThrowable() {
            return this.throwable;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTag() {
            return this.tag;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        public final Info copy(Throwable throwable, String tag, String message) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(message, "message");
            return new Info(throwable, tag, message);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Info)) {
                return false;
            }
            Info info = (Info) other;
            return Intrinsics.areEqual(this.throwable, info.throwable) && Intrinsics.areEqual(this.tag, info.tag) && Intrinsics.areEqual(this.message, info.message);
        }

        @Override // com.citibox.ble.log.LogMessage
        public String getMessage() {
            return this.message;
        }

        @Override // com.citibox.ble.log.LogMessage
        public String getTag() {
            return this.tag;
        }

        @Override // com.citibox.ble.log.LogMessage
        public Throwable getThrowable() {
            return this.throwable;
        }

        public int hashCode() {
            Throwable th = this.throwable;
            return this.message.hashCode() + c$$ExternalSyntheticOutline0.m((th == null ? 0 : th.hashCode()) * 31, 31, this.tag);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("Info(throwable=");
            sb.append(this.throwable);
            sb.append(", tag=");
            sb.append(this.tag);
            sb.append(", message=");
            return G$$ExternalSyntheticOutline0.m(sb, this.message, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: LogMessage.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J)\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u0014\u0010\u0006\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/citibox/ble/log/LogMessage$Verbose;", "Lcom/citibox/ble/log/LogMessage;", "throwable", "", "tag", "", "message", "(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "getTag", "getThrowable", "()Ljava/lang/Throwable;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "android-ble_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class Verbose extends LogMessage {
        public final String message;
        public final String tag;
        public final Throwable throwable;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Verbose(Throwable th, String tag, String message) {
            super(null);
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(message, "message");
            this.throwable = th;
            this.tag = tag;
            this.message = message;
        }

        public static /* synthetic */ Verbose copy$default(Verbose verbose, Throwable th, String str, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                th = verbose.throwable;
            }
            if ((i2 & 2) != 0) {
                str = verbose.tag;
            }
            if ((i2 & 4) != 0) {
                str2 = verbose.message;
            }
            return verbose.copy(th, str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Throwable getThrowable() {
            return this.throwable;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTag() {
            return this.tag;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        public final Verbose copy(Throwable throwable, String tag, String message) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(message, "message");
            return new Verbose(throwable, tag, message);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Verbose)) {
                return false;
            }
            Verbose verbose = (Verbose) other;
            return Intrinsics.areEqual(this.throwable, verbose.throwable) && Intrinsics.areEqual(this.tag, verbose.tag) && Intrinsics.areEqual(this.message, verbose.message);
        }

        @Override // com.citibox.ble.log.LogMessage
        public String getMessage() {
            return this.message;
        }

        @Override // com.citibox.ble.log.LogMessage
        public String getTag() {
            return this.tag;
        }

        @Override // com.citibox.ble.log.LogMessage
        public Throwable getThrowable() {
            return this.throwable;
        }

        public int hashCode() {
            Throwable th = this.throwable;
            return this.message.hashCode() + c$$ExternalSyntheticOutline0.m((th == null ? 0 : th.hashCode()) * 31, 31, this.tag);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("Verbose(throwable=");
            sb.append(this.throwable);
            sb.append(", tag=");
            sb.append(this.tag);
            sb.append(", message=");
            return G$$ExternalSyntheticOutline0.m(sb, this.message, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: LogMessage.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J)\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u0014\u0010\u0006\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/citibox/ble/log/LogMessage$Warning;", "Lcom/citibox/ble/log/LogMessage;", "throwable", "", "tag", "", "message", "(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "getTag", "getThrowable", "()Ljava/lang/Throwable;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "android-ble_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class Warning extends LogMessage {
        public final String message;
        public final String tag;
        public final Throwable throwable;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Warning(Throwable th, String tag, String message) {
            super(null);
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(message, "message");
            this.throwable = th;
            this.tag = tag;
            this.message = message;
        }

        public static /* synthetic */ Warning copy$default(Warning warning, Throwable th, String str, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                th = warning.throwable;
            }
            if ((i2 & 2) != 0) {
                str = warning.tag;
            }
            if ((i2 & 4) != 0) {
                str2 = warning.message;
            }
            return warning.copy(th, str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Throwable getThrowable() {
            return this.throwable;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTag() {
            return this.tag;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        public final Warning copy(Throwable throwable, String tag, String message) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(message, "message");
            return new Warning(throwable, tag, message);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Warning)) {
                return false;
            }
            Warning warning = (Warning) other;
            return Intrinsics.areEqual(this.throwable, warning.throwable) && Intrinsics.areEqual(this.tag, warning.tag) && Intrinsics.areEqual(this.message, warning.message);
        }

        @Override // com.citibox.ble.log.LogMessage
        public String getMessage() {
            return this.message;
        }

        @Override // com.citibox.ble.log.LogMessage
        public String getTag() {
            return this.tag;
        }

        @Override // com.citibox.ble.log.LogMessage
        public Throwable getThrowable() {
            return this.throwable;
        }

        public int hashCode() {
            Throwable th = this.throwable;
            return this.message.hashCode() + c$$ExternalSyntheticOutline0.m((th == null ? 0 : th.hashCode()) * 31, 31, this.tag);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("Warning(throwable=");
            sb.append(this.throwable);
            sb.append(", tag=");
            sb.append(this.tag);
            sb.append(", message=");
            return G$$ExternalSyntheticOutline0.m(sb, this.message, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private LogMessage() {
    }

    public /* synthetic */ LogMessage(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract String getMessage();

    public abstract String getTag();

    public abstract Throwable getThrowable();
}
