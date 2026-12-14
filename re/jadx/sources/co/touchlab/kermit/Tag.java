package co.touchlab.kermit;

import com.amazon.rabbit.android.minerva.MinervaWrapper$$ExternalSyntheticLambda3;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MessageStringFormatter.kt */
/* JADX INFO: loaded from: classes22.dex */
@JvmInline
public final class Tag {
    public final String tag;

    public /* synthetic */ Tag(String str) {
        this.tag = str;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ Tag m10544boximpl(String str) {
        return new Tag(str);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static String m10545constructorimpl(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        return tag;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m10546equalsimpl(String str, Object obj) {
        return (obj instanceof Tag) && Intrinsics.areEqual(str, ((Tag) obj).tag);
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m10547equalsimpl0(String str, String str2) {
        return Intrinsics.areEqual(str, str2);
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m10548hashCodeimpl(String str) {
        return str.hashCode();
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m10549toStringimpl(String str) {
        return MinervaWrapper$$ExternalSyntheticLambda3.m("Tag(tag=", str, ')');
    }

    public final boolean equals(Object obj) {
        return m10546equalsimpl(this.tag, obj);
    }

    public final int hashCode() {
        return m10548hashCodeimpl(this.tag);
    }

    public final String toString() {
        return m10549toStringimpl(this.tag);
    }
}
