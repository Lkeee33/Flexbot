package com.amazon.requestmatchers;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: loaded from: classes18.dex */
public class EqualToPattern extends StringValuePattern {
    private final Boolean caseInsensitive;

    public EqualToPattern(String str) {
        this(str, null);
    }

    public EqualToPattern(@JsonProperty("equalTo") String str, @JsonProperty("caseInsensitive") Boolean bool) {
        super(str);
        this.caseInsensitive = bool;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public double normalisedLevenshteinDistance(String str, String str2) {
        if (str == null || str2 == null) {
            return 1.0d;
        }
        return ((double) StringUtils.getLevenshteinDistance(str, str2)) / ((double) Math.max(str.length(), str2.length()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean shouldMatchCaseInsensitive() {
        Boolean bool = this.caseInsensitive;
        return bool != null && bool.booleanValue();
    }

    public Boolean getCaseInsensitive() {
        return this.caseInsensitive;
    }

    public String getEqualTo() {
        return this.expectedValue;
    }

    @Override // com.amazon.requestmatchers.ValueMatcher
    public MatchResult match(final String str) {
        return new MatchResult() { // from class: com.amazon.requestmatchers.EqualToPattern.1
            @Override // com.amazon.requestmatchers.MatchResult
            public double getDistance() {
                EqualToPattern equalToPattern = EqualToPattern.this;
                return equalToPattern.normalisedLevenshteinDistance(equalToPattern.expectedValue, str);
            }

            @Override // com.amazon.requestmatchers.MatchResult
            public boolean isExactMatch() {
                if (!EqualToPattern.this.shouldMatchCaseInsensitive()) {
                    return Objects.equals(EqualToPattern.this.expectedValue, str);
                }
                String str2 = str;
                return str2 != null && str2.equalsIgnoreCase(EqualToPattern.this.expectedValue);
            }
        };
    }
}
