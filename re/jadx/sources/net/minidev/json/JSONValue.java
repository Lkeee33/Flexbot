package net.minidev.json;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.HashMap;
import java.util.Iterator;
import net.minidev.json.parser.JSONParser;
import net.minidev.json.parser.JSONParserByteArray;
import net.minidev.json.parser.JSONParserInputStream;
import net.minidev.json.parser.JSONParserReader;
import net.minidev.json.parser.JSONParserString;
import net.minidev.json.parser.ParseException;
import net.minidev.json.reader.BeansWriterASMRemap;
import net.minidev.json.reader.JsonWriter;
import net.minidev.json.reader.JsonWriterI;
import net.minidev.json.writer.CompessorMapper;
import net.minidev.json.writer.DefaultMapper;
import net.minidev.json.writer.FakeMapper;
import net.minidev.json.writer.JsonReader;
import net.minidev.json.writer.JsonReaderI;
import net.minidev.json.writer.MapperRemapped;
import net.minidev.json.writer.UpdaterMapper;

/* JADX INFO: loaded from: classes20.dex */
public class JSONValue {
    public static JSONStyle COMPRESSION = JSONStyle.NO_COMPRESS;
    public static final JsonWriter defaultWriter = new JsonWriter();
    public static final JsonReader defaultReader = new JsonReader();

    public static String compress(String str) {
        return compress(str, JSONStyle.MAX_COMPRESS);
    }

    public static String compress(String str, JSONStyle jSONStyle) {
        try {
            StringBuilder sb = new StringBuilder();
            new JSONParser(JSONParser.DEFAULT_PERMISSIVE_MODE).parse(str, new CompessorMapper(defaultReader, sb, jSONStyle, null));
            return sb.toString();
        } catch (Exception unused) {
            return str;
        }
    }

    public static String escape(String str) {
        return escape(str, COMPRESSION);
    }

    public static String escape(String str, JSONStyle jSONStyle) {
        if (str == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        jSONStyle.esc.escape(str, sb);
        return sb.toString();
    }

    public static void escape(String str, Appendable appendable) {
        escape(str, appendable, COMPRESSION);
    }

    public static void escape(String str, Appendable appendable, JSONStyle jSONStyle) {
        if (str == null) {
            return;
        }
        jSONStyle.esc.escape(str, appendable);
    }

    public static boolean isValidJson(Reader reader) throws IOException {
        try {
            new JSONParser(JSONParser.DEFAULT_PERMISSIVE_MODE).parse(reader, FakeMapper.DEFAULT);
            return true;
        } catch (ParseException unused) {
            return false;
        }
    }

    public static boolean isValidJson(String str) {
        try {
            new JSONParser(JSONParser.DEFAULT_PERMISSIVE_MODE).parse(str, FakeMapper.DEFAULT);
            return true;
        } catch (ParseException unused) {
            return false;
        }
    }

    public static boolean isValidJsonStrict(Reader reader) throws IOException {
        try {
            new JSONParser(JSONParser.MODE_RFC4627).parse(reader, FakeMapper.DEFAULT);
            return true;
        } catch (ParseException unused) {
            return false;
        }
    }

    public static boolean isValidJsonStrict(String str) {
        try {
            new JSONParser(JSONParser.MODE_RFC4627).parse(str, FakeMapper.DEFAULT);
            return true;
        } catch (ParseException unused) {
            return false;
        }
    }

    public static Object parse(InputStream inputStream) {
        try {
            int i2 = JSONParser.DEFAULT_PERMISSIVE_MODE;
            JSONParser jSONParser = new JSONParser(i2);
            if (jSONParser.pBinStream == null) {
                jSONParser.pBinStream = new JSONParserInputStream(i2);
            }
            JSONParserInputStream jSONParserInputStream = jSONParser.pBinStream;
            jSONParserInputStream.getClass();
            InputStreamReader inputStreamReader = new InputStreamReader(inputStream, "utf8");
            DefaultMapper defaultMapper = defaultReader.DEFAULT;
            JsonReader jsonReader = defaultMapper.base;
            jSONParserInputStream.in = inputStreamReader;
            return jSONParserInputStream.parse(defaultMapper);
        } catch (Exception unused) {
            return null;
        }
    }

    public static <T> T parse(InputStream inputStream, Class<T> cls) {
        try {
            return (T) new JSONParser(JSONParser.DEFAULT_PERMISSIVE_MODE).parse(inputStream, defaultReader.getMapper((Class) cls));
        } catch (Exception unused) {
            return null;
        }
    }

    public static <T> T parse(InputStream inputStream, T t2) {
        try {
            return (T) new JSONParser(JSONParser.DEFAULT_PERMISSIVE_MODE).parse(inputStream, new UpdaterMapper(defaultReader, t2));
        } catch (Exception unused) {
            return null;
        }
    }

    public static Object parse(Reader reader) {
        try {
            int i2 = JSONParser.DEFAULT_PERMISSIVE_MODE;
            JSONParser jSONParser = new JSONParser(i2);
            if (jSONParser.pStream == null) {
                jSONParser.pStream = new JSONParserReader(i2);
            }
            JSONParserReader jSONParserReader = jSONParser.pStream;
            jSONParserReader.getClass();
            DefaultMapper defaultMapper = defaultReader.DEFAULT;
            JsonReader jsonReader = defaultMapper.base;
            jSONParserReader.in = reader;
            return jSONParserReader.parse(defaultMapper);
        } catch (Exception unused) {
            return null;
        }
    }

    public static <T> T parse(Reader reader, Class<T> cls) {
        try {
            return (T) new JSONParser(JSONParser.DEFAULT_PERMISSIVE_MODE).parse(reader, defaultReader.getMapper((Class) cls));
        } catch (Exception unused) {
            return null;
        }
    }

    public static <T> T parse(Reader reader, T t2) {
        try {
            return (T) new JSONParser(JSONParser.DEFAULT_PERMISSIVE_MODE).parse(reader, new UpdaterMapper(defaultReader, t2));
        } catch (Exception unused) {
            return null;
        }
    }

    public static <T> T parse(Reader reader, JsonReaderI<T> jsonReaderI) {
        try {
            return (T) new JSONParser(JSONParser.DEFAULT_PERMISSIVE_MODE).parse(reader, jsonReaderI);
        } catch (Exception unused) {
            return null;
        }
    }

    public static Object parse(String str) {
        try {
            int i2 = JSONParser.DEFAULT_PERMISSIVE_MODE;
            JSONParser jSONParser = new JSONParser(i2);
            if (jSONParser.pString == null) {
                jSONParser.pString = new JSONParserString(i2);
            }
            JSONParserString jSONParserString = jSONParser.pString;
            jSONParserString.getClass();
            DefaultMapper defaultMapper = defaultReader.DEFAULT;
            JsonReader jsonReader = defaultMapper.base;
            jSONParserString.in = str;
            jSONParserString.len = str.length();
            return jSONParserString.parse(defaultMapper);
        } catch (Exception unused) {
            return null;
        }
    }

    public static <T> T parse(String str, Class<T> cls) {
        try {
            return (T) new JSONParser(JSONParser.DEFAULT_PERMISSIVE_MODE).parse(str, defaultReader.getMapper((Class) cls));
        } catch (Exception unused) {
            return null;
        }
    }

    public static <T> T parse(String str, T t2) {
        try {
            return (T) new JSONParser(JSONParser.DEFAULT_PERMISSIVE_MODE).parse(str, new UpdaterMapper(defaultReader, t2));
        } catch (Exception unused) {
            return null;
        }
    }

    public static <T> T parse(String str, JsonReaderI<T> jsonReaderI) {
        try {
            return (T) new JSONParser(JSONParser.DEFAULT_PERMISSIVE_MODE).parse(str, jsonReaderI);
        } catch (Exception unused) {
            return null;
        }
    }

    public static Object parse(byte[] bArr) {
        try {
            int i2 = JSONParser.DEFAULT_PERMISSIVE_MODE;
            JSONParser jSONParser = new JSONParser(i2);
            if (jSONParser.pBytes == null) {
                jSONParser.pBytes = new JSONParserByteArray(i2);
            }
            JSONParserByteArray jSONParserByteArray = jSONParser.pBytes;
            jSONParserByteArray.getClass();
            DefaultMapper defaultMapper = defaultReader.DEFAULT;
            JsonReader jsonReader = defaultMapper.base;
            jSONParserByteArray.in = bArr;
            jSONParserByteArray.len = bArr.length;
            return jSONParserByteArray.parse(defaultMapper);
        } catch (Exception unused) {
            return null;
        }
    }

    public static <T> T parse(byte[] bArr, Class<T> cls) {
        try {
            int i2 = JSONParser.DEFAULT_PERMISSIVE_MODE;
            JSONParser jSONParser = new JSONParser(i2);
            JsonReaderI<T> mapper = defaultReader.getMapper((Class) cls);
            if (jSONParser.pBytes == null) {
                jSONParser.pBytes = new JSONParserByteArray(i2);
            }
            JSONParserByteArray jSONParserByteArray = jSONParser.pBytes;
            jSONParserByteArray.getClass();
            jSONParserByteArray.in = bArr;
            jSONParserByteArray.len = bArr.length;
            return (T) jSONParserByteArray.parse(mapper);
        } catch (Exception unused) {
            return null;
        }
    }

    public static <T> T parse(byte[] bArr, JsonReaderI<T> jsonReaderI) {
        try {
            int i2 = JSONParser.DEFAULT_PERMISSIVE_MODE;
            JSONParser jSONParser = new JSONParser(i2);
            if (jSONParser.pBytes == null) {
                jSONParser.pBytes = new JSONParserByteArray(i2);
            }
            JSONParserByteArray jSONParserByteArray = jSONParser.pBytes;
            jSONParserByteArray.getClass();
            JsonReader jsonReader = jsonReaderI.base;
            jSONParserByteArray.in = bArr;
            jSONParserByteArray.len = bArr.length;
            return (T) jSONParserByteArray.parse(jsonReaderI);
        } catch (Exception unused) {
            return null;
        }
    }

    public static Object parseKeepingOrder(Reader reader) {
        try {
            return new JSONParser(JSONParser.DEFAULT_PERMISSIVE_MODE).parse(reader, defaultReader.DEFAULT_ORDERED);
        } catch (Exception unused) {
            return null;
        }
    }

    public static Object parseKeepingOrder(String str) {
        try {
            return new JSONParser(JSONParser.DEFAULT_PERMISSIVE_MODE).parse(str, defaultReader.DEFAULT_ORDERED);
        } catch (Exception unused) {
            return null;
        }
    }

    public static Object parseStrict(Reader reader) throws ParseException, IOException {
        return new JSONParser(JSONParser.MODE_RFC4627).parse(reader, defaultReader.DEFAULT);
    }

    public static Object parseStrict(String str) throws ParseException {
        return new JSONParser(JSONParser.MODE_RFC4627).parse(str, defaultReader.DEFAULT);
    }

    public static Object parseWithException(InputStream inputStream) throws ParseException, IOException {
        return new JSONParser(JSONParser.DEFAULT_PERMISSIVE_MODE).parse(inputStream, defaultReader.DEFAULT);
    }

    public static Object parseWithException(Reader reader) throws ParseException, IOException {
        return new JSONParser(JSONParser.DEFAULT_PERMISSIVE_MODE).parse(reader, defaultReader.DEFAULT);
    }

    public static Object parseWithException(String str) throws ParseException {
        return new JSONParser(JSONParser.DEFAULT_PERMISSIVE_MODE).parse(str, defaultReader.DEFAULT);
    }

    public static <T> T parseWithException(String str, Class<T> cls) throws ParseException {
        return (T) new JSONParser(JSONParser.DEFAULT_PERMISSIVE_MODE).parse(str, defaultReader.getMapper((Class) cls));
    }

    public static Object parseWithException(byte[] bArr) throws ParseException, IOException {
        int i2 = JSONParser.DEFAULT_PERMISSIVE_MODE;
        JSONParser jSONParser = new JSONParser(i2);
        DefaultMapper defaultMapper = defaultReader.DEFAULT;
        if (jSONParser.pBytes == null) {
            jSONParser.pBytes = new JSONParserByteArray(i2);
        }
        JSONParserByteArray jSONParserByteArray = jSONParser.pBytes;
        jSONParserByteArray.getClass();
        JsonReader jsonReader = defaultMapper.base;
        jSONParserByteArray.in = bArr;
        jSONParserByteArray.len = bArr.length;
        return jSONParserByteArray.parse(defaultMapper);
    }

    public static <T> void registerReader(Class<T> cls, JsonReaderI<T> jsonReaderI) {
        defaultReader.registerReader(cls, jsonReaderI);
    }

    public static <T> void registerWriter(Class<?> cls, JsonWriterI<T> jsonWriterI) {
        defaultWriter.registerWriter(jsonWriterI, cls);
    }

    public static <T> void remapField(Class<T> cls, String str, String str2) {
        JsonReader jsonReader = defaultReader;
        JsonReaderI<T> mapper = jsonReader.getMapper((Class) cls);
        if (!(mapper instanceof MapperRemapped)) {
            MapperRemapped mapperRemapped = new MapperRemapped(mapper.base);
            mapperRemapped.parent = mapper;
            mapperRemapped.rename = new HashMap();
            jsonReader.registerReader(cls, mapperRemapped);
            mapper = mapperRemapped;
        }
        ((MapperRemapped) mapper).rename.put(str, str2);
        JsonWriter jsonWriter = defaultWriter;
        JsonWriterI<T> beansWriterASMRemap = (JsonWriterI) jsonWriter.data.get(cls);
        if (!(beansWriterASMRemap instanceof BeansWriterASMRemap)) {
            beansWriterASMRemap = new BeansWriterASMRemap();
            jsonWriter.registerWriter(beansWriterASMRemap, cls);
        }
        ((BeansWriterASMRemap) beansWriterASMRemap).rename.put(str2, str);
    }

    public static String toJSONString(Object obj) {
        return toJSONString(obj, COMPRESSION);
    }

    public static String toJSONString(Object obj, JSONStyle jSONStyle) {
        StringBuilder sb = new StringBuilder();
        try {
            writeJSONString(obj, sb, jSONStyle);
        } catch (IOException unused) {
        }
        return sb.toString();
    }

    public static String uncompress(String str) {
        return compress(str, JSONStyle.NO_COMPRESS);
    }

    public static void writeJSONString(Object obj, Appendable appendable) throws IOException {
        writeJSONString(obj, appendable, COMPRESSION);
    }

    public static void writeJSONString(Object obj, Appendable appendable, JSONStyle jSONStyle) throws IOException {
        JsonWriterI<?> jsonWriterI;
        if (obj == null) {
            appendable.append("null");
            return;
        }
        Class<?> cls = obj.getClass();
        JsonWriter jsonWriter = defaultWriter;
        JsonWriterI<?> jsonWriterI2 = jsonWriter.data.get(cls);
        if (jsonWriterI2 == null) {
            if (cls.isArray()) {
                jsonWriterI = JsonWriter.arrayWriter;
            } else {
                Class<?> cls2 = obj.getClass();
                Iterator<JsonWriter.WriterByInterface> it = jsonWriter.writerInterfaces.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        jsonWriterI = null;
                        break;
                    }
                    JsonWriter.WriterByInterface next = it.next();
                    if (next._interface.isAssignableFrom(cls2)) {
                        jsonWriterI = next._writer;
                        break;
                    }
                }
                if (jsonWriterI == null) {
                    jsonWriterI = JsonWriter.beansWriterASM;
                }
            }
            jsonWriterI2 = jsonWriterI;
            defaultWriter.registerWriter(jsonWriterI2, cls);
        }
        jsonWriterI2.writeJSONString(obj, appendable, jSONStyle);
    }
}
