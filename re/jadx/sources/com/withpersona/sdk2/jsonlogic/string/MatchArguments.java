package com.withpersona.sdk2.jsonlogic.string;

import a.D$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Match.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class MatchArguments {
    public final List<Object> regexOptions;
    public final String regexPattern;
    public final String text;

    public MatchArguments(String text, String regexPattern, List<? extends Object> regexOptions) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(regexPattern, "regexPattern");
        Intrinsics.checkNotNullParameter(regexOptions, "regexOptions");
        this.text = text;
        this.regexPattern = regexPattern;
        this.regexOptions = regexOptions;
    }

    public static MatchArguments copy$default(MatchArguments matchArguments, String text, String regexPattern, List regexOptions, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            text = matchArguments.text;
        }
        if ((i2 & 2) != 0) {
            regexPattern = matchArguments.regexPattern;
        }
        if ((i2 & 4) != 0) {
            regexOptions = matchArguments.regexOptions;
        }
        matchArguments.getClass();
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(regexPattern, "regexPattern");
        Intrinsics.checkNotNullParameter(regexOptions, "regexOptions");
        return new MatchArguments(text, regexPattern, regexOptions);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MatchArguments)) {
            return false;
        }
        MatchArguments matchArguments = (MatchArguments) obj;
        return Intrinsics.areEqual(this.text, matchArguments.text) && Intrinsics.areEqual(this.regexPattern, matchArguments.regexPattern) && Intrinsics.areEqual(this.regexOptions, matchArguments.regexOptions);
    }

    public final int hashCode() {
        return this.regexOptions.hashCode() + c$$ExternalSyntheticOutline0.m(this.text.hashCode() * 31, 31, this.regexPattern);
    }

    public final String toString() {
        return D$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("MatchArguments(text=", this.text, ", regexPattern=", this.regexPattern, ", regexOptions="), this.regexOptions, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
