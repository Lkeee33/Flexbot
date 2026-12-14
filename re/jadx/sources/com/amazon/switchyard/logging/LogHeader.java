package com.amazon.switchyard.logging;

import a.G$$ExternalSyntheticOutline0;
import android.os.Build;
import com.google.common.base.Charsets;
import com.google.common.io.Closer;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes18.dex */
class LogHeader {
    private final LogConfig logConfig;
    private final LogDeviceInfo logDeviceInfo;

    public static class Header {
        final String brand;
        final String buildNumber;
        final String buildTags;
        final String buildType;
        final String deviceUuid;
        final String manufacturer;
        final String osVersion;
        final String systemVersion;
        final String userId;

        public Header(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
            this.buildNumber = str;
            this.deviceUuid = str2;
            this.userId = str3;
            this.systemVersion = str4;
            this.osVersion = str5;
            this.brand = str6;
            this.manufacturer = str7;
            this.buildType = str8;
            this.buildTags = str9;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && getClass() == obj.getClass()) {
                Header header = (Header) obj;
                String str = this.buildNumber;
                if (str == null ? header.buildNumber != null : !str.equals(header.buildNumber)) {
                    return false;
                }
                String str2 = this.deviceUuid;
                if (str2 == null ? header.deviceUuid != null : !str2.equals(header.deviceUuid)) {
                    return false;
                }
                String str3 = this.userId;
                if (str3 == null ? header.userId != null : !str3.equals(header.userId)) {
                    return false;
                }
                String str4 = this.systemVersion;
                if (str4 == null ? header.systemVersion != null : !str4.equals(header.systemVersion)) {
                    return false;
                }
                String str5 = this.osVersion;
                if (str5 == null ? header.osVersion != null : !str5.equals(header.osVersion)) {
                    return false;
                }
                String str6 = this.brand;
                if (str6 == null ? header.brand != null : !str6.equals(header.brand)) {
                    return false;
                }
                String str7 = this.manufacturer;
                if (str7 == null ? header.manufacturer != null : !str7.equals(header.manufacturer)) {
                    return false;
                }
                String str8 = this.buildType;
                if (str8 == null ? header.buildType != null : !str8.equals(header.buildType)) {
                    return false;
                }
                String str9 = this.buildTags;
                if (str9 != null) {
                    return str9.equals(header.buildTags);
                }
                if (header.buildTags == null) {
                    return true;
                }
            }
            return false;
        }

        public String getDeviceUuid() {
            return this.deviceUuid;
        }

        public String getUserId() {
            return this.userId;
        }

        public int hashCode() {
            String str = this.buildNumber;
            int iHashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.deviceUuid;
            int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.userId;
            int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.systemVersion;
            int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
            String str5 = this.osVersion;
            int iHashCode5 = (iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
            String str6 = this.brand;
            int iHashCode6 = (iHashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
            String str7 = this.manufacturer;
            int iHashCode7 = (iHashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31;
            String str8 = this.buildType;
            int iHashCode8 = (iHashCode7 + (str8 != null ? str8.hashCode() : 0)) * 31;
            String str9 = this.buildTags;
            return iHashCode8 + (str9 != null ? str9.hashCode() : 0);
        }
    }

    @Inject
    public LogHeader(LogDeviceInfo logDeviceInfo, LogConfig logConfig) {
        this.logDeviceInfo = logDeviceInfo;
        this.logConfig = logConfig;
    }

    private String getMetadata(String str) {
        return str != null ? str.substring(str.indexOf(":") + 1, str.length()).trim() : "";
    }

    public Header createHeader() {
        return new Header(this.logDeviceInfo.getBuildNumber(), this.logDeviceInfo.getDeviceId(), this.logConfig.getUserId(), Build.DISPLAY, Build.VERSION.RELEASE, Build.BRAND, Build.MANUFACTURER, Build.TYPE, Build.TAGS);
    }

    public String createMetadata() {
        return createMetadata(createHeader());
    }

    public String createMetadata(Header header) {
        StringBuilder sb = new StringBuilder("[Metadata]\nBuildNumber: ");
        sb.append(header.buildNumber);
        sb.append("\nDevice UUID: ");
        sb.append(header.deviceUuid);
        sb.append("\nUser id: ");
        sb.append(header.userId);
        sb.append("\nSystemVersion: ");
        sb.append(header.systemVersion);
        sb.append("\nOS Version: ");
        sb.append(header.osVersion);
        sb.append("\nBrand: ");
        sb.append(header.brand);
        sb.append("\nManufacturer: ");
        sb.append(header.manufacturer);
        sb.append("\nBuildType: ");
        sb.append(header.buildType);
        sb.append("\nBuildTags: ");
        return G$$ExternalSyntheticOutline0.m(sb, header.buildTags, "\n\n");
    }

    public Header readMetadata(File file) throws Throwable {
        Closer closerCreate = Closer.create();
        try {
            try {
                FileInputStream fileInputStream = new FileInputStream(file);
                closerCreate.register(fileInputStream);
                InputStreamReader inputStreamReader = new InputStreamReader(fileInputStream, Charsets.UTF_8);
                closerCreate.register(inputStreamReader);
                BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
                closerCreate.register(bufferedReader);
                if (!"[Metadata]".equals(bufferedReader.readLine())) {
                    try {
                        closerCreate.close();
                    } catch (IOException unused) {
                    }
                    return null;
                }
                Header header = new Header(getMetadata(bufferedReader.readLine()), getMetadata(bufferedReader.readLine()), getMetadata(bufferedReader.readLine()), getMetadata(bufferedReader.readLine()), getMetadata(bufferedReader.readLine()), getMetadata(bufferedReader.readLine()), getMetadata(bufferedReader.readLine()), getMetadata(bufferedReader.readLine()), getMetadata(bufferedReader.readLine()));
                try {
                    closerCreate.close();
                } catch (IOException unused2) {
                }
                return header;
            } catch (IOException unused3) {
            }
        } catch (IOException unused4) {
            closerCreate.close();
            return null;
        } catch (Throwable th) {
            try {
                closerCreate.close();
                throw th;
            } catch (IOException unused5) {
                throw th;
            }
        }
        return null;
    }
}
