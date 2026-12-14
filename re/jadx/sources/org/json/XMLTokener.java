package org.json;

import com.amazon.rabbit.android.minerva.MinervaWrapper$$ExternalSyntheticLambda3;
import java.io.Reader;
import java.util.HashMap;

/* JADX INFO: loaded from: classes21.dex */
public class XMLTokener extends JSONTokener {
    public static final HashMap<String, Character> entity;
    private XMLParserConfiguration configuration;

    static {
        HashMap<String, Character> map = new HashMap<>(8);
        entity = map;
        map.put("amp", XML.AMP);
        map.put("apos", XML.APOS);
        map.put("gt", XML.GT);
        map.put("lt", XML.LT);
        map.put("quot", XML.QUOT);
    }

    public XMLTokener(Reader reader) {
        super(reader);
        this.configuration = XMLParserConfiguration.ORIGINAL;
    }

    public XMLTokener(Reader reader, XMLParserConfiguration xMLParserConfiguration) {
        super(reader);
        XMLParserConfiguration xMLParserConfiguration2 = XMLParserConfiguration.ORIGINAL;
        this.configuration = xMLParserConfiguration;
    }

    public XMLTokener(String str) {
        super(str);
        this.configuration = XMLParserConfiguration.ORIGINAL;
    }

    public static String unescapeEntity(String str) {
        if (str == null || str.isEmpty()) {
            return "";
        }
        if (str.charAt(0) == '#') {
            return new String(new int[]{(str.charAt(1) == 'x' || str.charAt(1) == 'X') ? Integer.parseInt(str.substring(2), 16) : Integer.parseInt(str.substring(1))}, 0, 1);
        }
        Character ch = entity.get(str);
        return ch == null ? MinervaWrapper$$ExternalSyntheticLambda3.m("&", str, ';') : ch.toString();
    }

    public String nextCDATA() throws JSONException {
        StringBuilder sb = new StringBuilder();
        while (more()) {
            sb.append(next());
            int length = sb.length();
            int i2 = length - 3;
            if (i2 >= 0 && sb.charAt(i2) == ']' && sb.charAt(length - 2) == ']' && sb.charAt(length - 1) == '>') {
                sb.setLength(i2);
                return sb.toString();
            }
        }
        throw syntaxError("Unclosed CDATA");
    }

    public Object nextContent() throws JSONException {
        char next;
        do {
            next = next();
            if (!Character.isWhitespace(next)) {
                break;
            }
        } while (this.configuration.shouldTrimWhiteSpace());
        if (next == 0) {
            return null;
        }
        if (next == '<') {
            return XML.LT;
        }
        StringBuilder sb = new StringBuilder();
        while (next != 0) {
            if (next == '<') {
                back();
                return this.configuration.shouldTrimWhiteSpace() ? sb.toString().trim() : sb.toString();
            }
            if (next == '&') {
                sb.append(nextEntity(next));
            } else {
                sb.append(next);
            }
            next = next();
        }
        return sb.toString().trim();
    }

    public Object nextEntity(char c2) throws JSONException {
        char next;
        StringBuilder sb = new StringBuilder();
        while (true) {
            next = next();
            if (!Character.isLetterOrDigit(next) && next != '#') {
                break;
            }
            sb.append(Character.toLowerCase(next));
        }
        if (next == ';') {
            return unescapeEntity(sb.toString());
        }
        throw syntaxError("Missing ';' in XML entity: &" + ((Object) sb));
    }

    public Object nextMeta() throws JSONException {
        char next;
        char next2;
        do {
            next = next();
        } while (Character.isWhitespace(next));
        if (next == 0) {
            throw syntaxError("Misshaped meta tag");
        }
        if (next != '\'') {
            if (next == '/') {
                return XML.SLASH;
            }
            if (next == '!') {
                return XML.BANG;
            }
            if (next != '\"') {
                switch (next) {
                    case '<':
                        return XML.LT;
                    case '=':
                        return XML.EQ;
                    case '>':
                        return XML.GT;
                    case '?':
                        return XML.QUEST;
                }
                while (true) {
                    char next3 = next();
                    if (Character.isWhitespace(next3)) {
                        return Boolean.TRUE;
                    }
                    if (next3 == 0) {
                        throw syntaxError("Unterminated string");
                    }
                    if (next3 != '\'' && next3 != '/' && next3 != '!' && next3 != '\"') {
                        switch (next3) {
                            case '<':
                            case '=':
                            case '>':
                            case '?':
                                break;
                            default:
                                break;
                        }
                    }
                    back();
                    return Boolean.TRUE;
                }
            }
        }
        do {
            next2 = next();
            if (next2 == 0) {
                throw syntaxError("Unterminated string");
            }
        } while (next2 != next);
        return Boolean.TRUE;
    }

    public Object nextToken() throws JSONException {
        char next;
        do {
            next = next();
        } while (Character.isWhitespace(next));
        if (next == 0) {
            throw syntaxError("Misshaped element");
        }
        if (next != '\'') {
            if (next == '/') {
                return XML.SLASH;
            }
            if (next == '!') {
                return XML.BANG;
            }
            if (next != '\"') {
                switch (next) {
                    case '<':
                        throw syntaxError("Misplaced '<'");
                    case '=':
                        return XML.EQ;
                    case '>':
                        return XML.GT;
                    case '?':
                        return XML.QUEST;
                    default:
                        StringBuilder sb = new StringBuilder();
                        while (true) {
                            sb.append(next);
                            next = next();
                            if (!Character.isWhitespace(next) && next != 0) {
                                if (next != '\'') {
                                    if (next != '/' && next != '[' && next != ']' && next != '!') {
                                        if (next != '\"') {
                                            switch (next) {
                                                case '<':
                                                    break;
                                                case '=':
                                                case '>':
                                                case '?':
                                                    break;
                                                default:
                                                    break;
                                            }
                                        }
                                    }
                                    back();
                                    return sb.toString();
                                }
                                throw syntaxError("Bad character in a name");
                            }
                            return sb.toString();
                        }
                }
            }
        }
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            char next2 = next();
            if (next2 == 0) {
                throw syntaxError("Unterminated string");
            }
            if (next2 == next) {
                return sb2.toString();
            }
            if (next2 == '&') {
                sb2.append(nextEntity(next2));
            } else {
                sb2.append(next2);
            }
        }
    }

    public void skipPast(String str) {
        int length = str.length();
        char[] cArr = new char[length];
        for (int i2 = 0; i2 < length; i2++) {
            char next = next();
            if (next == 0) {
                return;
            }
            cArr[i2] = next;
        }
        int i3 = 0;
        while (true) {
            int i4 = i3;
            for (int i5 = 0; i5 < length; i5++) {
                if (cArr[i4] != str.charAt(i5)) {
                    char next2 = next();
                    if (next2 == 0) {
                        return;
                    }
                    cArr[i3] = next2;
                    i3++;
                    if (i3 >= length) {
                        i3 -= length;
                    }
                } else {
                    i4++;
                    if (i4 >= length) {
                        i4 -= length;
                    }
                }
            }
            return;
        }
    }
}
