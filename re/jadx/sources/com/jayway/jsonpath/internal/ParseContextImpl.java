package com.jayway.jsonpath.internal;

import com.jayway.jsonpath.Configuration;
import com.jayway.jsonpath.ParseContext;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.net.URL;

/* JADX INFO: loaded from: classes16.dex */
public class ParseContextImpl implements ParseContext {
    public final Configuration configuration;

    public ParseContextImpl() {
        this(Configuration.defaultConfiguration());
    }

    public ParseContextImpl(Configuration configuration) {
        this.configuration = configuration;
    }

    public final JsonContext parse(File file) throws Throwable {
        Utils.notNull(file, "json file can not be null", new Object[0]);
        FileInputStream fileInputStream = null;
        try {
            FileInputStream fileInputStream2 = new FileInputStream(file);
            try {
                JsonContext jsonContext = parse(fileInputStream2);
                Utils.closeQuietly(fileInputStream2);
                return jsonContext;
            } catch (Throwable th) {
                th = th;
                fileInputStream = fileInputStream2;
                Utils.closeQuietly(fileInputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final JsonContext parse(InputStream inputStream) {
        Configuration configuration = this.configuration;
        Utils.notNull(inputStream, "json input stream can not be null", new Object[0]);
        Utils.notNull("UTF-8", "charset can not be null", new Object[0]);
        try {
            return new JsonContext(configuration.jsonProvider.parse(inputStream, "UTF-8"), configuration);
        } finally {
            Utils.closeQuietly(inputStream);
        }
    }

    public final JsonContext parse(String str) {
        Utils.notEmpty(str, "json string can not be null or empty", new Object[0]);
        Configuration configuration = this.configuration;
        return new JsonContext(configuration.jsonProvider.parse(str), configuration);
    }

    @Deprecated
    public final JsonContext parse(URL url) throws Throwable {
        InputStream inputStreamOpenStream;
        Utils.notNull(url, "url can not be null", new Object[0]);
        try {
            inputStreamOpenStream = url.openStream();
            try {
                JsonContext jsonContext = parse(inputStreamOpenStream);
                Utils.closeQuietly(inputStreamOpenStream);
                return jsonContext;
            } catch (Throwable th) {
                th = th;
                Utils.closeQuietly(inputStreamOpenStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            inputStreamOpenStream = null;
        }
    }
}
