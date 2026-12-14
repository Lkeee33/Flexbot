package com.amazon.device.utils.det;

import android.os.Build;
import androidx.fragment.app.BackStackRecord$$ExternalSyntheticOutline0;
import com.amazon.identity.auth.device.api.DeviceDataKeys;
import com.amazonaws.cognito.clientcontext.datacollection.DataRecordKey;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.Writer;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: loaded from: classes23.dex */
public class DetUtil {
    private static final Pattern HEADER_VALUE_REGEX = Pattern.compile("^(.+?): (.+)$");
    private static final String TAG = "DetUtil";
    private static final String TRACE_HASH_CODE_HEADER_KEY = "TraceHashCode";
    private static final SimpleDateFormat sDetDateFormat;
    private int mDetUploadTimeOut;

    public interface BodyWriter {
        void write(BufferedReader bufferedReader, Writer writer) throws Exception;
    }

    public static class DefaultHeaderProcessor implements HeaderProcessor {
        private final HeaderProcessor mDefaultHeaderProcessor;
        private final Map<String, HeaderProcessor> mHeaderProcessors;

        public DefaultHeaderProcessor(Map<String, HeaderProcessor> map, HeaderProcessor headerProcessor) {
            this.mHeaderProcessors = map;
            this.mDefaultHeaderProcessor = headerProcessor;
        }

        @Override // com.amazon.device.utils.det.DetUtil.HeaderProcessor
        public void process(String str, String str2, Writer writer) throws Exception {
            HeaderProcessor headerProcessor = this.mHeaderProcessors.get(str);
            if (headerProcessor != null) {
                headerProcessor.process(str, str2, writer);
            } else {
                this.mDefaultHeaderProcessor.process(str, str2, writer);
            }
        }
    }

    public interface HeaderProcessor {
        void process(String str, String str2, Writer writer) throws Exception;
    }

    public static class HeaderWriter implements HeaderProcessor {
        private static final String HEADER_DELIMETER = ": ";
        private static final String NEW_LINE = "\n";

        @Override // com.amazon.device.utils.det.DetUtil.HeaderProcessor
        public void process(String str, String str2, Writer writer) throws Exception {
            if (str == null) {
                str = "null";
            }
            writer.write(str);
            writer.write(HEADER_DELIMETER);
            if (str2 == null) {
                str2 = "null";
            }
            writer.write(str2);
            writer.write("\n");
        }
    }

    public static class PlainBodyWriter implements BodyWriter {
        @Override // com.amazon.device.utils.det.DetUtil.BodyWriter
        public void write(BufferedReader bufferedReader, Writer writer) throws Exception {
            char[] cArr = new char[8192];
            while (true) {
                int i2 = bufferedReader.read(cArr, 0, 8192);
                if (i2 == -1) {
                    return;
                } else {
                    writer.write(cArr, 0, i2);
                }
            }
        }
    }

    public static class ReplaceHeader implements HeaderProcessor {
        private String mNewHeader;
        private HeaderProcessor mNextProcessor;

        public ReplaceHeader(String str, HeaderProcessor headerProcessor) {
            this.mNewHeader = str;
            this.mNextProcessor = headerProcessor;
        }

        @Override // com.amazon.device.utils.det.DetUtil.HeaderProcessor
        public void process(String str, String str2, Writer writer) throws Exception {
            this.mNextProcessor.process(this.mNewHeader, str2, writer);
        }
    }

    public static class ReplaceValue implements HeaderProcessor {
        private HeaderProcessor mNextProcessor;
        private Map<String, String> mReplaceValueMap;

        public ReplaceValue(Map<String, String> map, HeaderProcessor headerProcessor) {
            this.mReplaceValueMap = map;
            this.mNextProcessor = headerProcessor;
        }

        @Override // com.amazon.device.utils.det.DetUtil.HeaderProcessor
        public void process(String str, String str2, Writer writer) throws Exception {
            String str3 = this.mReplaceValueMap.get(str2);
            if (str3 == null) {
                this.mNextProcessor.process(str, str2, writer);
            } else {
                this.mNextProcessor.process(str, str3, writer);
            }
        }
    }

    static {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyMMdd:HHmmss", Locale.US);
        sDetDateFormat = simpleDateFormat;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
    }

    public DetUtil() {
        this.mDetUploadTimeOut = (int) TimeUnit.MILLISECONDS.convert(120L, TimeUnit.SECONDS);
    }

    public DetUtil(int i2) {
        TimeUnit.MILLISECONDS.convert(120L, TimeUnit.SECONDS);
        this.mDetUploadTimeOut = i2;
    }

    public void addEventsSectionHeader(Writer writer) throws Exception {
        writer.write("\n[Events]\n");
    }

    public void addMetadataSectionHeader(HeaderProcessor headerProcessor, String str, Map<String, String> map, Writer writer) throws Exception {
        writer.write("[Metadata]\n");
        headerProcessor.process(DeviceDataKeys.KEY_DEVICE_TYPE, str, writer);
        headerProcessor.process("SystemVersion", Build.FINGERPRINT, writer);
        headerProcessor.process(DataRecordKey.BUILD_TYPE, Build.TYPE, writer);
        headerProcessor.process("BuildTags", Build.TAGS, writer);
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (entry.getKey() == null || entry.getValue() == null) {
                    entry.getKey();
                    entry.getValue();
                } else {
                    headerProcessor.process(entry.getKey(), entry.getValue(), writer);
                }
            }
        }
    }

    public byte[] compressMessage(byte[] bArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream((int) (bArr.length * 0.19999999f));
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
        try {
            gZIPOutputStream.write(bArr);
            return byteArrayOutputStream.toByteArray();
        } finally {
            gZIPOutputStream.close();
        }
    }

    public String createDetMfbsHeader(Long l2) throws Exception {
        StringBuilder sbM = BackStackRecord$$ExternalSyntheticOutline0.m(150, "\nFiles: messages.0\n------------------\nMFBS/1.0 1\n\nContent-Type: text/plain\nContent-Encoding: GZIP\nContent-Length: ");
        sbM.append(l2.toString());
        sbM.append("\nContent-Name: Content\n\n");
        return sbM.toString();
    }

    public String formatDate(long j2) {
        return sDetDateFormat.format(new Date(j2));
    }

    public String processHeaders(BufferedReader bufferedReader, Writer writer, HeaderProcessor headerProcessor) throws Exception {
        String str = null;
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null || "".equals(line.trim())) {
                break;
            }
            Matcher matcher = HEADER_VALUE_REGEX.matcher(line);
            if (matcher.matches()) {
                String strGroup = matcher.group(1);
                String strGroup2 = matcher.group(2);
                headerProcessor.process(strGroup, strGroup2, writer);
                if (strGroup.equals(TRACE_HASH_CODE_HEADER_KEY)) {
                    str = strGroup2;
                }
            }
        }
        return str;
    }
}
