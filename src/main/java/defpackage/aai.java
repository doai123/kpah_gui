package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import javax.microedition.rms.RecordStore;

/* loaded from: KPAH_225.jar:aai.class */
public final class aai {
    public static void a() {
        try {
            String[] strArrListRecordStores = RecordStore.listRecordStores();
            if (strArrListRecordStores != null) {
                for (String str : strArrListRecordStores) {
                    RecordStore.deleteRecordStore(str);
                }
            }
        } catch (Exception unused) {
        }
    }

    public static byte[] a(String str) {
        try {
            RecordStore recordStoreOpenRecordStore = RecordStore.openRecordStore(str, false);
            byte[] record = recordStoreOpenRecordStore.getRecord(1);
            recordStoreOpenRecordStore.closeRecordStore();
            return record;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void a(String str, String str2) {
        try {
            a(str, str2.getBytes("UTF-8"));
        } catch (Exception e) {
            str.printStackTrace();
        }
    }

    public static void a(String str, byte[] bArr) {
        RecordStore recordStoreOpenRecordStore = RecordStore.openRecordStore(str, true);
        if (recordStoreOpenRecordStore.getNumRecords() > 0) {
            recordStoreOpenRecordStore.setRecord(1, bArr, 0, bArr.length);
        } else {
            recordStoreOpenRecordStore.addRecord(bArr, 0, bArr.length);
        }
        recordStoreOpenRecordStore.closeRecordStore();
    }

    public static String b(String str) {
        byte[] bArrA = a(str);
        if (bArrA == null) {
            return null;
        }
        try {
            return new String(bArrA, "UTF-8");
        } catch (Exception unused) {
            return new String(bArrA);
        }
    }

    public static int c(String str) {
        byte[] bArrA = a(str);
        if (bArrA == null) {
            return -1;
        }
        return bArrA[0];
    }

    public static void a(String str, int i) {
        try {
            a(str, new byte[]{(byte) i});
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.io.DataOutputStream] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.io.DataOutputStream] */
    public static void b() throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        Object dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        try {
            dataOutputStream.writeUTF(acv.s.t.an);
            for (int i = 0; i < sc.a.length; i++) {
                for (int i2 = 0; i2 < sc.a[i].length; i2++) {
                    gd gdVar = sc.a[i][i2];
                    dataOutputStream.writeByte(gdVar.a);
                    if (gdVar.a == 2) {
                        dataOutputStream.writeByte(gdVar.c());
                    } else {
                        dataOutputStream.writeByte(gdVar.b());
                    }
                    dataOutputStream.writeBoolean(gdVar.b);
                    dataOutputStream.writeByte(abj.Y);
                }
            }
            a("nqshQuickSlot", byteArrayOutputStream.toByteArray());
            dataOutputStream = dataOutputStream;
            dataOutputStream.close();
        } catch (Exception e) {
            dataOutputStream.printStackTrace();
        }
    }
}
