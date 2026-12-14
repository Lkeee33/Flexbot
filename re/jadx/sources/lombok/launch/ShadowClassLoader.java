package lombok.launch;

import a.G$$ExternalSyntheticOutline0;
import androidx.activity.result.ActivityResultRegistry$$ExternalSyntheticOutline0;
import com.amazonaws.services.s3.model.InstructionFileId;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Vector;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* JADX INFO: loaded from: classes20.dex */
public final class ShadowClassLoader extends ClassLoader {
    private static final String SELF_NAME = "lombok/launch/ShadowClassLoader.class";
    public final String SELF_BASE;
    public final File SELF_BASE_FILE;
    public final int SELF_BASE_LENGTH;
    public final HashMap fileRootCache;
    public final ArrayList highlanders;
    public final HashMap jarLocCache;
    public final HashMap mapJarPathToTracker;
    public final ArrayList override;
    public final ArrayList parentExclusion;
    public final Set<ClassLoader> prependedParentLoaders;
    public final String sclSuffix;
    private static final ConcurrentMap<String, Class<?>> highlanderMap = new ConcurrentHashMap();
    private static final Map<Object, String> mapTrackerToJarPath = new WeakHashMap();
    private static final Map<Object, Set<String>> mapTrackerToJarContents = new WeakHashMap();

    public ShadowClassLoader(ClassLoader classLoader, List list, List list2) {
        super(classLoader);
        this.override = new ArrayList();
        this.parentExclusion = new ArrayList();
        this.highlanders = new ArrayList();
        this.prependedParentLoaders = Collections.newSetFromMap(new IdentityHashMap());
        this.mapJarPathToTracker = new HashMap();
        this.fileRootCache = new HashMap();
        this.jarLocCache = new HashMap();
        this.sclSuffix = "lombok";
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String strReplace = ((String) it.next()).replace(InstructionFileId.DOT, "/");
                if (!strReplace.endsWith("/")) {
                    strReplace = strReplace.concat("/");
                }
                this.parentExclusion.add(strReplace);
            }
        }
        if (list2 != null) {
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                this.highlanders.add((String) it2.next());
            }
        }
        URL resource = ShadowClassLoader.class.getResource("ShadowClassLoader.class");
        String string = resource == null ? null : resource.toString();
        if (string == null || !string.endsWith(SELF_NAME)) {
            ClassLoader classLoader2 = ShadowClassLoader.class.getClassLoader();
            StringBuilder sb = new StringBuilder("ShadowLoader can't find itself. SCL loader type: ");
            sb.append(classLoader2 == null ? "*NULL*" : classLoader2.getClass().toString());
            throw new RuntimeException(sb.toString());
        }
        int length = string.length() - 37;
        this.SELF_BASE_LENGTH = length;
        String strUrlDecode = urlDecode(string.substring(0, length));
        this.SELF_BASE = strUrlDecode;
        if (strUrlDecode.startsWith("jar:file:") && strUrlDecode.endsWith("!/")) {
            this.SELF_BASE_FILE = new File(MetricSchema$$ExternalSyntheticOutline2.m(2, 9, strUrlDecode));
        } else if (strUrlDecode.startsWith("file:")) {
            this.SELF_BASE_FILE = new File(strUrlDecode.substring(5));
        } else {
            this.SELF_BASE_FILE = new File(strUrlDecode);
        }
        String property = System.getProperty("shadow.override.lombok");
        if (property == null || property.isEmpty()) {
            return;
        }
        StringBuilder sb2 = new StringBuilder("\\s*");
        sb2.append(File.pathSeparatorChar == ';' ? ";" : ":");
        sb2.append("\\s*");
        for (String str : property.split(sb2.toString())) {
            if (str.endsWith("/*") || str.endsWith(String.valueOf(File.separator).concat("*"))) {
                for (File file : new File(MetricSchema$$ExternalSyntheticOutline2.m(2, 0, str)).listFiles()) {
                    if (file.getName().toLowerCase().endsWith(".jar") && file.canRead() && file.isFile()) {
                        this.override.add(file);
                    }
                }
            } else {
                this.override.add(new File(str));
            }
        }
    }

    public static Set getJarMemberSet(String str) {
        try {
            JarFile jarFile = new JarFile(str);
            int iHighestOneBit = Integer.highestOneBit(jarFile.size());
            if (iHighestOneBit != jarFile.size()) {
                iHighestOneBit <<= 1;
            }
            if (iHighestOneBit == 0) {
                iHighestOneBit = 1;
            }
            HashSet hashSet = new HashSet(iHighestOneBit >> 1, 2);
            try {
                try {
                    Enumeration<JarEntry> enumerationEntries = jarFile.entries();
                    while (enumerationEntries.hasMoreElements()) {
                        JarEntry jarEntryNextElement = enumerationEntries.nextElement();
                        if (!jarEntryNextElement.isDirectory()) {
                            hashSet.add(jarEntryNextElement.getName());
                        }
                    }
                    jarFile.close();
                    return hashSet;
                } catch (Throwable th) {
                    jarFile.close();
                    throw th;
                }
            } catch (Exception unused) {
                jarFile.close();
                return hashSet;
            }
        } catch (Exception unused2) {
            return Collections.EMPTY_SET;
        }
    }

    private static boolean sclFileContainsSuffix(InputStream inputStream, String str) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, "UTF-8"));
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                return false;
            }
            String strTrim = line.trim();
            if (!strTrim.isEmpty() && strTrim.charAt(0) != '#' && strTrim.equals(str)) {
                return true;
            }
        }
    }

    private static String urlDecode(String str) {
        try {
            return URLDecoder.decode(str.replaceAll("\\+", "%2B"), "UTF-8");
        } catch (UnsupportedEncodingException unused) {
            throw new InternalError("UTF-8 not supported");
        }
    }

    @Override // java.lang.ClassLoader
    public final URL getResource(String str) {
        return getResource_(str, false);
    }

    public final URL getResourceFromLocation(String str, String str2, File file) {
        File absoluteFile;
        Set<String> set;
        if (file.isDirectory()) {
            if (str2 != null) {
                try {
                    File file2 = new File(file, str2);
                    if (file2.isFile() && file2.canRead()) {
                        return file2.toURI().toURL();
                    }
                } catch (MalformedURLException | Exception unused) {
                    return null;
                }
            }
            File file3 = new File(file, str);
            if (file3.isFile() && file3.canRead()) {
                return file3.toURI().toURL();
            }
            return null;
        }
        if (!file.isFile() || !file.canRead()) {
            return null;
        }
        try {
            absoluteFile = file.getCanonicalFile();
        } catch (Exception unused2) {
            absoluteFile = file.getAbsoluteFile();
        }
        String absolutePath = absoluteFile.getAbsolutePath();
        Map<Object, String> map = mapTrackerToJarPath;
        synchronized (map) {
            try {
                Object obj = this.mapJarPathToTracker.get(absolutePath);
                if (obj != null) {
                    set = mapTrackerToJarContents.get(obj);
                } else {
                    Iterator<Map.Entry<Object, String>> it = map.entrySet().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            Object obj2 = new Object();
                            Set<String> jarMemberSet = getJarMemberSet(absolutePath);
                            mapTrackerToJarContents.put(obj2, jarMemberSet);
                            mapTrackerToJarPath.put(obj2, absolutePath);
                            this.mapJarPathToTracker.put(absolutePath, obj2);
                            set = jarMemberSet;
                            break;
                        }
                        Map.Entry<Object, String> next = it.next();
                        if (next.getValue().equals(absolutePath)) {
                            Object key = next.getKey();
                            this.mapJarPathToTracker.put(absolutePath, key);
                            set = mapTrackerToJarContents.get(key);
                            break;
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        String string = absoluteFile.toURI().toString();
        try {
            if (set.contains(str2)) {
                return new URI("jar:" + string + "!/" + str2).toURL();
            }
        } catch (Exception unused3) {
        }
        if (!set.contains(str)) {
            return null;
        }
        return new URI("jar:" + string + "!/" + str).toURL();
    }

    public final URL getResourceSkippingSelf(String str) throws IOException {
        URL resource = super.getResource(str);
        if (resource == null) {
            return null;
        }
        if (!partOfShadow(resource.toString(), str)) {
            return resource;
        }
        Enumeration<URL> resources = super.getResources(str);
        while (resources.hasMoreElements()) {
            URL urlNextElement = resources.nextElement();
            if (!partOfShadow(urlNextElement.toString(), str)) {
                return urlNextElement;
            }
        }
        return null;
    }

    public final URL getResource_(String str, boolean z2) {
        String str2;
        URL resource;
        if (str.endsWith(".class")) {
            str2 = String.valueOf(str.substring(0, str.length() - 6)) + ".SCL." + this.sclSuffix;
        } else {
            str2 = null;
        }
        ArrayList arrayList = this.override;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            URL resourceFromLocation = getResourceFromLocation(str, str2, (File) it.next());
            if (resourceFromLocation != null) {
                return resourceFromLocation;
            }
        }
        if (arrayList.isEmpty()) {
            URL resourceFromLocation2 = getResourceFromLocation(str, str2, this.SELF_BASE_FILE);
            if (resourceFromLocation2 != null) {
                return resourceFromLocation2;
            }
            if (str2 != null && (resource = super.getResource(str2)) != null && (!z2 || partOfShadow(resource.toString(), str2))) {
                return resource;
            }
            URL resource2 = super.getResource(str);
            if (resource2 != null && (!z2 || partOfShadow(resource2.toString(), str))) {
                return resource2;
            }
        } else if (!z2) {
            if (str2 != null) {
                try {
                    URL resourceSkippingSelf = getResourceSkippingSelf(str2);
                    if (resourceSkippingSelf != null) {
                        return resourceSkippingSelf;
                    }
                } catch (IOException unused) {
                }
            }
            try {
                return getResourceSkippingSelf(str);
            } catch (IOException unused2) {
                return null;
            }
        }
        return null;
    }

    @Override // java.lang.ClassLoader
    public final Enumeration<URL> getResources(String str) throws IOException {
        URL resourceFromLocation;
        boolean zEndsWith = str.endsWith(".class");
        String str2 = this.sclSuffix;
        String strM = zEndsWith ? G$$ExternalSyntheticOutline0.m(new StringBuilder(String.valueOf(str.substring(0, str.length() - 6))), ".SCL.", str2) : null;
        Vector vector = new Vector();
        ArrayList arrayList = this.override;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            URL resourceFromLocation2 = getResourceFromLocation(str, strM, (File) it.next());
            if (resourceFromLocation2 != null) {
                vector.add(resourceFromLocation2);
            }
        }
        if (arrayList.isEmpty() && (resourceFromLocation = getResourceFromLocation(str, strM, this.SELF_BASE_FILE)) != null) {
            vector.add(resourceFromLocation);
        }
        Enumeration<URL> resources = super.getResources(str);
        while (resources.hasMoreElements()) {
            URL urlNextElement = resources.nextElement();
            if (isPartOfShadowSuffix(urlNextElement.toString(), str, str2)) {
                vector.add(urlNextElement);
            }
        }
        if (strM != null) {
            Enumeration<URL> resources2 = super.getResources(strM);
            while (resources2.hasMoreElements()) {
                URL urlNextElement2 = resources2.nextElement();
                if (isPartOfShadowSuffix(urlNextElement2.toString(), strM, str2)) {
                    vector.add(urlNextElement2);
                }
            }
        }
        return vector.elements();
    }

    public final boolean isPartOfShadowSuffix(String str, String str2, String str3) {
        int iIndexOf;
        ZipEntry nextEntry;
        if (str != null) {
            if (str.startsWith("file:/")) {
                String strUrlDecode = urlDecode(str.substring(5));
                if (strUrlDecode.length() > str2.length() && strUrlDecode.endsWith(str2) && strUrlDecode.charAt((strUrlDecode.length() - str2.length()) - 1) == '/') {
                    String strSubstring = strUrlDecode.substring(0, (strUrlDecode.length() - str2.length()) - 1);
                    String strM = G$$ExternalSyntheticOutline0.m(new StringBuilder(String.valueOf(strSubstring)), "::", str3);
                    HashMap map = this.fileRootCache;
                    Boolean bool = (Boolean) map.get(strM);
                    if (bool != null) {
                        return bool.booleanValue();
                    }
                    try {
                        FileInputStream fileInputStream = new FileInputStream(new File(String.valueOf(strSubstring).concat("/META-INF/ShadowClassLoader")));
                        try {
                            boolean zSclFileContainsSuffix = sclFileContainsSuffix(fileInputStream, str3);
                            map.put(strM, Boolean.valueOf(zSclFileContainsSuffix));
                            return zSclFileContainsSuffix;
                        } finally {
                            fileInputStream.close();
                        }
                    } catch (FileNotFoundException unused) {
                        map.put(strM, Boolean.FALSE);
                    } catch (IOException unused2) {
                        map.put(strM, Boolean.FALSE);
                    }
                }
            } else if (str.startsWith("jar:") && (iIndexOf = str.indexOf(33)) != -1) {
                String strSubstring2 = str.substring(4, iIndexOf);
                String strM2 = G$$ExternalSyntheticOutline0.m(new StringBuilder(String.valueOf(strSubstring2)), "::", str3);
                HashMap map2 = this.jarLocCache;
                Boolean bool2 = (Boolean) map2.get(strM2);
                if (bool2 != null) {
                    return bool2.booleanValue();
                }
                if (strSubstring2.startsWith("file:/")) {
                    strSubstring2 = urlDecode(strSubstring2.substring(5));
                }
                try {
                    FileInputStream fileInputStream2 = new FileInputStream(strSubstring2);
                    try {
                        ZipInputStream zipInputStream = new ZipInputStream(fileInputStream2);
                        do {
                            try {
                                nextEntry = zipInputStream.getNextEntry();
                                if (nextEntry == null) {
                                    map2.put(strM2, Boolean.FALSE);
                                    zipInputStream.close();
                                    fileInputStream2.close();
                                    return false;
                                }
                            } catch (Throwable th) {
                                zipInputStream.close();
                                throw th;
                            }
                        } while (!"META-INF/ShadowClassLoader".equals(nextEntry.getName()));
                        boolean zSclFileContainsSuffix2 = sclFileContainsSuffix(zipInputStream, str3);
                        map2.put(strM2, Boolean.valueOf(zSclFileContainsSuffix2));
                        zipInputStream.close();
                        fileInputStream2.close();
                        return zSclFileContainsSuffix2;
                    } catch (Throwable th2) {
                        fileInputStream2.close();
                        throw th2;
                    }
                } catch (FileNotFoundException unused3) {
                    map2.put(strM2, Boolean.FALSE);
                } catch (IOException unused4) {
                    map2.put(strM2, Boolean.FALSE);
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.ClassLoader, lombok.launch.ShadowClassLoader] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.ClassLoader] */
    /* JADX WARN: Type inference failed for: r8v5, types: [lombok.launch.ShadowClassLoader] */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.lang.Class, java.lang.Class<?>] */
    @Override // java.lang.ClassLoader
    public final Class<?> loadClass(String str, boolean z2) throws ClassNotFoundException {
        Class<?> clsDefineClass;
        Class<?> clsPutIfAbsent;
        Class<?> cls;
        Class<?> clsFindLoadedClass = findLoadedClass(str);
        if (clsFindLoadedClass != null) {
            return clsFindLoadedClass;
        }
        ArrayList arrayList = this.highlanders;
        if (arrayList.contains(str) && (cls = highlanderMap.get(str)) != null) {
            return cls;
        }
        String strConcat = String.valueOf(str.replace(InstructionFileId.DOT, "/")).concat(".class");
        URL resource_ = getResource_(strConcat, true);
        if (resource_ == null) {
            Iterator it = this.parentExclusion.iterator();
            do {
                if (!it.hasNext()) {
                    try {
                        Iterator<ClassLoader> it2 = this.prependedParentLoaders.iterator();
                        while (it2.hasNext()) {
                            Class<?> clsLoadClass = it2.next().loadClass(str);
                            if (clsLoadClass != null) {
                                return clsLoadClass;
                            }
                        }
                        this = super.loadClass(str, z2);
                        return this;
                    } catch (ClassNotFoundException e2) {
                        String str2 = this.sclSuffix;
                        StringBuilder sbM = ActivityResultRegistry$$ExternalSyntheticOutline0.m("secondaryLoading.SCL.", str2, "/");
                        sbM.append(str.replace(InstructionFileId.DOT, "/"));
                        sbM.append(".SCL.");
                        sbM.append(str2);
                        resource_ = this.getResource_(sbM.toString(), true);
                        if (resource_ == null) {
                            throw e2;
                        }
                    }
                }
            } while (!strConcat.startsWith((String) it.next()));
        }
        if (resource_ == null) {
            throw new ClassNotFoundException(str);
        }
        try {
            InputStream inputStreamOpenStream = resource_.openStream();
            try {
                byte[] bArr = new byte[65536];
                int i2 = 0;
                while (true) {
                    int i3 = inputStreamOpenStream.read(bArr, i2, bArr.length - i2);
                    if (i3 == -1) {
                        break;
                    }
                    i2 += i3;
                    if (i2 == bArr.length) {
                        byte[] bArr2 = new byte[bArr.length * 2];
                        System.arraycopy(bArr, 0, bArr2, 0, i2);
                        bArr = bArr2;
                    }
                }
                inputStreamOpenStream.close();
                try {
                    clsDefineClass = this.defineClass(str, bArr, 0, i2);
                } catch (LinkageError e3) {
                    if (!arrayList.contains(str) || (cls = highlanderMap.get(str)) == null) {
                        try {
                            Class<?> clsFindLoadedClass2 = this.findLoadedClass(str);
                            if (clsFindLoadedClass2 == null) {
                                throw e3;
                            }
                            clsDefineClass = clsFindLoadedClass2;
                        } catch (LinkageError unused) {
                            throw e3;
                        }
                    }
                    return cls;
                }
                Class<?> cls2 = (!arrayList.contains(str) || (clsPutIfAbsent = highlanderMap.putIfAbsent(str, clsDefineClass)) == null) ? clsDefineClass : clsPutIfAbsent;
                if (z2) {
                    this.resolveClass(cls2);
                }
                return cls2;
            } catch (Throwable th) {
                inputStreamOpenStream.close();
                throw th;
            }
        } catch (IOException e4) {
            throw new ClassNotFoundException("I/O exception reading class ".concat(str), e4);
        }
    }

    public final boolean partOfShadow(String str, String str2) {
        if (!str2.startsWith("java/") && !str2.startsWith("sun/")) {
            if (str != null) {
                int length = str.length();
                int length2 = str2.length();
                int i2 = this.SELF_BASE_LENGTH;
                if (length == length2 + i2 && this.SELF_BASE.regionMatches(0, str, 0, i2)) {
                    return true;
                }
            }
            if (isPartOfShadowSuffix(str, str2, this.sclSuffix)) {
                return true;
            }
        }
        return false;
    }
}
