package com.jayway.jsonpath.internal.filter;

import com.jayway.jsonpath.InvalidPathException;
import com.jayway.jsonpath.JsonPathException;
import com.jayway.jsonpath.Predicate;
import com.jayway.jsonpath.internal.Path;
import com.jayway.jsonpath.internal.path.PathCompiler;
import com.jayway.jsonpath.internal.path.PredicateContextImpl;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import java.time.OffsetDateTime;
import java.util.regex.Pattern;
import net.minidev.json.JSONValue;
import net.minidev.json.parser.JSONParser;
import net.minidev.json.parser.JSONParserString;
import net.minidev.json.writer.DefaultMapper;
import net.minidev.json.writer.JsonReader;

/* JADX INFO: loaded from: classes16.dex */
public abstract class ValueNode {
    public static ValueNodes.BooleanNode createBooleanNode(CharSequence charSequence) {
        return Boolean.parseBoolean(charSequence.toString()) ? ValueNodes.TRUE : ValueNodes.FALSE;
    }

    public static ValueNodes.ClassNode createClassNode(Class<?> cls) {
        return new ValueNodes.ClassNode(cls);
    }

    public static ValueNodes.JsonNode createJsonNode(CharSequence charSequence) {
        return new ValueNodes.JsonNode(charSequence);
    }

    public static ValueNodes.JsonNode createJsonNode(Object obj) {
        return new ValueNodes.JsonNode(obj);
    }

    public static ValueNodes.NullNode createNullNode() {
        return ValueNodes.NULL_NODE;
    }

    public static ValueNodes.NumberNode createNumberNode(CharSequence charSequence) {
        return new ValueNodes.NumberNode(charSequence);
    }

    public static ValueNodes.OffsetDateTimeNode createOffsetDateTimeNode(CharSequence charSequence) {
        return new ValueNodes.OffsetDateTimeNode(charSequence);
    }

    public static ValueNode createPathNode(Path path) {
        return new ValueNodes.PathNode(path, false, false);
    }

    public static ValueNodes.PathNode createPathNode(CharSequence charSequence, boolean z2, boolean z3) {
        return new ValueNodes.PathNode(charSequence, z2, z3);
    }

    public static ValueNodes.PatternNode createPatternNode(CharSequence charSequence) {
        return new ValueNodes.PatternNode(charSequence);
    }

    public static ValueNodes.PatternNode createPatternNode(Pattern pattern) {
        return new ValueNodes.PatternNode(pattern);
    }

    public static ValueNodes.StringNode createStringNode(CharSequence charSequence, boolean z2) {
        return new ValueNodes.StringNode(charSequence, z2);
    }

    public static ValueNodes.UndefinedNode createUndefinedNode() {
        return ValueNodes.UNDEFINED;
    }

    private static boolean isJson(Object obj) {
        if (obj != null && (obj instanceof String)) {
            String strTrim = obj.toString().trim();
            if (strTrim.length() > 1) {
                char cCharAt = strTrim.charAt(0);
                char cM = MetricSchema$$ExternalSyntheticOutline1.m(1, strTrim);
                if ((cCharAt == '[' && cM == ']') || (cCharAt == '{' && cM == '}')) {
                    try {
                        JSONParser jSONParser = new JSONParser(-1);
                        if (jSONParser.pString == null) {
                            jSONParser.pString = new JSONParserString(-1);
                        }
                        JSONParserString jSONParserString = jSONParser.pString;
                        jSONParserString.getClass();
                        DefaultMapper defaultMapper = JSONValue.defaultReader.DEFAULT;
                        JsonReader jsonReader = defaultMapper.base;
                        jSONParserString.in = strTrim;
                        jSONParserString.len = strTrim.length();
                        jSONParserString.parse(defaultMapper);
                        return true;
                    } catch (Exception unused) {
                    }
                }
            }
        }
        return false;
    }

    private static boolean isPath(Object obj) {
        if (obj != null && (obj instanceof String)) {
            String strTrim = obj.toString().trim();
            if (strTrim.length() <= 0) {
                return false;
            }
            char cCharAt = strTrim.charAt(0);
            if (cCharAt != '@' && cCharAt != '$') {
                return false;
            }
            try {
                PathCompiler.compile(strTrim, new Predicate[0]);
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public static ValueNode toValueNode(Object obj) {
        if (obj == null) {
            return ValueNodes.NULL_NODE;
        }
        if (obj instanceof ValueNode) {
            return (ValueNode) obj;
        }
        if (obj instanceof Class) {
            return createClassNode((Class) obj);
        }
        if (isPath(obj)) {
            return new ValueNodes.PathNode((CharSequence) obj.toString(), false, false);
        }
        if (isJson(obj)) {
            return createJsonNode((CharSequence) obj.toString());
        }
        if (obj instanceof String) {
            return createStringNode(obj.toString(), true);
        }
        if (obj instanceof Character) {
            return createStringNode(obj.toString(), false);
        }
        if (obj instanceof Number) {
            return createNumberNode(obj.toString());
        }
        if (obj instanceof Boolean) {
            return createBooleanNode(obj.toString());
        }
        if (obj instanceof Pattern) {
            return createPatternNode((Pattern) obj);
        }
        if (obj instanceof OffsetDateTime) {
            return createOffsetDateTimeNode(obj.toString());
        }
        throw new JsonPathException("Could not determine value type");
    }

    public ValueNodes.BooleanNode asBooleanNode() {
        throw new InvalidPathException("Expected boolean node");
    }

    public ValueNodes.ClassNode asClassNode() {
        throw new InvalidPathException("Expected class node");
    }

    public ValueNodes.JsonNode asJsonNode() {
        throw new InvalidPathException("Expected json node");
    }

    public ValueNodes.NumberNode asNumberNode() {
        throw new InvalidPathException("Expected number node");
    }

    public ValueNodes.OffsetDateTimeNode asOffsetDateTimeNode() {
        throw new InvalidPathException("Expected offsetDateTime node");
    }

    public ValueNodes.PathNode asPathNode() {
        throw new InvalidPathException("Expected path node");
    }

    public ValueNodes.PatternNode asPatternNode() {
        throw new InvalidPathException("Expected regexp node");
    }

    public ValueNodes.PredicateNode asPredicateNode() {
        throw new InvalidPathException("Expected predicate node");
    }

    public ValueNodes.StringNode asStringNode() {
        throw new InvalidPathException("Expected string node");
    }

    public ValueNodes.ValueListNode asValueListNode() {
        throw new InvalidPathException("Expected value list node");
    }

    public abstract Class type(PredicateContextImpl predicateContextImpl);
}
