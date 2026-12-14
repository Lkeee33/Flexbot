package kotlin.text;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: MatchResult.kt */
/* JADX INFO: loaded from: classes20.dex */
public interface MatchResult {

    /* JADX INFO: compiled from: MatchResult.kt */
    public static final class DefaultImpls {
        public static Destructured getDestructured(MatchResult matchResult) {
            return new Destructured(matchResult);
        }
    }

    /* JADX INFO: compiled from: MatchResult.kt */
    public static final class Destructured {
        public final MatchResult match;

        public Destructured(MatchResult match) {
            Intrinsics.checkNotNullParameter(match, "match");
            this.match = match;
        }
    }

    Destructured getDestructured();

    List<String> getGroupValues();

    MatcherMatchResult$groups$1 getGroups();

    IntRange getRange();

    String getValue();

    MatchResult next();
}
