package com.amazon.requestmatchers;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes18.dex */
public abstract class MatchResult implements Comparable<MatchResult> {
    public static MatchResult aggregate(final List<MatchResult> list) {
        return new MatchResult() { // from class: com.amazon.requestmatchers.MatchResult.1
            @Override // com.amazon.requestmatchers.MatchResult, java.lang.Comparable
            public /* bridge */ /* synthetic */ int compareTo(MatchResult matchResult) {
                return super.compareTo(matchResult);
            }

            @Override // com.amazon.requestmatchers.MatchResult
            public double getDistance() {
                Iterator it = list.iterator();
                double distance = 0.0d;
                while (it.hasNext()) {
                    distance += ((MatchResult) it.next()).getDistance();
                }
                return distance / ((double) list.size());
            }

            @Override // com.amazon.requestmatchers.MatchResult
            public boolean isExactMatch() {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (!((MatchResult) it.next()).isExactMatch()) {
                        return false;
                    }
                }
                return true;
            }
        };
    }

    public static MatchResult aggregate(MatchResult... matchResultArr) {
        return aggregate((List<MatchResult>) Arrays.asList(matchResultArr));
    }

    public static MatchResult exactMatch() {
        return new EagerMatchResult(0.0d);
    }

    public static MatchResult noMatch() {
        return new EagerMatchResult(1.0d);
    }

    public static MatchResult of(boolean z2) {
        return z2 ? exactMatch() : noMatch();
    }

    @JsonCreator
    public static MatchResult partialMatch(@JsonProperty("distance") double d2) {
        return new EagerMatchResult(d2);
    }

    @Override // java.lang.Comparable
    public int compareTo(MatchResult matchResult) {
        return Double.compare(matchResult.getDistance(), getDistance());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && compareTo((MatchResult) obj) == 0;
    }

    public abstract double getDistance();

    public int hashCode() {
        return Double.valueOf(getDistance()).hashCode();
    }

    @JsonIgnore
    public abstract boolean isExactMatch();
}
