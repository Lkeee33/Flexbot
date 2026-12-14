package com.withpersona.sdk2.jsonlogic.array;

import a.F$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.accesscommontypes.DeviceSetting$Builder$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JoinToString.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class JoinToStringArguments {
    public final List<Object> elementsToJoin;
    public final int limit;
    public final String postfix;
    public final String prefix;
    public final String separator;
    public final String truncated;

    public JoinToStringArguments(int i2, String separator, String prefix, String postfix, String truncated, List elementsToJoin) {
        Intrinsics.checkNotNullParameter(elementsToJoin, "elementsToJoin");
        Intrinsics.checkNotNullParameter(separator, "separator");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        Intrinsics.checkNotNullParameter(postfix, "postfix");
        Intrinsics.checkNotNullParameter(truncated, "truncated");
        this.elementsToJoin = elementsToJoin;
        this.separator = separator;
        this.prefix = prefix;
        this.postfix = postfix;
        this.limit = i2;
        this.truncated = truncated;
    }

    public static JoinToStringArguments copy$default(JoinToStringArguments joinToStringArguments, List list, String separator, String prefix, String postfix, int i2, String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            list = joinToStringArguments.elementsToJoin;
        }
        List elementsToJoin = list;
        if ((i3 & 2) != 0) {
            separator = joinToStringArguments.separator;
        }
        if ((i3 & 4) != 0) {
            prefix = joinToStringArguments.prefix;
        }
        if ((i3 & 8) != 0) {
            postfix = joinToStringArguments.postfix;
        }
        if ((i3 & 16) != 0) {
            i2 = joinToStringArguments.limit;
        }
        if ((i3 & 32) != 0) {
            str = joinToStringArguments.truncated;
        }
        String truncated = str;
        joinToStringArguments.getClass();
        Intrinsics.checkNotNullParameter(elementsToJoin, "elementsToJoin");
        Intrinsics.checkNotNullParameter(separator, "separator");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        Intrinsics.checkNotNullParameter(postfix, "postfix");
        Intrinsics.checkNotNullParameter(truncated, "truncated");
        return new JoinToStringArguments(i2, separator, prefix, postfix, truncated, elementsToJoin);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JoinToStringArguments)) {
            return false;
        }
        JoinToStringArguments joinToStringArguments = (JoinToStringArguments) obj;
        return Intrinsics.areEqual(this.elementsToJoin, joinToStringArguments.elementsToJoin) && Intrinsics.areEqual(this.separator, joinToStringArguments.separator) && Intrinsics.areEqual(this.prefix, joinToStringArguments.prefix) && Intrinsics.areEqual(this.postfix, joinToStringArguments.postfix) && this.limit == joinToStringArguments.limit && Intrinsics.areEqual(this.truncated, joinToStringArguments.truncated);
    }

    public final int hashCode() {
        return this.truncated.hashCode() + F$$ExternalSyntheticOutline0.m(this.limit, c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.elementsToJoin.hashCode() * 31, 31, this.separator), 31, this.prefix), 31, this.postfix), 31);
    }

    public final String toString() {
        StringBuilder sbM = DeviceSetting$Builder$$ExternalSyntheticOutline0.m("JoinToStringArguments(elementsToJoin=", ", separator=", this.separator, ", prefix=", this.elementsToJoin);
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, this.prefix, ", postfix=", this.postfix, ", limit=");
        sbM.append(this.limit);
        sbM.append(", truncated=");
        sbM.append(this.truncated);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
