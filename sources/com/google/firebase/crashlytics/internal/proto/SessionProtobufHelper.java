package com.google.firebase.crashlytics.internal.proto;

import android.app.ActivityManager;
import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.google.firebase.crashlytics.internal.stacktrace.TrimmedThrowableData;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class SessionProtobufHelper {
    private static final String SIGNAL_DEFAULT = "0";
    private static final ByteString SIGNAL_DEFAULT_BYTE_STRING = ByteString.copyFromUtf8(SIGNAL_DEFAULT);
    private static final ByteString UNITY_PLATFORM_BYTE_STRING = ByteString.copyFromUtf8(CrashlyticsReport.DEVELOPMENT_PLATFORM_UNITY);

    private SessionProtobufHelper() {
    }

    private static int getBinaryImageSize(ByteString byteString, ByteString byteString2) {
        int iComputeBytesSize = CodedOutputStream.computeBytesSize(3, byteString) + CodedOutputStream.computeUInt64Size(2, 0L) + CodedOutputStream.computeUInt64Size(1, 0L) + 0;
        return byteString2 != null ? iComputeBytesSize + CodedOutputStream.computeBytesSize(4, byteString2) : iComputeBytesSize;
    }

    private static int getEventAppCustomAttributeSize(String str, String str2) {
        int iComputeBytesSize = CodedOutputStream.computeBytesSize(1, ByteString.copyFromUtf8(str));
        if (str2 == null) {
            str2 = "";
        }
        return CodedOutputStream.computeBytesSize(2, ByteString.copyFromUtf8(str2)) + iComputeBytesSize;
    }

    private static int getEventAppExecutionExceptionSize(TrimmedThrowableData trimmedThrowableData, int i, int i2) {
        int i3 = 0;
        int iComputeBytesSize = CodedOutputStream.computeBytesSize(1, ByteString.copyFromUtf8(trimmedThrowableData.className)) + 0;
        String str = trimmedThrowableData.localizedMessage;
        if (str != null) {
            iComputeBytesSize += CodedOutputStream.computeBytesSize(3, ByteString.copyFromUtf8(str));
        }
        for (StackTraceElement stackTraceElement : trimmedThrowableData.stacktrace) {
            int frameSize = getFrameSize(stackTraceElement, true);
            iComputeBytesSize += CodedOutputStream.computeRawVarint32Size(frameSize) + CodedOutputStream.computeTagSize(4) + frameSize;
        }
        TrimmedThrowableData trimmedThrowableData2 = trimmedThrowableData.cause;
        if (trimmedThrowableData2 == null) {
            return iComputeBytesSize;
        }
        if (i < i2) {
            int eventAppExecutionExceptionSize = getEventAppExecutionExceptionSize(trimmedThrowableData2, i + 1, i2);
            return iComputeBytesSize + CodedOutputStream.computeRawVarint32Size(eventAppExecutionExceptionSize) + CodedOutputStream.computeTagSize(6) + eventAppExecutionExceptionSize;
        }
        while (trimmedThrowableData2 != null) {
            trimmedThrowableData2 = trimmedThrowableData2.cause;
            i3++;
        }
        return iComputeBytesSize + CodedOutputStream.computeUInt32Size(7, i3);
    }

    private static int getEventAppExecutionSignalSize() {
        ByteString byteString = SIGNAL_DEFAULT_BYTE_STRING;
        return CodedOutputStream.computeUInt64Size(3, 0L) + CodedOutputStream.computeBytesSize(2, byteString) + CodedOutputStream.computeBytesSize(1, byteString) + 0;
    }

    private static int getEventAppExecutionSize(TrimmedThrowableData trimmedThrowableData, Thread thread, StackTraceElement[] stackTraceElementArr, Thread[] threadArr, List<StackTraceElement[]> list, int i, ByteString byteString, ByteString byteString2) {
        int threadSize = getThreadSize(thread, stackTraceElementArr, 4, true);
        int iComputeRawVarint32Size = CodedOutputStream.computeRawVarint32Size(threadSize) + CodedOutputStream.computeTagSize(1) + threadSize + 0;
        int length = threadArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            int threadSize2 = getThreadSize(threadArr[i2], list.get(i2), 0, false);
            iComputeRawVarint32Size += CodedOutputStream.computeRawVarint32Size(threadSize2) + CodedOutputStream.computeTagSize(1) + threadSize2;
        }
        int eventAppExecutionExceptionSize = getEventAppExecutionExceptionSize(trimmedThrowableData, 1, i);
        int iComputeRawVarint32Size2 = CodedOutputStream.computeRawVarint32Size(eventAppExecutionExceptionSize) + CodedOutputStream.computeTagSize(2) + eventAppExecutionExceptionSize + iComputeRawVarint32Size;
        int eventAppExecutionSignalSize = getEventAppExecutionSignalSize();
        int iComputeRawVarint32Size3 = CodedOutputStream.computeRawVarint32Size(eventAppExecutionSignalSize) + CodedOutputStream.computeTagSize(3) + eventAppExecutionSignalSize + iComputeRawVarint32Size2;
        int binaryImageSize = getBinaryImageSize(byteString, byteString2);
        return CodedOutputStream.computeRawVarint32Size(binaryImageSize) + CodedOutputStream.computeTagSize(3) + binaryImageSize + iComputeRawVarint32Size3;
    }

    private static int getEventAppSize(TrimmedThrowableData trimmedThrowableData, Thread thread, StackTraceElement[] stackTraceElementArr, Thread[] threadArr, List<StackTraceElement[]> list, int i, ByteString byteString, ByteString byteString2, Map<String, String> map, ActivityManager.RunningAppProcessInfo runningAppProcessInfo, int i2) {
        int eventAppExecutionSize = getEventAppExecutionSize(trimmedThrowableData, thread, stackTraceElementArr, threadArr, list, i, byteString, byteString2);
        int iComputeRawVarint32Size = CodedOutputStream.computeRawVarint32Size(eventAppExecutionSize) + CodedOutputStream.computeTagSize(1) + eventAppExecutionSize + 0;
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                int eventAppCustomAttributeSize = getEventAppCustomAttributeSize(entry.getKey(), entry.getValue());
                iComputeRawVarint32Size += CodedOutputStream.computeRawVarint32Size(eventAppCustomAttributeSize) + CodedOutputStream.computeTagSize(2) + eventAppCustomAttributeSize;
            }
        }
        if (runningAppProcessInfo != null) {
            iComputeRawVarint32Size += CodedOutputStream.computeBoolSize(3, runningAppProcessInfo.importance != 100);
        }
        return CodedOutputStream.computeUInt32Size(4, i2) + iComputeRawVarint32Size;
    }

    private static int getEventDeviceSize(Float f, int i, boolean z, int i2, long j, long j2) {
        return CodedOutputStream.computeUInt64Size(6, j2) + CodedOutputStream.computeUInt64Size(5, j) + CodedOutputStream.computeUInt32Size(4, i2) + CodedOutputStream.computeBoolSize(3, z) + CodedOutputStream.computeSInt32Size(2, i) + (f != null ? 0 + CodedOutputStream.computeFloatSize(1, f.floatValue()) : 0);
    }

    private static int getEventLogSize(ByteString byteString) {
        return CodedOutputStream.computeBytesSize(1, byteString);
    }

    private static int getFrameSize(StackTraceElement stackTraceElement, boolean z) {
        int iComputeBytesSize = CodedOutputStream.computeBytesSize(2, ByteString.copyFromUtf8(stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName())) + (stackTraceElement.isNativeMethod() ? CodedOutputStream.computeUInt64Size(1, Math.max(stackTraceElement.getLineNumber(), 0)) : CodedOutputStream.computeUInt64Size(1, 0L)) + 0;
        if (stackTraceElement.getFileName() != null) {
            iComputeBytesSize += CodedOutputStream.computeBytesSize(3, ByteString.copyFromUtf8(stackTraceElement.getFileName()));
        }
        if (!stackTraceElement.isNativeMethod() && stackTraceElement.getLineNumber() > 0) {
            iComputeBytesSize += CodedOutputStream.computeUInt64Size(4, stackTraceElement.getLineNumber());
        }
        return CodedOutputStream.computeUInt32Size(5, z ? 2 : 0) + iComputeBytesSize;
    }

    private static int getSessionAppSize(ByteString byteString, ByteString byteString2, ByteString byteString3, ByteString byteString4, int i, ByteString byteString5) {
        int iComputeBytesSize = CodedOutputStream.computeBytesSize(6, byteString4) + CodedOutputStream.computeBytesSize(3, byteString3) + CodedOutputStream.computeBytesSize(2, byteString2) + CodedOutputStream.computeBytesSize(1, byteString) + 0;
        if (byteString5 != null) {
            iComputeBytesSize = CodedOutputStream.computeBytesSize(9, byteString5) + CodedOutputStream.computeBytesSize(8, UNITY_PLATFORM_BYTE_STRING) + iComputeBytesSize;
        }
        return CodedOutputStream.computeEnumSize(10, i) + iComputeBytesSize;
    }

    private static int getSessionDeviceSize(int i, ByteString byteString, int i2, long j, long j2, boolean z, int i3, ByteString byteString2, ByteString byteString3) {
        return CodedOutputStream.computeUInt32Size(12, i3) + CodedOutputStream.computeBoolSize(10, z) + CodedOutputStream.computeUInt64Size(7, j2) + CodedOutputStream.computeUInt64Size(6, j) + CodedOutputStream.computeUInt32Size(5, i2) + CodedOutputStream.computeEnumSize(3, i) + 0 + (byteString == null ? 0 : CodedOutputStream.computeBytesSize(4, byteString)) + (byteString2 == null ? 0 : CodedOutputStream.computeBytesSize(13, byteString2)) + (byteString3 != null ? CodedOutputStream.computeBytesSize(14, byteString3) : 0);
    }

    private static int getSessionEventSize(long j, String str, TrimmedThrowableData trimmedThrowableData, Thread thread, StackTraceElement[] stackTraceElementArr, Thread[] threadArr, List<StackTraceElement[]> list, int i, Map<String, String> map, ActivityManager.RunningAppProcessInfo runningAppProcessInfo, int i2, ByteString byteString, ByteString byteString2, Float f, int i3, boolean z, long j2, long j3, ByteString byteString3) {
        int iComputeBytesSize = CodedOutputStream.computeBytesSize(2, ByteString.copyFromUtf8(str)) + CodedOutputStream.computeUInt64Size(1, j) + 0;
        int eventAppSize = getEventAppSize(trimmedThrowableData, thread, stackTraceElementArr, threadArr, list, i, byteString, byteString2, map, runningAppProcessInfo, i2);
        int iComputeRawVarint32Size = CodedOutputStream.computeRawVarint32Size(eventAppSize) + CodedOutputStream.computeTagSize(3) + eventAppSize + iComputeBytesSize;
        int eventDeviceSize = getEventDeviceSize(f, i3, z, i2, j2, j3);
        int iComputeRawVarint32Size2 = CodedOutputStream.computeRawVarint32Size(eventDeviceSize) + CodedOutputStream.computeTagSize(5) + eventDeviceSize + iComputeRawVarint32Size;
        if (byteString3 == null) {
            return iComputeRawVarint32Size2;
        }
        int eventLogSize = getEventLogSize(byteString3);
        return iComputeRawVarint32Size2 + CodedOutputStream.computeRawVarint32Size(eventLogSize) + CodedOutputStream.computeTagSize(6) + eventLogSize;
    }

    private static int getSessionOSSize(ByteString byteString, ByteString byteString2, boolean z) {
        return CodedOutputStream.computeBoolSize(4, z) + CodedOutputStream.computeBytesSize(3, byteString2) + CodedOutputStream.computeBytesSize(2, byteString) + CodedOutputStream.computeEnumSize(1, 3) + 0;
    }

    private static int getThreadSize(Thread thread, StackTraceElement[] stackTraceElementArr, int i, boolean z) {
        int iComputeUInt32Size = CodedOutputStream.computeUInt32Size(2, i) + CodedOutputStream.computeBytesSize(1, ByteString.copyFromUtf8(thread.getName()));
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            int frameSize = getFrameSize(stackTraceElement, z);
            iComputeUInt32Size += CodedOutputStream.computeRawVarint32Size(frameSize) + CodedOutputStream.computeTagSize(3) + frameSize;
        }
        return iComputeUInt32Size;
    }

    private static ByteString stringToByteString(String str) {
        if (str == null) {
            return null;
        }
        return ByteString.copyFromUtf8(str);
    }

    public static void writeBeginSession(CodedOutputStream codedOutputStream, String str, String str2, long j) {
        codedOutputStream.writeBytes(1, ByteString.copyFromUtf8(str2));
        codedOutputStream.writeBytes(2, ByteString.copyFromUtf8(str));
        codedOutputStream.writeUInt64(3, j);
    }

    private static void writeFrame(CodedOutputStream codedOutputStream, int i, StackTraceElement stackTraceElement, boolean z) throws IOException {
        codedOutputStream.writeTag(i, 2);
        codedOutputStream.writeRawVarint32(getFrameSize(stackTraceElement, z));
        if (stackTraceElement.isNativeMethod()) {
            codedOutputStream.writeUInt64(1, Math.max(stackTraceElement.getLineNumber(), 0));
        } else {
            codedOutputStream.writeUInt64(1, 0L);
        }
        codedOutputStream.writeBytes(2, ByteString.copyFromUtf8(stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName()));
        if (stackTraceElement.getFileName() != null) {
            codedOutputStream.writeBytes(3, ByteString.copyFromUtf8(stackTraceElement.getFileName()));
        }
        if (!stackTraceElement.isNativeMethod() && stackTraceElement.getLineNumber() > 0) {
            codedOutputStream.writeUInt64(4, stackTraceElement.getLineNumber());
        }
        codedOutputStream.writeUInt32(5, z ? 4 : 0);
    }

    public static void writeSessionApp(CodedOutputStream codedOutputStream, String str, String str2, String str3, String str4, int i, String str5) {
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8(str);
        ByteString byteStringCopyFromUtf82 = ByteString.copyFromUtf8(str2);
        ByteString byteStringCopyFromUtf83 = ByteString.copyFromUtf8(str3);
        ByteString byteStringCopyFromUtf84 = ByteString.copyFromUtf8(str4);
        ByteString byteStringCopyFromUtf85 = str5 != null ? ByteString.copyFromUtf8(str5) : null;
        codedOutputStream.writeTag(7, 2);
        codedOutputStream.writeRawVarint32(getSessionAppSize(byteStringCopyFromUtf8, byteStringCopyFromUtf82, byteStringCopyFromUtf83, byteStringCopyFromUtf84, i, byteStringCopyFromUtf85));
        codedOutputStream.writeBytes(1, byteStringCopyFromUtf8);
        codedOutputStream.writeBytes(2, byteStringCopyFromUtf82);
        codedOutputStream.writeBytes(3, byteStringCopyFromUtf83);
        codedOutputStream.writeBytes(6, byteStringCopyFromUtf84);
        if (byteStringCopyFromUtf85 != null) {
            codedOutputStream.writeBytes(8, UNITY_PLATFORM_BYTE_STRING);
            codedOutputStream.writeBytes(9, byteStringCopyFromUtf85);
        }
        codedOutputStream.writeEnum(10, i);
    }

    public static void writeSessionAppClsId(CodedOutputStream codedOutputStream, String str) {
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8(str);
        codedOutputStream.writeTag(7, 2);
        int iComputeBytesSize = CodedOutputStream.computeBytesSize(2, byteStringCopyFromUtf8);
        codedOutputStream.writeRawVarint32(CodedOutputStream.computeRawVarint32Size(iComputeBytesSize) + CodedOutputStream.computeTagSize(5) + iComputeBytesSize);
        codedOutputStream.writeTag(5, 2);
        codedOutputStream.writeRawVarint32(iComputeBytesSize);
        codedOutputStream.writeBytes(2, byteStringCopyFromUtf8);
    }

    public static void writeSessionDevice(CodedOutputStream codedOutputStream, int i, String str, int i2, long j, long j2, boolean z, int i3, String str2, String str3) {
        ByteString byteStringStringToByteString = stringToByteString(str);
        ByteString byteStringStringToByteString2 = stringToByteString(str3);
        ByteString byteStringStringToByteString3 = stringToByteString(str2);
        codedOutputStream.writeTag(9, 2);
        codedOutputStream.writeRawVarint32(getSessionDeviceSize(i, byteStringStringToByteString, i2, j, j2, z, i3, byteStringStringToByteString3, byteStringStringToByteString2));
        codedOutputStream.writeEnum(3, i);
        codedOutputStream.writeBytes(4, byteStringStringToByteString);
        codedOutputStream.writeUInt32(5, i2);
        codedOutputStream.writeUInt64(6, j);
        codedOutputStream.writeUInt64(7, j2);
        codedOutputStream.writeBool(10, z);
        codedOutputStream.writeUInt32(12, i3);
        if (byteStringStringToByteString3 != null) {
            codedOutputStream.writeBytes(13, byteStringStringToByteString3);
        }
        if (byteStringStringToByteString2 != null) {
            codedOutputStream.writeBytes(14, byteStringStringToByteString2);
        }
    }

    public static void writeSessionEvent(CodedOutputStream codedOutputStream, long j, String str, TrimmedThrowableData trimmedThrowableData, Thread thread, StackTraceElement[] stackTraceElementArr, Thread[] threadArr, List<StackTraceElement[]> list, int i, Map<String, String> map, byte[] bArr, ActivityManager.RunningAppProcessInfo runningAppProcessInfo, int i2, String str2, String str3, Float f, int i3, boolean z, long j2, long j3) {
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8(str2);
        ByteString byteStringCopyFrom = null;
        ByteString byteStringCopyFromUtf82 = str3 == null ? null : ByteString.copyFromUtf8(str3.replace("-", ""));
        if (bArr != null) {
            byteStringCopyFrom = ByteString.copyFrom(bArr);
        } else {
            Logger.getLogger().d("No log data to include with this event.");
        }
        ByteString byteString = byteStringCopyFrom;
        codedOutputStream.writeTag(10, 2);
        codedOutputStream.writeRawVarint32(getSessionEventSize(j, str, trimmedThrowableData, thread, stackTraceElementArr, threadArr, list, i, map, runningAppProcessInfo, i2, byteStringCopyFromUtf8, byteStringCopyFromUtf82, f, i3, z, j2, j3, byteString));
        codedOutputStream.writeUInt64(1, j);
        codedOutputStream.writeBytes(2, ByteString.copyFromUtf8(str));
        writeSessionEventApp(codedOutputStream, trimmedThrowableData, thread, stackTraceElementArr, threadArr, list, i, byteStringCopyFromUtf8, byteStringCopyFromUtf82, map, runningAppProcessInfo, i2);
        writeSessionEventDevice(codedOutputStream, f, i3, z, i2, j2, j3);
        writeSessionEventLog(codedOutputStream, byteString);
    }

    private static void writeSessionEventApp(CodedOutputStream codedOutputStream, TrimmedThrowableData trimmedThrowableData, Thread thread, StackTraceElement[] stackTraceElementArr, Thread[] threadArr, List<StackTraceElement[]> list, int i, ByteString byteString, ByteString byteString2, Map<String, String> map, ActivityManager.RunningAppProcessInfo runningAppProcessInfo, int i2) throws IOException {
        codedOutputStream.writeTag(3, 2);
        codedOutputStream.writeRawVarint32(getEventAppSize(trimmedThrowableData, thread, stackTraceElementArr, threadArr, list, i, byteString, byteString2, map, runningAppProcessInfo, i2));
        writeSessionEventAppExecution(codedOutputStream, trimmedThrowableData, thread, stackTraceElementArr, threadArr, list, i, byteString, byteString2);
        if (map != null && !map.isEmpty()) {
            writeSessionEventAppCustomAttributes(codedOutputStream, map);
        }
        if (runningAppProcessInfo != null) {
            codedOutputStream.writeBool(3, runningAppProcessInfo.importance != 100);
        }
        codedOutputStream.writeUInt32(4, i2);
    }

    private static void writeSessionEventAppCustomAttributes(CodedOutputStream codedOutputStream, Map<String, String> map) throws IOException {
        for (Map.Entry<String, String> entry : map.entrySet()) {
            codedOutputStream.writeTag(2, 2);
            codedOutputStream.writeRawVarint32(getEventAppCustomAttributeSize(entry.getKey(), entry.getValue()));
            codedOutputStream.writeBytes(1, ByteString.copyFromUtf8(entry.getKey()));
            String value = entry.getValue();
            if (value == null) {
                value = "";
            }
            codedOutputStream.writeBytes(2, ByteString.copyFromUtf8(value));
        }
    }

    private static void writeSessionEventAppExecution(CodedOutputStream codedOutputStream, TrimmedThrowableData trimmedThrowableData, Thread thread, StackTraceElement[] stackTraceElementArr, Thread[] threadArr, List<StackTraceElement[]> list, int i, ByteString byteString, ByteString byteString2) throws IOException {
        codedOutputStream.writeTag(1, 2);
        codedOutputStream.writeRawVarint32(getEventAppExecutionSize(trimmedThrowableData, thread, stackTraceElementArr, threadArr, list, i, byteString, byteString2));
        writeThread(codedOutputStream, thread, stackTraceElementArr, 4, true);
        int length = threadArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            writeThread(codedOutputStream, threadArr[i2], list.get(i2), 0, false);
        }
        writeSessionEventAppExecutionException(codedOutputStream, trimmedThrowableData, 1, i, 2);
        codedOutputStream.writeTag(3, 2);
        codedOutputStream.writeRawVarint32(getEventAppExecutionSignalSize());
        ByteString byteString3 = SIGNAL_DEFAULT_BYTE_STRING;
        codedOutputStream.writeBytes(1, byteString3);
        codedOutputStream.writeBytes(2, byteString3);
        codedOutputStream.writeUInt64(3, 0L);
        codedOutputStream.writeTag(4, 2);
        codedOutputStream.writeRawVarint32(getBinaryImageSize(byteString, byteString2));
        codedOutputStream.writeUInt64(1, 0L);
        codedOutputStream.writeUInt64(2, 0L);
        codedOutputStream.writeBytes(3, byteString);
        if (byteString2 != null) {
            codedOutputStream.writeBytes(4, byteString2);
        }
    }

    private static void writeSessionEventAppExecutionException(CodedOutputStream codedOutputStream, TrimmedThrowableData trimmedThrowableData, int i, int i2, int i3) throws IOException {
        codedOutputStream.writeTag(i3, 2);
        codedOutputStream.writeRawVarint32(getEventAppExecutionExceptionSize(trimmedThrowableData, 1, i2));
        codedOutputStream.writeBytes(1, ByteString.copyFromUtf8(trimmedThrowableData.className));
        String str = trimmedThrowableData.localizedMessage;
        if (str != null) {
            codedOutputStream.writeBytes(3, ByteString.copyFromUtf8(str));
        }
        int i4 = 0;
        for (StackTraceElement stackTraceElement : trimmedThrowableData.stacktrace) {
            writeFrame(codedOutputStream, 4, stackTraceElement, true);
        }
        TrimmedThrowableData trimmedThrowableData2 = trimmedThrowableData.cause;
        if (trimmedThrowableData2 != null) {
            if (i < i2) {
                writeSessionEventAppExecutionException(codedOutputStream, trimmedThrowableData2, i + 1, i2, 6);
                return;
            }
            while (trimmedThrowableData2 != null) {
                trimmedThrowableData2 = trimmedThrowableData2.cause;
                i4++;
            }
            codedOutputStream.writeUInt32(7, i4);
        }
    }

    private static void writeSessionEventDevice(CodedOutputStream codedOutputStream, Float f, int i, boolean z, int i2, long j, long j2) throws IOException {
        codedOutputStream.writeTag(5, 2);
        codedOutputStream.writeRawVarint32(getEventDeviceSize(f, i, z, i2, j, j2));
        if (f != null) {
            codedOutputStream.writeFloat(1, f.floatValue());
        }
        codedOutputStream.writeSInt32(2, i);
        codedOutputStream.writeBool(3, z);
        codedOutputStream.writeUInt32(4, i2);
        codedOutputStream.writeUInt64(5, j);
        codedOutputStream.writeUInt64(6, j2);
    }

    private static void writeSessionEventLog(CodedOutputStream codedOutputStream, ByteString byteString) throws IOException {
        if (byteString != null) {
            codedOutputStream.writeTag(6, 2);
            codedOutputStream.writeRawVarint32(getEventLogSize(byteString));
            codedOutputStream.writeBytes(1, byteString);
        }
    }

    public static void writeSessionOS(CodedOutputStream codedOutputStream, String str, String str2, boolean z) {
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8(str);
        ByteString byteStringCopyFromUtf82 = ByteString.copyFromUtf8(str2);
        codedOutputStream.writeTag(8, 2);
        codedOutputStream.writeRawVarint32(getSessionOSSize(byteStringCopyFromUtf8, byteStringCopyFromUtf82, z));
        codedOutputStream.writeEnum(1, 3);
        codedOutputStream.writeBytes(2, byteStringCopyFromUtf8);
        codedOutputStream.writeBytes(3, byteStringCopyFromUtf82);
        codedOutputStream.writeBool(4, z);
    }

    public static void writeSessionUser(CodedOutputStream codedOutputStream, String str, String str2, String str3) {
        if (str == null) {
            str = "";
        }
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8(str);
        ByteString byteStringStringToByteString = stringToByteString(str2);
        ByteString byteStringStringToByteString2 = stringToByteString(str3);
        int iComputeBytesSize = CodedOutputStream.computeBytesSize(1, byteStringCopyFromUtf8) + 0;
        if (str2 != null) {
            iComputeBytesSize += CodedOutputStream.computeBytesSize(2, byteStringStringToByteString);
        }
        if (str3 != null) {
            iComputeBytesSize += CodedOutputStream.computeBytesSize(3, byteStringStringToByteString2);
        }
        codedOutputStream.writeTag(6, 2);
        codedOutputStream.writeRawVarint32(iComputeBytesSize);
        codedOutputStream.writeBytes(1, byteStringCopyFromUtf8);
        if (str2 != null) {
            codedOutputStream.writeBytes(2, byteStringStringToByteString);
        }
        if (str3 != null) {
            codedOutputStream.writeBytes(3, byteStringStringToByteString2);
        }
    }

    private static void writeThread(CodedOutputStream codedOutputStream, Thread thread, StackTraceElement[] stackTraceElementArr, int i, boolean z) throws IOException {
        codedOutputStream.writeTag(1, 2);
        codedOutputStream.writeRawVarint32(getThreadSize(thread, stackTraceElementArr, i, z));
        codedOutputStream.writeBytes(1, ByteString.copyFromUtf8(thread.getName()));
        codedOutputStream.writeUInt32(2, i);
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            writeFrame(codedOutputStream, 3, stackTraceElement, z);
        }
    }
}
