package co.touchlab.kermit;

import com.amazon.rabbit.android.minerva.MinervaWrapper$$ExternalSyntheticLambda3;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MessageStringFormatter.kt */
/* JADX INFO: loaded from: classes22.dex */
@JvmInline
public final class Message {
    public final String message;

    public /* synthetic */ Message(String str) {
        this.message = str;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ Message m10536boximpl(String str) {
        return new Message(str);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static String m10537constructorimpl(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        return message;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m10538equalsimpl(String str, Object obj) {
        return (obj instanceof Message) && Intrinsics.areEqual(str, ((Message) obj).message);
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m10539equalsimpl0(String str, String str2) {
        return Intrinsics.areEqual(str, str2);
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m10540hashCodeimpl(String str) {
        return str.hashCode();
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m10541toStringimpl(String str) {
        return MinervaWrapper$$ExternalSyntheticLambda3.m("Message(message=", str, ')');
    }

    public final boolean equals(Object obj) {
        return m10538equalsimpl(this.message, obj);
    }

    public final int hashCode() {
        return m10540hashCodeimpl(this.message);
    }

    public final String toString() {
        return m10541toStringimpl(this.message);
    }
}
