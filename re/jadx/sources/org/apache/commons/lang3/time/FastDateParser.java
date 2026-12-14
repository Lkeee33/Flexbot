package org.apache.commons.lang3.time;

import a.G$$ExternalSyntheticOutline0;
import androidx.camera.video.Recorder$RecordingRecord$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.io.Serializable;
import java.text.DateFormatSymbols;
import java.text.ParsePosition;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.lang3.LocaleUtils;
import org.bouncycastle.asn1.eac.EACTags;

/* JADX INFO: loaded from: classes20.dex */
public final class FastDateParser implements Serializable {
    private static final long serialVersionUID = 3;
    public final int century;
    public final Locale locale;
    public final String pattern;
    public final transient ArrayList patterns;
    public final int startYear;
    public final TimeZone timeZone;
    static final Locale JAPANESE_IMPERIAL = new Locale("ja", "JP", "JP");
    private static final Comparator<String> LONGER_FIRST_LOWERCASE = Comparator.reverseOrder();
    private static final ConcurrentMap<Locale, Strategy>[] caches = new ConcurrentMap[17];
    private static final Strategy ABBREVIATED_YEAR_STRATEGY = new AnonymousClass1(1);
    private static final Strategy NUMBER_MONTH_STRATEGY = new AnonymousClass2(2);
    private static final Strategy LITERAL_YEAR_STRATEGY = new NumberStrategy(1);
    private static final Strategy WEEK_OF_YEAR_STRATEGY = new NumberStrategy(3);
    private static final Strategy WEEK_OF_MONTH_STRATEGY = new NumberStrategy(4);
    private static final Strategy DAY_OF_YEAR_STRATEGY = new NumberStrategy(6);
    private static final Strategy DAY_OF_MONTH_STRATEGY = new NumberStrategy(5);
    private static final Strategy DAY_OF_WEEK_STRATEGY = new AnonymousClass3(7);
    private static final Strategy DAY_OF_WEEK_IN_MONTH_STRATEGY = new NumberStrategy(8);
    private static final Strategy HOUR_OF_DAY_STRATEGY = new NumberStrategy(11);
    private static final Strategy HOUR24_OF_DAY_STRATEGY = new AnonymousClass4(11);
    private static final Strategy HOUR12_STRATEGY = new AnonymousClass5(10);
    private static final Strategy HOUR_STRATEGY = new NumberStrategy(10);
    private static final Strategy MINUTE_STRATEGY = new NumberStrategy(12);
    private static final Strategy SECOND_STRATEGY = new NumberStrategy(13);
    private static final Strategy MILLISECOND_STRATEGY = new NumberStrategy(14);

    /* JADX INFO: renamed from: org.apache.commons.lang3.time.FastDateParser$1, reason: invalid class name */
    public static class AnonymousClass1 extends NumberStrategy {
        @Override // org.apache.commons.lang3.time.FastDateParser.NumberStrategy
        public final int modify(FastDateParser fastDateParser, int i2) {
            return i2 < 100 ? FastDateParser.access$700(fastDateParser, i2) : i2;
        }
    }

    /* JADX INFO: renamed from: org.apache.commons.lang3.time.FastDateParser$2, reason: invalid class name */
    public static class AnonymousClass2 extends NumberStrategy {
        @Override // org.apache.commons.lang3.time.FastDateParser.NumberStrategy
        public final int modify(FastDateParser fastDateParser, int i2) {
            return i2 - 1;
        }
    }

    /* JADX INFO: renamed from: org.apache.commons.lang3.time.FastDateParser$3, reason: invalid class name */
    public static class AnonymousClass3 extends NumberStrategy {
        @Override // org.apache.commons.lang3.time.FastDateParser.NumberStrategy
        public final int modify(FastDateParser fastDateParser, int i2) {
            if (i2 == 7) {
                return 1;
            }
            return i2 + 1;
        }
    }

    /* JADX INFO: renamed from: org.apache.commons.lang3.time.FastDateParser$4, reason: invalid class name */
    public static class AnonymousClass4 extends NumberStrategy {
        @Override // org.apache.commons.lang3.time.FastDateParser.NumberStrategy
        public final int modify(FastDateParser fastDateParser, int i2) {
            if (i2 == 24) {
                return 0;
            }
            return i2;
        }
    }

    /* JADX INFO: renamed from: org.apache.commons.lang3.time.FastDateParser$5, reason: invalid class name */
    public static class AnonymousClass5 extends NumberStrategy {
        @Override // org.apache.commons.lang3.time.FastDateParser.NumberStrategy
        public final int modify(FastDateParser fastDateParser, int i2) {
            if (i2 == 12) {
                return 0;
            }
            return i2;
        }
    }

    public static class CaseInsensitiveTextStrategy extends PatternStrategy {
        public final int field;
        public final Map<String, Integer> lKeyValues;
        public final Locale locale;

        public CaseInsensitiveTextStrategy(int i2, Calendar calendar, Locale locale) {
            super(0);
            this.field = i2;
            this.locale = LocaleUtils.toLocale(locale);
            StringBuilder sbM = Recorder$RecordingRecord$$ExternalSyntheticOutline0.m("((?iu)");
            this.lKeyValues = FastDateParser.appendDisplayNames(calendar, locale, i2, sbM);
            sbM.setLength(sbM.length() - 1);
            sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
            this.pattern = Pattern.compile(sbM.toString());
        }

        @Override // org.apache.commons.lang3.time.FastDateParser.PatternStrategy
        public final void setCalendar(Calendar calendar, String str) {
            String lowerCase = str.toLowerCase(this.locale);
            Map<String, Integer> map = this.lKeyValues;
            Integer num = map.get(lowerCase);
            if (num == null) {
                num = map.get(lowerCase + '.');
            }
            calendar.set(this.field, num.intValue());
        }

        @Override // org.apache.commons.lang3.time.FastDateParser.PatternStrategy
        public final String toString() {
            return "CaseInsensitiveTextStrategy [field=" + this.field + ", locale=" + this.locale + ", lKeyValues=" + this.lKeyValues + ", pattern=" + this.pattern + "]";
        }
    }

    public static class CopyQuotedStrategy extends Strategy {
        public final String formatField;

        public CopyQuotedStrategy(String str) {
            super(0);
            this.formatField = str;
        }

        @Override // org.apache.commons.lang3.time.FastDateParser.Strategy
        public final boolean parse(FastDateParser fastDateParser, Calendar calendar, String str, ParsePosition parsePosition, int i2) {
            int i3 = 0;
            while (true) {
                String str2 = this.formatField;
                if (i3 >= str2.length()) {
                    parsePosition.setIndex(parsePosition.getIndex() + str2.length());
                    return true;
                }
                int index = parsePosition.getIndex() + i3;
                if (index == str.length()) {
                    parsePosition.setErrorIndex(index);
                    return false;
                }
                if (str2.charAt(i3) != str.charAt(index)) {
                    parsePosition.setErrorIndex(index);
                    return false;
                }
                i3++;
            }
        }

        public final String toString() {
            return G$$ExternalSyntheticOutline0.m(new StringBuilder("CopyQuotedStrategy [formatField="), this.formatField, "]");
        }
    }

    public static class ISO8601TimeZoneStrategy extends PatternStrategy {
        private static final Strategy ISO_8601_1_STRATEGY = new ISO8601TimeZoneStrategy("(Z|(?:[+-]\\d{2}))");
        private static final Strategy ISO_8601_2_STRATEGY = new ISO8601TimeZoneStrategy("(Z|(?:[+-]\\d{2}\\d{2}))");
        private static final Strategy ISO_8601_3_STRATEGY = new ISO8601TimeZoneStrategy("(Z|(?:[+-]\\d{2}(?::)\\d{2}))");

        public ISO8601TimeZoneStrategy(String str) {
            super(0);
            this.pattern = Pattern.compile(str);
        }

        public static Strategy getStrategy(int i2) {
            if (i2 == 1) {
                return ISO_8601_1_STRATEGY;
            }
            if (i2 == 2) {
                return ISO_8601_2_STRATEGY;
            }
            if (i2 == 3) {
                return ISO_8601_3_STRATEGY;
            }
            throw new IllegalArgumentException("invalid number of X");
        }

        @Override // org.apache.commons.lang3.time.FastDateParser.PatternStrategy
        public final void setCalendar(Calendar calendar, String str) {
            calendar.setTimeZone(FastTimeZone.getGmtTimeZone(str));
        }
    }

    public static class NumberStrategy extends Strategy {
        public final int field;

        public NumberStrategy(int i2) {
            super(0);
            this.field = i2;
        }

        @Override // org.apache.commons.lang3.time.FastDateParser.Strategy
        public final boolean isNumber() {
            return true;
        }

        public int modify(FastDateParser fastDateParser, int i2) {
            return i2;
        }

        @Override // org.apache.commons.lang3.time.FastDateParser.Strategy
        public final boolean parse(FastDateParser fastDateParser, Calendar calendar, String str, ParsePosition parsePosition, int i2) {
            int index = parsePosition.getIndex();
            int length = str.length();
            if (i2 == 0) {
                while (index < length && Character.isWhitespace(str.charAt(index))) {
                    index++;
                }
                parsePosition.setIndex(index);
            } else {
                int i3 = i2 + index;
                if (length > i3) {
                    length = i3;
                }
            }
            while (index < length && Character.isDigit(str.charAt(index))) {
                index++;
            }
            if (parsePosition.getIndex() == index) {
                parsePosition.setErrorIndex(index);
                return false;
            }
            int i4 = Integer.parseInt(str.substring(parsePosition.getIndex(), index));
            parsePosition.setIndex(index);
            calendar.set(this.field, modify(fastDateParser, i4));
            return true;
        }

        public final String toString() {
            return ExifInterface$$ExternalSyntheticOutline0.m("]", this.field, new StringBuilder("NumberStrategy [field="));
        }
    }

    public static abstract class PatternStrategy extends Strategy {
        public Pattern pattern;

        private PatternStrategy() {
            super(0);
        }

        public /* synthetic */ PatternStrategy(int i2) {
            this();
        }

        @Override // org.apache.commons.lang3.time.FastDateParser.Strategy
        public final boolean isNumber() {
            return false;
        }

        @Override // org.apache.commons.lang3.time.FastDateParser.Strategy
        public final boolean parse(FastDateParser fastDateParser, Calendar calendar, String str, ParsePosition parsePosition, int i2) {
            Matcher matcher = this.pattern.matcher(str.substring(parsePosition.getIndex()));
            if (!matcher.lookingAt()) {
                parsePosition.setErrorIndex(parsePosition.getIndex());
                return false;
            }
            parsePosition.setIndex(matcher.end(1) + parsePosition.getIndex());
            setCalendar(calendar, matcher.group(1));
            return true;
        }

        public abstract void setCalendar(Calendar calendar, String str);

        public String toString() {
            return getClass().getSimpleName() + " [pattern=" + this.pattern + "]";
        }
    }

    public static abstract class Strategy {
        private Strategy() {
        }

        public /* synthetic */ Strategy(int i2) {
            this();
        }

        public boolean isNumber() {
            return false;
        }

        public abstract boolean parse(FastDateParser fastDateParser, Calendar calendar, String str, ParsePosition parsePosition, int i2);
    }

    public static class StrategyAndWidth {
        public final Strategy strategy;
        public final int width;

        public StrategyAndWidth(Strategy strategy, int i2) {
            this.strategy = strategy;
            this.width = i2;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("StrategyAndWidth [strategy=");
            sb.append(this.strategy);
            sb.append(", width=");
            return ExifInterface$$ExternalSyntheticOutline0.m("]", this.width, sb);
        }
    }

    public static class TimeZoneStrategy extends PatternStrategy {
        private static final String GMT_OPTION = "GMT[+-]\\d{1,2}:\\d{2}";
        private static final int ID = 0;
        private static final String RFC_822_TIME_ZONE = "[+-]\\d{4}";
        public final Locale locale;
        public final HashMap tzNames;

        public static class TzInfo {
            public final int dstOffset;
            public final TimeZone zone;

            public TzInfo(TimeZone timeZone, boolean z2) {
                this.zone = timeZone;
                this.dstOffset = z2 ? timeZone.getDSTSavings() : 0;
            }
        }

        public TimeZoneStrategy(Locale locale) {
            super(0);
            this.tzNames = new HashMap();
            this.locale = LocaleUtils.toLocale(locale);
            StringBuilder sbM = Recorder$RecordingRecord$$ExternalSyntheticOutline0.m("((?iu)[+-]\\d{4}|GMT[+-]\\d{1,2}:\\d{2}");
            TreeSet<String> treeSet = new TreeSet(FastDateParser.LONGER_FIRST_LOWERCASE);
            for (String[] strArr : DateFormatSymbols.getInstance(locale).getZoneStrings()) {
                String str = strArr[0];
                if (!str.equalsIgnoreCase("GMT")) {
                    TimeZone timeZone = TimeZone.getTimeZone(str);
                    TzInfo tzInfo = new TzInfo(timeZone, false);
                    TzInfo tzInfo2 = tzInfo;
                    for (int i2 = 1; i2 < strArr.length; i2++) {
                        if (i2 == 3) {
                            tzInfo2 = new TzInfo(timeZone, true);
                        } else if (i2 == 5) {
                            tzInfo2 = tzInfo;
                        }
                        String str2 = strArr[i2];
                        if (str2 != null) {
                            String lowerCase = str2.toLowerCase(locale);
                            if (treeSet.add(lowerCase)) {
                                this.tzNames.put(lowerCase, tzInfo2);
                            }
                        }
                    }
                }
            }
            for (String str3 : treeSet) {
                sbM.append('|');
                FastDateParser.simpleQuote(sbM, str3);
            }
            sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
            this.pattern = Pattern.compile(sbM.toString());
        }

        @Override // org.apache.commons.lang3.time.FastDateParser.PatternStrategy
        public final void setCalendar(Calendar calendar, String str) {
            TimeZone gmtTimeZone = FastTimeZone.getGmtTimeZone(str);
            if (gmtTimeZone != null) {
                calendar.setTimeZone(gmtTimeZone);
                return;
            }
            String lowerCase = str.toLowerCase(this.locale);
            HashMap map = this.tzNames;
            TzInfo tzInfo = (TzInfo) map.get(lowerCase);
            if (tzInfo == null) {
                tzInfo = (TzInfo) map.get(lowerCase + '.');
            }
            calendar.set(16, tzInfo.dstOffset);
            calendar.set(15, tzInfo.zone.getRawOffset());
        }

        @Override // org.apache.commons.lang3.time.FastDateParser.PatternStrategy
        public final String toString() {
            return "TimeZoneStrategy [locale=" + this.locale + ", tzNames=" + this.tzNames + ", pattern=" + this.pattern + "]";
        }
    }

    public FastDateParser(String str, Locale locale, TimeZone timeZone) {
        int i2;
        StrategyAndWidth strategyAndWidth;
        this.pattern = str;
        this.timeZone = timeZone;
        Locale locale2 = LocaleUtils.toLocale(locale);
        this.locale = locale2;
        Calendar calendar = Calendar.getInstance(timeZone, locale2);
        if (locale2.equals(JAPANESE_IMPERIAL)) {
            i2 = 0;
        } else {
            calendar.setTime(new Date());
            i2 = calendar.get(1) - 80;
        }
        int i3 = (i2 / 100) * 100;
        this.century = i3;
        this.startYear = i2 - i3;
        this.patterns = new ArrayList();
        int i4 = 0;
        while (true) {
            if (i4 >= this.pattern.length()) {
                strategyAndWidth = null;
            } else {
                char cCharAt = this.pattern.charAt(i4);
                if (isFormatLetter(cCharAt)) {
                    int i5 = i4;
                    do {
                        i5++;
                        if (i5 >= this.pattern.length()) {
                            break;
                        }
                    } while (this.pattern.charAt(i5) == cCharAt);
                    int i6 = i5 - i4;
                    StrategyAndWidth strategyAndWidth2 = new StrategyAndWidth(access$200(this, cCharAt, i6, calendar), i6);
                    i4 = i5;
                    strategyAndWidth = strategyAndWidth2;
                } else {
                    StringBuilder sb = new StringBuilder();
                    boolean z2 = false;
                    while (i4 < this.pattern.length()) {
                        char cCharAt2 = this.pattern.charAt(i4);
                        if (!z2 && isFormatLetter(cCharAt2)) {
                            break;
                        }
                        if (cCharAt2 != '\'' || ((i4 = i4 + 1) != this.pattern.length() && this.pattern.charAt(i4) == '\'')) {
                            i4++;
                            sb.append(cCharAt2);
                        } else {
                            z2 = !z2;
                        }
                    }
                    if (z2) {
                        throw new IllegalArgumentException("Unterminated quote");
                    }
                    String string = sb.toString();
                    strategyAndWidth = new StrategyAndWidth(new CopyQuotedStrategy(string), string.length());
                }
            }
            if (strategyAndWidth == null) {
                return;
            } else {
                this.patterns.add(strategyAndWidth);
            }
        }
    }

    public static Strategy access$200(FastDateParser fastDateParser, char c2, int i2, Calendar calendar) {
        fastDateParser.getClass();
        if (c2 != 'y') {
            if (c2 != 'z') {
                switch (c2) {
                    case 'D':
                        return DAY_OF_YEAR_STRATEGY;
                    case 'E':
                        return fastDateParser.getLocaleSpecificStrategy(calendar, 7);
                    case 'F':
                        return DAY_OF_WEEK_IN_MONTH_STRATEGY;
                    case 'G':
                        return fastDateParser.getLocaleSpecificStrategy(calendar, 0);
                    case 'H':
                        return HOUR_OF_DAY_STRATEGY;
                    default:
                        switch (c2) {
                            case 'K':
                                return HOUR_STRATEGY;
                            case EACTags.INTEGRATED_CIRCUIT_MANUFACTURER_ID /* 77 */:
                                return i2 >= 3 ? fastDateParser.getLocaleSpecificStrategy(calendar, 2) : NUMBER_MONTH_STRATEGY;
                            case 'S':
                                return MILLISECOND_STRATEGY;
                            case 'a':
                                return fastDateParser.getLocaleSpecificStrategy(calendar, 9);
                            case 'd':
                                return DAY_OF_MONTH_STRATEGY;
                            case 'h':
                                return HOUR12_STRATEGY;
                            case 'k':
                                return HOUR24_OF_DAY_STRATEGY;
                            case 'm':
                                return MINUTE_STRATEGY;
                            case 's':
                                return SECOND_STRATEGY;
                            case 'u':
                                return DAY_OF_WEEK_STRATEGY;
                            case 'w':
                                return WEEK_OF_YEAR_STRATEGY;
                            default:
                                switch (c2) {
                                    case 'W':
                                        return WEEK_OF_MONTH_STRATEGY;
                                    case 'X':
                                        return ISO8601TimeZoneStrategy.getStrategy(i2);
                                    case 'Y':
                                        break;
                                    case 'Z':
                                        if (i2 == 2) {
                                            return ISO8601TimeZoneStrategy.ISO_8601_3_STRATEGY;
                                        }
                                        break;
                                    default:
                                        throw new IllegalArgumentException(G$$ExternalSyntheticOutline0.m("Format '", c2, "' not supported"));
                                }
                                break;
                        }
                        break;
                }
            }
            return fastDateParser.getLocaleSpecificStrategy(calendar, 15);
        }
        return i2 > 2 ? LITERAL_YEAR_STRATEGY : ABBREVIATED_YEAR_STRATEGY;
    }

    public static int access$700(FastDateParser fastDateParser, int i2) {
        int i3 = fastDateParser.century + i2;
        return i2 >= fastDateParser.startYear ? i3 : i3 + 100;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Map<String, Integer> appendDisplayNames(Calendar calendar, Locale locale, int i2, StringBuilder sb) {
        HashMap map = new HashMap();
        Locale locale2 = LocaleUtils.toLocale(locale);
        Map<String, Integer> displayNames = calendar.getDisplayNames(i2, 0, locale2);
        TreeSet treeSet = new TreeSet(LONGER_FIRST_LOWERCASE);
        for (Map.Entry<String, Integer> entry : displayNames.entrySet()) {
            String lowerCase = entry.getKey().toLowerCase(locale2);
            if (treeSet.add(lowerCase)) {
                map.put(lowerCase, entry.getValue());
            }
        }
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            simpleQuote(sb, (String) it.next()).append('|');
        }
        return map;
    }

    private static ConcurrentMap<Locale, Strategy> getCache(int i2) {
        ConcurrentMap<Locale, Strategy> concurrentMap;
        ConcurrentMap<Locale, Strategy>[] concurrentMapArr = caches;
        synchronized (concurrentMapArr) {
            try {
                if (concurrentMapArr[i2] == null) {
                    concurrentMapArr[i2] = new ConcurrentHashMap(3);
                }
                concurrentMap = concurrentMapArr[i2];
            } catch (Throwable th) {
                throw th;
            }
        }
        return concurrentMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isFormatLetter(char c2) {
        if (c2 < 'A' || c2 > 'Z') {
            return c2 >= 'a' && c2 <= 'z';
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:20:0x002f  */
    public static StringBuilder simpleQuote(StringBuilder sb, String str) {
        for (int i2 = 0; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt != '$' && cCharAt != '.' && cCharAt != '?' && cCharAt != '^' && cCharAt != '[' && cCharAt != '\\' && cCharAt != '{' && cCharAt != '|') {
                switch (cCharAt) {
                    case '(':
                    case ')':
                    case '*':
                    case '+':
                        sb.append(AbstractJsonLexerKt.STRING_ESC);
                        break;
                }
            } else {
                sb.append(AbstractJsonLexerKt.STRING_ESC);
            }
            sb.append(cCharAt);
        }
        if (sb.charAt(sb.length() - 1) == '.') {
            sb.append('?');
        }
        return sb;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof FastDateParser)) {
            return false;
        }
        FastDateParser fastDateParser = (FastDateParser) obj;
        return this.pattern.equals(fastDateParser.pattern) && this.timeZone.equals(fastDateParser.timeZone) && this.locale.equals(fastDateParser.locale);
    }

    public final Strategy getLocaleSpecificStrategy(Calendar calendar, int i2) {
        ConcurrentMap<Locale, Strategy> cache = getCache(i2);
        Locale locale = this.locale;
        Strategy strategy = cache.get(locale);
        if (strategy != null) {
            return strategy;
        }
        Strategy timeZoneStrategy = i2 == 15 ? new TimeZoneStrategy(locale) : new CaseInsensitiveTextStrategy(i2, calendar, locale);
        Strategy strategyPutIfAbsent = cache.putIfAbsent(locale, timeZoneStrategy);
        return strategyPutIfAbsent != null ? strategyPutIfAbsent : timeZoneStrategy;
    }

    public final int hashCode() {
        return (((this.locale.hashCode() * 13) + this.timeZone.hashCode()) * 13) + this.pattern.hashCode();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0037  */
    public final boolean parse(String str, ParsePosition parsePosition, Calendar calendar) {
        int i2;
        ListIterator listIterator = this.patterns.listIterator();
        while (listIterator.hasNext()) {
            StrategyAndWidth strategyAndWidth = (StrategyAndWidth) listIterator.next();
            if (strategyAndWidth.strategy.isNumber() && listIterator.hasNext()) {
                Strategy strategy = ((StrategyAndWidth) listIterator.next()).strategy;
                listIterator.previous();
                if (strategy.isNumber()) {
                    i2 = strategyAndWidth.width;
                } else {
                    i2 = 0;
                }
            } else {
                i2 = 0;
            }
            FastDateParser fastDateParser = this;
            String str2 = str;
            ParsePosition parsePosition2 = parsePosition;
            Calendar calendar2 = calendar;
            if (!strategyAndWidth.strategy.parse(fastDateParser, calendar2, str2, parsePosition2, i2)) {
                return false;
            }
            this = fastDateParser;
            calendar = calendar2;
            str = str2;
            parsePosition = parsePosition2;
        }
        return true;
    }

    public final String toString() {
        return "FastDateParser[" + this.pattern + ", " + this.locale + ", " + this.timeZone.getID() + "]";
    }
}
