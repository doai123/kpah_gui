package defpackage;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Hashtable;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.rms.RecordStore;

/* loaded from: KPAH_225.jar:ko.class */
public final class ko {
    private static ko d;
    public static aab a;
    private boolean e = false;
    private static Image g;
    public static Vector b = new Vector();
    public static Hashtable c = new Hashtable();
    private static byte f = 0;

    static {
        Image imageCreateImage = null;
        try {
            if (g == null) {
                imageCreateImage = Image.createImage("/waiting.png");
                g = imageCreateImage;
            }
        } catch (Exception e) {
            imageCreateImage.printStackTrace();
        }
    }

    public static ko a() {
        if (d != null) {
            return d;
        }
        ko koVar = new ko();
        d = koVar;
        return koVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v22, types: [java.io.DataInputStream] */
    /* JADX WARN: Type inference failed for: r0v30, types: [byte[], byte[][]] */
    /* JADX WARN: Type inference failed for: r0v46 */
    /* JADX WARN: Type inference failed for: r0v47, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v55, types: [java.io.DataInputStream] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.io.DataInputStream] */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r1v13, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r9v2, types: [int] */
    public final void b() throws IOException {
        if (this.e) {
            return;
        }
        try {
            RecordStore.deleteRecordStore("nqshImgPotion");
        } catch (Exception e) {
        }
        byte[] bArrA = aai.a("nqshImgPotionNew");
        byte b2 = 0;
        if (bArrA == null) {
            b2 = 0;
        } else {
            Object dataInputStream = new DataInputStream(new ByteArrayInputStream(bArrA));
            Object r0 = 0;
            try {
                dataInputStream.read(new byte[dataInputStream.readShort()]);
                byte b3 = dataInputStream.readByte();
                for (byte b4 = 0; b4 < b3; b4++) {
                    byte[] bArr = new byte[dataInputStream.readShort()];
                    dataInputStream.read(bArr);
                    int i = dataInputStream.readByte();
                    Object r02 = new byte[i];
                    for (int i2 = 0; i2 < i; i2++) {
                        r02[i2] = new byte[dataInputStream.readShort()];
                        dataInputStream.read(r02[i2]);
                    }
                    a(bArr, (byte[][]) r02);
                }
                b2 = dataInputStream.readByte();
                r0 = dataInputStream;
                r0.close();
            } catch (IOException e2) {
                r0.printStackTrace();
            }
        }
        go.a().b((byte) 2, (int) b2);
        byte[] bArrA2 = aai.a("gemItem");
        byte b5 = 0;
        if (bArrA2 == null) {
            b5 = 0;
        } else {
            DataInputStream dataInputStream2 = new DataInputStream(new ByteArrayInputStream(bArrA2));
            Object r03 = 0;
            try {
                b5 = dataInputStream2.readByte();
                dataInputStream2.read(new byte[dataInputStream2.readShort()]);
                r03 = dataInputStream2;
                r03.close();
            } catch (IOException e3) {
                r03.printStackTrace();
            }
        }
        go.a().b((byte) 3, (int) b5);
        this.e = true;
    }

    private static void a(byte[] bArr, byte[][] bArr2) {
        for (byte[] bArr3 : bArr2) {
            b.addElement(yi.a(bArr3, bArr));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.io.DataOutputStream, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.io.DataOutputStream] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Throwable] */
    public static void a(byte b2, byte[] bArr, byte[][] bArr2, byte[][][] bArr3) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        Object dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        try {
            dataOutputStream.writeShort(bArr.length);
            dataOutputStream.write(bArr);
            dataOutputStream.writeByte(bArr2.length);
            for (int i = 0; i < bArr2.length; i++) {
                dataOutputStream.writeShort(bArr2[i].length);
                dataOutputStream.write(bArr2[i]);
                dataOutputStream.writeByte(bArr3[i].length);
                for (int i2 = 0; i2 < bArr3[i].length; i2++) {
                    dataOutputStream.writeShort(bArr3[i][i2].length);
                    dataOutputStream.write(bArr3[i][i2]);
                }
                a(bArr2[i], bArr3[i]);
            }
            dataOutputStream.writeByte(b2);
            aai.a("nqshImgPotionNew", byteArrayOutputStream.toByteArray());
            dataOutputStream = dataOutputStream;
            dataOutputStream.close();
        } catch (Exception e) {
            dataOutputStream.printStackTrace();
        }
    }

    public static void a(byte[] bArr) {
        a = new aab(Image.createImage(bArr, 0, bArr.length), 20, 20);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.io.DataOutputStream, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.io.DataOutputStream] */
    public static void a(byte b2, byte[] bArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        Object dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        try {
            dataOutputStream.writeByte(b2);
            dataOutputStream.writeShort(bArr.length);
            dataOutputStream.write(bArr);
            aai.a("gemItem", byteArrayOutputStream.toByteArray());
            dataOutputStream = dataOutputStream;
            dataOutputStream.close();
        } catch (Exception e) {
            dataOutputStream.printStackTrace();
        }
    }

    private static void c() {
        if (acv.l % 5 == 0) {
            f = (byte) ((f + 1) % (g.getHeight() / 18));
        }
    }

    public static void a(Graphics graphics, short s, int i, int i2) {
        dh dhVarA = a(s);
        if (dhVarA != null) {
            if (dhVarA.c) {
                graphics.drawRegion(g, 0, f * 18, 18, 18, 0, i, i2, 3);
                c();
                return;
            }
            int width = dhVarA.a.getWidth();
            int height = dhVarA.a.getHeight();
            int i3 = 1;
            if (height > 25) {
                height /= 3;
                i3 = 3;
            }
            if (acv.l % 5 == 0) {
                dhVarA.e = (byte) ((dhVarA.e + 1) % i3);
            }
            graphics.drawRegion(dhVarA.a, 0, dhVarA.e * height, width, height, 0, i, i2, 3);
        }
    }

    public static void a(Graphics graphics, short s, int i, int i2, int i3) {
        dh dhVarA = a(s);
        if (dhVarA != null) {
            if (dhVarA.c) {
                graphics.drawRegion(g, 0, f * 18, 18, 18, 0, i, i2, 3);
                c();
                return;
            }
            int width = dhVarA.a.getWidth();
            int height = dhVarA.a.getHeight();
            int i4 = 1;
            if (height > 25) {
                height /= 3;
                i4 = 3;
            }
            if (acv.l % 5 == 0) {
                dhVarA.e = (byte) ((dhVarA.e + 1) % i4);
            }
            graphics.drawRegion(dhVarA.a, 0, dhVarA.e * height, width, height, 0, i, i2, i3);
        }
    }

    public static void b(Graphics graphics, short s, int i, int i2) {
        dh dhVarA = a((short) 800);
        if (dhVarA != null) {
            if (!dhVarA.c) {
                graphics.drawImage(dhVarA.a, 98, 95, 3);
            } else {
                graphics.drawRegion(g, 0, f * 18, 18, 18, 0, 98, 95, 3);
                c();
            }
        }
    }

    public static void b(Graphics graphics, short s, int i, int i2, int i3) {
        dh dhVarA = a(s);
        if (dhVarA != null) {
            if (!dhVarA.c) {
                graphics.drawImage(dhVarA.a, i, i2, i3);
            } else {
                graphics.drawRegion(g, 0, f * 18, 18, 18, 0, i, i2, 3);
                c();
            }
        }
    }

    public static dh a(short s) {
        dh dhVar = (dh) c.get(new StringBuffer(String.valueOf((int) s)).toString());
        dh dhVar2 = dhVar;
        if (dhVar == null) {
            dh dhVar3 = new dh();
            dhVar2 = dhVar3;
            dhVar3.c = true;
            c.put(new StringBuffer().append((int) s).toString(), dhVar2);
            go.a().j(s);
            dhVar2.d = (int) (System.currentTimeMillis() / 1000);
        } else {
            if (dhVar2.a == null && (System.currentTimeMillis() / 1000) - dhVar2.d > 30) {
                go.a().j(s);
                dhVar2.d = (int) (System.currentTimeMillis() / 1000);
            }
            dhVar2.b = (int) (System.currentTimeMillis() / 1000);
        }
        return dhVar2;
    }
}
