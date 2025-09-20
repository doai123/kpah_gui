package defpackage;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import javax.microedition.lcdui.Image;

/* loaded from: KPAH_225.jar:vp.class */
public final class vp {
    public int a;
    public int b;
    public int c;
    public int d;
    public Image e;
    public short f;
    long g;

    public final void a(byte[] bArr, int i) {
        try {
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(bArr));
            byte[] bArr2 = new byte[dataInputStream.readShort()];
            dataInputStream.read(bArr2, 0, bArr2.length);
            this.e = Image.createImage(bArr2, 0, bArr2.length);
            byte[] bArr3 = new byte[dataInputStream.readShort()];
            dataInputStream.read(bArr3, 0, bArr3.length);
            DataInputStream dataInputStream2 = new DataInputStream(new ByteArrayInputStream(bArr3));
            this.a = dataInputStream2.readByte();
            this.b = dataInputStream2.readByte();
            dataInputStream2.readUnsignedByte();
            dataInputStream2.readUnsignedByte();
            dataInputStream2.readUnsignedByte();
            dataInputStream2.readUnsignedByte();
            this.c = this.e.getWidth();
            this.d = this.e.getHeight();
            dataInputStream.close();
            dataInputStream2.close();
        } catch (Exception e) {
            System.out.println(new StringBuffer("LOI LOAD CAY TRONG TREEINFO ").append(i).toString());
            this.e = null;
            e.printStackTrace();
        }
    }
}
