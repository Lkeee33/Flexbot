package aws.smithy.kotlin.runtime.retries;

import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Outcome.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class OutcomeKt {
    public static final <T> T getOrThrow(Outcome<? extends T> outcome) throws Throwable {
        Intrinsics.checkNotNullParameter(outcome, "<this>");
        if (outcome instanceof Outcome.Response) {
            return ((Outcome.Response) outcome).response;
        }
        if (outcome instanceof Outcome.Exception) {
            throw ((Outcome.Exception) outcome).exception;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final <T> Object toResult(Outcome<? extends T> outcome) {
        Intrinsics.checkNotNullParameter(outcome, "<this>");
        if (outcome instanceof Outcome.Response) {
            Result.Companion companion = Result.Companion;
            return Result.m21538constructorimpl(((Outcome.Response) outcome).response);
        }
        if (!(outcome instanceof Outcome.Exception)) {
            throw new NoWhenBranchMatchedException();
        }
        Result.Companion companion2 = Result.Companion;
        return Result.m21538constructorimpl(ResultKt.createFailure(((Outcome.Exception) outcome).exception));
    }
}
