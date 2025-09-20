package defpackage;

import game.GameMidlet;
import java.io.IOException;
import java.util.Vector;
import javax.microedition.lcdui.Image;

/* loaded from: KPAH_225.jar:bi.class */
public final class bi extends kr {
    private static bi a;

    public static bi a() {
        if (a == null) {
            a = new bi();
        }
        return a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v1147, types: [byte[], byte[][]] */
    /* JADX WARN: Type inference failed for: r0v1149, types: [byte[][], byte[][][]] */
    /* JADX WARN: Type inference failed for: r0v1158, types: [java.io.DataInputStream] */
    /* JADX WARN: Type inference failed for: r0v1170 */
    /* JADX WARN: Type inference failed for: r0v1172, types: [java.io.DataInputStream] */
    /* JADX WARN: Type inference failed for: r0v1272, types: [byte[], byte[][]] */
    /* JADX WARN: Type inference failed for: r0v1388, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r0v1389, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v1390 */
    /* JADX WARN: Type inference failed for: r0v1391 */
    /* JADX WARN: Type inference failed for: r0v1392 */
    /* JADX WARN: Type inference failed for: r0v1393 */
    /* JADX WARN: Type inference failed for: r0v1394 */
    /* JADX WARN: Type inference failed for: r0v1396, types: [byte[], byte[][]] */
    /* JADX WARN: Type inference failed for: r0v1398, types: [byte[], byte[][]] */
    /* JADX WARN: Type inference failed for: r0v1400 */
    /* JADX WARN: Type inference failed for: r0v1402 */
    /* JADX WARN: Type inference failed for: r0v1404 */
    /* JADX WARN: Type inference failed for: r0v1406, types: [byte[], byte[][]] */
    /* JADX WARN: Type inference failed for: r0v1411 */
    /* JADX WARN: Type inference failed for: r0v1416, types: [byte[], byte[][]] */
    /* JADX WARN: Type inference failed for: r0v1421 */
    /* JADX WARN: Type inference failed for: r0v1426, types: [byte[], byte[][]] */
    /* JADX WARN: Type inference failed for: r0v1431 */
    /* JADX WARN: Type inference failed for: r0v1438, types: [byte[], byte[][]] */
    /* JADX WARN: Type inference failed for: r0v1440, types: [byte[], byte[][]] */
    /* JADX WARN: Type inference failed for: r0v1445 */
    /* JADX WARN: Type inference failed for: r0v1457 */
    /* JADX WARN: Type inference failed for: r0v1470, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v1476 */
    /* JADX WARN: Type inference failed for: r0v1489, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v1494, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r0v1497, types: [byte[][]] */
    /* JADX WARN: Type inference failed for: r0v1500, types: [java.io.DataInputStream] */
    /* JADX WARN: Type inference failed for: r0v1565, types: [int, short] */
    /* JADX WARN: Type inference failed for: r0v1566, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v1585 */
    /* JADX WARN: Type inference failed for: r0v1608 */
    /* JADX WARN: Type inference failed for: r0v1609, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v1616, types: [abj] */
    /* JADX WARN: Type inference failed for: r0v1767 */
    /* JADX WARN: Type inference failed for: r0v1799, types: [abj] */
    /* JADX WARN: Type inference failed for: r0v2345 */
    /* JADX WARN: Type inference failed for: r0v2346, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v2374, types: [byte] */
    /* JADX WARN: Type inference failed for: r0v2740, types: [int, short] */
    /* JADX WARN: Type inference failed for: r0v30, types: [abj] */
    /* JADX WARN: Type inference failed for: r0v3097 */
    /* JADX WARN: Type inference failed for: r0v3098 */
    /* JADX WARN: Type inference failed for: r0v3099 */
    /* JADX WARN: Type inference failed for: r0v3100 */
    /* JADX WARN: Type inference failed for: r0v794, types: [short[][], short[][][]] */
    /* JADX WARN: Type inference failed for: r0v796, types: [java.lang.String[][], java.lang.String[][][]] */
    /* JADX WARN: Type inference failed for: r0v802, types: [short[], short[][]] */
    /* JADX WARN: Type inference failed for: r0v81 */
    /* JADX WARN: Type inference failed for: r0v832, types: [short[][][]] */
    /* JADX WARN: Type inference failed for: r0v833, types: [java.lang.String[][][]] */
    /* JADX WARN: Type inference failed for: r0v9, types: [byte] */
    /* JADX WARN: Type inference failed for: r100v5, types: [int] */
    /* JADX WARN: Type inference failed for: r102v3, types: [int] */
    /* JADX WARN: Type inference failed for: r133v3, types: [int] */
    /* JADX WARN: Type inference failed for: r148v3, types: [int] */
    /* JADX WARN: Type inference failed for: r153v3, types: [int] */
    /* JADX WARN: Type inference failed for: r157v12, types: [int] */
    /* JADX WARN: Type inference failed for: r157v18, types: [int] */
    /* JADX WARN: Type inference failed for: r15v58, types: [int] */
    /* JADX WARN: Type inference failed for: r17v36 */
    /* JADX WARN: Type inference failed for: r17v37, types: [int] */
    /* JADX WARN: Type inference failed for: r17v38, types: [int] */
    /* JADX WARN: Type inference failed for: r18v41, types: [int] */
    /* JADX WARN: Type inference failed for: r191v2, types: [int] */
    /* JADX WARN: Type inference failed for: r1v784, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r1v790 */
    /* JADX WARN: Type inference failed for: r1v791, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r1v967, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r204v3, types: [int] */
    /* JADX WARN: Type inference failed for: r77v11, types: [int] */
    /* JADX WARN: Type inference failed for: r79v3, types: [int] */
    /* JADX WARN: Type inference failed for: r79v7, types: [int] */
    /* JADX WARN: Type inference failed for: r82v9, types: [int] */
    /* JADX WARN: Type inference failed for: r83v6, types: [int] */
    /* JADX WARN: Type inference failed for: r83v7, types: [int] */
    /* JADX WARN: Type inference failed for: r99v6, types: [int] */
    /* JADX WARN: Type inference failed for: r99v9, types: [int] */
    public final void a(abs absVar) throws IOException, NumberFormatException {
        Object Put;
        int unsignedByte;
        int i;
        short unsignedByte2;
        int i2;
        int i3;
        short s;
        byte b;
        byte b2;
        short s2;
        byte b3;
        byte b4;
        short s3;
        byte b5;
        byte b6;
        short s4;
        byte b7;
        short s5;
        byte b8;
        short s6;
        short s7;
        short s8;
        short s9;
        short s10;
        byte b9;
        short s11;
        byte b10;
        byte b11;
        byte b12;
        short s12;
        byte b13;
        byte b14;
        short s13;
        byte b15;
        byte b16;
        byte b17;
        short s14;
        byte b18;
        short s15;
        byte b19;
        short s16;
        byte b20;
        short s17;
        short s18;
        short s19;
        short s20;
        short s21;
        try {
            Put = absVar.a;
            switch (Put) {
                case -76:
                    abj.q(absVar);
                    break;
                case -75:
                    acv.s.r(absVar);
                    break;
                case -74:
                    acv.s.C(absVar);
                    break;
                case -73:
                    abj.A(absVar);
                    break;
                case -71:
                    acv.s.B(absVar);
                    break;
                case -70:
                    acv.s.v(absVar);
                    break;
                case -69:
                    acv.s.w(absVar);
                    break;
                case -68:
                    acv.s.x(absVar);
                    break;
                case -67:
                    abj.u(absVar);
                    break;
                case -66:
                    abj.t(absVar);
                    break;
                case -65:
                    try {
                        acv.s.b(absVar.b().readShort(), absVar.b().readShort(), absVar.b().readByte());
                        break;
                    } catch (Exception e) {
                        return;
                    }
                case -64:
                    acv.s.s(absVar);
                    break;
                case -63:
                    aaa.e().a(absVar);
                    aaa.e().a();
                    break;
                case -62:
                    byte b21 = absVar.b().readByte();
                    if (b21 == 0) {
                        am.e().a();
                        am.e().a(absVar);
                        break;
                    } else if (b21 == 1) {
                        byte b22 = absVar.b().readByte();
                        String utf = absVar.b().readUTF();
                        int i4 = absVar.b().readByte();
                        String[] strArr = new String[i4];
                        for (byte b23 = 0; b23 < i4; b23 = (byte) (b23 + 1)) {
                            strArr[b23] = absVar.b().readUTF();
                        }
                        am.e().a(b22, utf, strArr);
                        break;
                    } else if (b21 == 2) {
                        acv.a("Bạn đã hết lượt chơi");
                        am.e().f();
                        acv.s.a();
                        break;
                    }
                    break;
                case -61:
                    byte b24 = absVar.b().readByte();
                    byte b25 = absVar.b().readByte();
                    byte b26 = absVar.b().readByte();
                    short s22 = absVar.b().readShort();
                    byte b27 = absVar.b().readByte();
                    byte b28 = 0;
                    try {
                        b28 = absVar.b().readByte();
                    } catch (Exception unused) {
                    }
                    acv.s.a((short) 1000, b24, b25, s22, b26, b27, b28);
                    break;
                case -60:
                    abj.a(absVar.b().readUTF());
                    break;
                case -59:
                    byte b29 = absVar.b().readByte();
                    for (byte b30 = 0; b30 < b29; b30 = (byte) (b30 + 1)) {
                        byte b31 = absVar.b().readByte();
                        byte b32 = absVar.b().readByte();
                        String utf2 = absVar.b().readUTF();
                        acv.s.a(b31, b32, absVar.b().readByte() << 4, absVar.b().readByte() << 4, utf2, utf2, absVar.b().readByte(), absVar.b().readInt(), absVar.b().readBoolean(), absVar.b().readByte(), absVar.b().readByte());
                    }
                    acv.s.aP = (short) a(acv.s.o, (byte) 0, 5000);
                    acv.s.aQ = (short) a(acv.s.o, (byte) 1, 5000);
                    acv.s.aR = (short) a(acv.s.o, (byte) 2, -1);
                    acv.s.aS = (short) a(acv.s.o, (byte) 3, -1);
                    break;
                case -57:
                    if (absVar.b().readByte() == 0) {
                        boolean z = absVar.b().readBoolean();
                        short s23 = absVar.b().readShort();
                        byte b33 = absVar.b().readByte();
                        if (acv.s.t.cH == s23) {
                            acv.s.t.bU = z;
                            if (z) {
                                acv.s.t.bV = new xe();
                                acv.s.t.bV.i = b33;
                                acv.s.t.bT = new dm(acv.s.t.cL, acv.s.t.cM - 5, (short) 1, (byte) 1, false);
                                acv.s.t.cj = (System.currentTimeMillis() / 1000) + 5;
                            } else if (acv.s.t.bV != null) {
                                acv.s.t.bV = null;
                            }
                        } else {
                            hw hwVar = (hw) acv.s.b(s23);
                            if (hwVar != null) {
                                hwVar.bU = z;
                                if (z) {
                                    hwVar.bV = new xe();
                                    hwVar.bV.i = b33;
                                    hwVar.bT = new dm(hwVar.cL, hwVar.cM - 5, (short) 1, (byte) 1, false);
                                    hwVar.cj = (System.currentTimeMillis() / 1000) + 5;
                                } else if (hwVar.bV != null) {
                                    hwVar.bV = null;
                                }
                            }
                        }
                        if (xe.d[b33] == null) {
                            acv.s.G.m(b33, s23);
                            break;
                        }
                    } else {
                        byte b34 = absVar.b().readByte();
                        int i5 = absVar.b().readShort();
                        byte[] bArr = new byte[i5];
                        absVar.b().read(bArr, 0, i5);
                        xe.f[b34] = absVar.b().readByte();
                        xe.d[b34] = yi.b(bArr);
                        xe.e[b34] = xe.d[b34].getWidth();
                        xe.a[b34] = new byte[4][absVar.b().readByte()];
                        for (int i6 = 0; i6 < xe.a[b34][0].length; i6++) {
                            xe.a[b34][0][i6] = absVar.b().readByte();
                            xe.a[b34][1][i6] = absVar.b().readByte();
                            xe.a[b34][2][i6] = absVar.b().readByte();
                            xe.a[b34][3][i6] = absVar.b().readByte();
                        }
                        xe.b[b34] = new byte[4][absVar.b().readByte()];
                        for (int i7 = 0; i7 < xe.b[b34][0].length; i7++) {
                            xe.b[b34][0][i7] = absVar.b().readByte();
                            xe.b[b34][1][i7] = absVar.b().readByte();
                            xe.b[b34][2][i7] = absVar.b().readByte();
                            xe.b[b34][3][i7] = absVar.b().readByte();
                        }
                        xe.c[b34] = new byte[4][absVar.b().readByte()];
                        for (int i8 = 0; i8 < xe.c[b34][0].length; i8++) {
                            xe.c[b34][0][i8] = absVar.b().readByte();
                            xe.c[b34][1][i8] = absVar.b().readByte();
                            xe.c[b34][2][i8] = absVar.b().readByte();
                            xe.c[b34][3][i8] = absVar.b().readByte();
                        }
                        xe.g[b34] = absVar.b().readByte();
                        xe.h[b34] = absVar.b().readByte();
                        break;
                    }
                    break;
                case -56:
                    int i9 = absVar.b().readByte();
                    f[] fVarArr = new f[i9];
                    for (int i10 = 0; i10 < i9; i10++) {
                        fVarArr[i10] = new f();
                        fVarArr[i10].a = absVar.b().readShort();
                        fVarArr[i10].d = absVar.b().readByte();
                        fVarArr[i10].c = absVar.b().readUTF();
                        fVarArr[i10].e = absVar.b().readByte();
                    }
                    int i11 = absVar.b().readByte();
                    f[] fVarArr2 = new f[i11];
                    for (int i12 = 0; i12 < i11; i12++) {
                        fVarArr2[i12] = new f();
                        fVarArr2[i12].a = absVar.b().readShort();
                        fVarArr2[i12].d = absVar.b().readByte();
                        fVarArr2[i12].c = absVar.b().readUTF();
                        fVarArr2[i12].e = absVar.b().readByte();
                    }
                    acv.s.a(fVarArr, fVarArr2);
                    break;
                case -55:
                    acv.s.o(absVar);
                    break;
                case -53:
                    abj.a(absVar, 6, absVar.b().readUTF().toUpperCase());
                    break;
                case -52:
                    String utf3 = absVar.b().readUTF();
                    short s24 = absVar.b().readShort();
                    byte b35 = absVar.b().readByte();
                    Vector vector = new Vector();
                    for (byte b36 = 0; b36 < b35; b36++) {
                        kq kqVar = new kq();
                        kqVar.a = absVar.b().readUTF();
                        kqVar.b = absVar.b().readShort();
                        kqVar.c = absVar.b().readByte();
                        vector.addElement(kqVar);
                    }
                    byte b37 = absVar.b().readByte();
                    byte b38 = 0;
                    try {
                        b38 = absVar.b().readByte();
                    } catch (Exception e2) {
                    }
                    acv.s.a(utf3, s24, vector, b37, b38);
                    break;
                case -51:
                    short s25 = absVar.b().readShort();
                    byte[] bArr2 = new byte[absVar.b().available()];
                    absVar.b().read(bArr2);
                    dh dhVar = (dh) ko.c.get(new StringBuffer().append((int) s25).toString());
                    dhVar.c = false;
                    dhVar.a = Image.createImage(bArr2, 0, bArr2.length);
                    break;
                case -50:
                    acv.s.a(absVar.b().readUTF(), absVar.b().readShort(), absVar.b().readShort(), absVar.b().readShort(), absVar.b().readShort(), absVar.b().readShort(), absVar.b().readShort(), absVar.b().readByte(), absVar.b().readByte());
                    break;
                case -49:
                    byte b39 = absVar.b().readByte();
                    byte b40 = absVar.b().readByte();
                    if (b39 == 0) {
                        if (abk.a(b40) == null) {
                            go.a().i((short) b40);
                        }
                        abk abkVar = new abk();
                        abkVar.a = b40;
                        abkVar.i = absVar.b().readByte();
                        byte b41 = absVar.b().readByte();
                        abkVar.g = b41;
                        abkVar.c = b41;
                        abkVar.b = absVar.b().readShort();
                        abkVar.j = absVar.b().readByte();
                        if (abkVar.j == 1) {
                            abkVar.d = absVar.b().readShort();
                        } else if (abkVar.j == 2) {
                            int i13 = absVar.b().readByte();
                            abkVar.k = new short[i13];
                            abkVar.l = new short[i13];
                            for (int i14 = 0; i14 < i13; i14++) {
                                abkVar.k[i14] = absVar.b().readShort();
                                abkVar.l[i14] = absVar.b().readShort();
                            }
                        }
                        if (abkVar.i == 0) {
                            abkVar.h = absVar.b().readShort();
                        } else {
                            abkVar.e = absVar.b().readShort();
                            abkVar.f = absVar.b().readShort();
                        }
                        abj.a(abkVar);
                        break;
                    } else {
                        abt abtVar = new abt();
                        abtVar.e = b40;
                        abtVar.a(absVar);
                        abk.m.addElement(abtVar);
                        break;
                    }
                case -48:
                    byte b42 = absVar.b().readByte();
                    if (b42 != -1) {
                        byte[] bArr3 = new byte[absVar.b().readShort()];
                        absVar.b().read(bArr3);
                        vp vpVarH = yi.h(b42);
                        if (vpVarH != null) {
                            vpVarH.a(bArr3, b42);
                            break;
                        }
                    } else {
                        byte b43 = absVar.b().readByte();
                        byte b44 = absVar.b().readByte();
                        byte[] bArr4 = new byte[absVar.b().available()];
                        for (int i15 = 0; i15 < bArr4.length; i15++) {
                            bArr4[i15] = absVar.b().readByte();
                        }
                        abj.a(bArr4, b43, b44);
                        break;
                    }
                    break;
                case -47:
                    short s26 = absVar.b().readShort();
                    absVar.b().readBoolean();
                    byte[] bArr5 = new byte[absVar.b().readShort()];
                    absVar.b().read(bArr5);
                    if (yi.T[s26] != null) {
                        yi.T[s26].a(bArr5);
                        break;
                    }
                    break;
                case -46:
                    if (absVar.b().readByte() == 0) {
                        absVar.b().readUTF();
                        absVar.b().readByte();
                        break;
                    } else {
                        absVar.b().readByte();
                        absVar.b().readByte();
                        absVar.b().read(new byte[absVar.b().available()]);
                        break;
                    }
                case -43:
                    int i16 = absVar.b().readByte();
                    if (i16 > 0) {
                        Image[] imageArr = new Image[i16];
                        for (int i17 = 0; i17 < i16; i17++) {
                            try {
                                byte[] bArr6 = new byte[absVar.b().readInt()];
                                absVar.b().read(bArr6, 0, bArr6.length);
                                imageArr[i17] = Image.createImage(bArr6, 0, bArr6.length);
                            } catch (Exception e3) {
                            }
                        }
                        byte b45 = absVar.b().readByte();
                        for (byte b46 = 0; b46 < b45; b46++) {
                            hn hnVar = new hn();
                            byte b47 = absVar.b().readByte();
                            byte b48 = absVar.b().readByte();
                            byte b49 = absVar.b().readByte();
                            hnVar.b = absVar.b().readByte();
                            hnVar.c = absVar.b().readByte();
                            hnVar.d = absVar.b().readByte();
                            hnVar.a((short) (b48 << 4), (short) (b49 << 4));
                            hnVar.a = imageArr[b47];
                            hnVar.cN = (short) (hnVar.a.getHeight() / hnVar.d);
                            acv.s.a(hnVar);
                        }
                        break;
                    }
                    break;
                case -42:
                    short s27 = absVar.b().readShort();
                    int iAvailable = (byte) (absVar.b().available() / 2);
                    byte[] bArr7 = new byte[iAvailable];
                    byte[] bArr8 = new byte[iAvailable];
                    int i18 = 0;
                    while (absVar.b().available() > 0) {
                        bArr7[i18] = absVar.b().readByte();
                        bArr8[i18] = absVar.b().readByte();
                        i18++;
                    }
                    acv.s.a(s27, bArr7, bArr8);
                    break;
                case -41:
                    acv.s.a(absVar.b().readShort(), absVar.b().readShort(), absVar.b().readByte());
                    break;
                case -39:
                    abj.a(absVar.b().readByte(), (int) absVar.b().readShort(), absVar.b().readInt());
                    break;
                case -38:
                    abj.y = absVar.b().readBoolean();
                    int i19 = absVar.b().readByte();
                    abj.ag = new int[i19];
                    abj.ak = new String[i19];
                    abj.ah = new int[i19];
                    abj.ai = new short[i19];
                    abj.al = new String[i19];
                    for (int i20 = 0; i20 < i19; i20++) {
                        abj.ag[i20] = absVar.b().readShort();
                        short s28 = absVar.b().readShort();
                        abj.ak[i20] = absVar.b().readUTF();
                        abj.ah[i20] = (int) (System.currentTimeMillis() / 1000);
                        hw hwVar2 = (hw) acv.s.b(s28);
                        abj.ai[i20] = s28;
                        if (hwVar2 != null) {
                            hwVar2.cn = null;
                        }
                        if (hwVar2 != null && abj.ag[i20] > 0) {
                            hwVar2.cn = new dm(hwVar2.cL, hwVar2.cM - 5, (short) 1, (byte) 1, false);
                        }
                        abj.al[i20] = absVar.b().readUTF().toLowerCase();
                    }
                    break;
                case -37:
                    byte b50 = absVar.b().readByte();
                    if (b50 == 0) {
                        String string = new StringBuffer("`").append(absVar.b().readUTF()).toString();
                        byte b51 = absVar.b().readByte();
                        if (b51 == 0) {
                            nu.J = absVar.b().readByte();
                            nu.P = absVar.b().readShort();
                            nu.O = absVar.b().readShort();
                            string = new StringBuffer(String.valueOf(string)).append("\nHoàn thành: ").append((int) nu.O).append("/").append((int) nu.P).append("Con").toString();
                        } else if (b51 == 1) {
                            abj.O = absVar.b().readByte();
                            nu.P = absVar.b().readShort();
                            nu.O = absVar.b().readShort();
                            string = new StringBuffer(String.valueOf(string)).append("\nĐã lấy: ").append((int) nu.O).append("/").append((int) nu.P).toString();
                        } else if (b51 == 2) {
                            kt ktVar = new kt();
                            abj.P = ktVar;
                            ktVar.f = absVar.b().readByte();
                            int i21 = 0;
                            while (true) {
                                if (i21 < acv.s.o.size()) {
                                    vh vhVar = (vh) acv.s.o.elementAt(i21);
                                    if ((vhVar instanceof gn) && ((gn) vhVar).a == abj.P.f) {
                                        abj.P.a = vhVar.cL;
                                        abj.P.b = vhVar.cM;
                                    } else {
                                        i21++;
                                    }
                                }
                            }
                        }
                        yi.b = absVar.b().readUTF();
                        nu.e().a(string);
                        break;
                    } else if (b50 == 1) {
                        acv.s.f(absVar.b().readUTF());
                        break;
                    } else if (b50 == 2) {
                        String utf4 = absVar.b().readUTF();
                        yi.b = absVar.b().readUTF();
                        zt.e().a("NHIỆM VỤ", utf4);
                        zt.e().a();
                        acv.g();
                        break;
                    }
                    break;
                case -36:
                    if (absVar.b().readByte() == 0) {
                        acv.s.m(absVar.b().readShort());
                        break;
                    } else {
                        abj.e(absVar.b().readUTF());
                        break;
                    }
                case -35:
                    abj.e(absVar.b().readUTF());
                    break;
                case -34:
                    short s29 = absVar.b().readShort();
                    byte b52 = 0;
                    try {
                        b52 = absVar.b().readByte();
                    } catch (Exception e4) {
                    }
                    acv.s.c(s29, b52);
                    break;
                case -33:
                    int i22 = absVar.b().readByte() << 4;
                    int i23 = absVar.b().readByte() << 4;
                    short s30 = absVar.b().readShort();
                    acv.s.B = new kt(i22, i23);
                    acv.s.B.f = s30;
                    if (acv.s.B.f == acv.s.aL) {
                        abm.a.addElement(new dm(i22, i23, s30, (byte) 0, true));
                        abm.b.addElement(new dm(i22, i23, s30, (byte) 1, true));
                        break;
                    }
                    break;
                case -32:
                    short s31 = absVar.b().readShort();
                    byte b53 = absVar.b().readByte();
                    String utf5 = absVar.b().readUTF();
                    acv.a(utf5, new ei(this, s31, b53, utf5), new hz(this, s31, b53, utf5));
                    break;
                case -31:
                    acv.s.a(absVar.b().readShort(), absVar.b().readByte(), absVar.b().readUTF(), absVar.b().readByte());
                    break;
                case -30:
                    short s32 = absVar.b().readShort();
                    byte b54 = absVar.b().readByte();
                    int i24 = absVar.b().readByte();
                    String[] strArr2 = new String[i24];
                    for (int i25 = 0; i25 < i24; i25++) {
                        strArr2[i25] = absVar.b().readUTF();
                    }
                    acv.s.a(s32, b54, strArr2);
                    break;
                case -28:
                    byte[] bArr9 = new byte[absVar.b().readShort()];
                    absVar.b().read(bArr9);
                    acv.s.c(bArr9);
                    break;
                case -27:
                    byte b55 = absVar.b().readByte();
                    byte b56 = absVar.b().readByte();
                    if (b56 != -1) {
                        int i26 = absVar.b().readShort();
                        byte[] bArr10 = new byte[i26];
                        for (int i27 = 0; i27 < i26; i27++) {
                            bArr10[i27] = absVar.b().readByte();
                        }
                        int i28 = absVar.b().readShort();
                        byte[] bArr11 = new byte[i28];
                        for (int i29 = 0; i29 < i28; i29++) {
                            bArr11[i29] = absVar.b().readByte();
                        }
                        Image imageA = yi.a(bArr10, bArr11);
                        byte b57 = absVar.b().readByte();
                        byte b58 = absVar.b().readByte();
                        if (b55 == 0) {
                            g.e().f.aY = imageA;
                            g.e().f.ba = b57;
                            g.e().f.bb = b58;
                        } else if (b55 == 1) {
                            acv.s.t.bp = b56;
                            acv.s.t.aY = imageA;
                            acv.s.t.ba = b57;
                            acv.s.t.bb = b58;
                        } else if (b55 == 2) {
                            if (nu.f() == 1) {
                                nu.R.aY = imageA;
                                nu.R.ba = b57;
                                nu.R.bb = b58;
                            } else {
                                nu.e().am = imageA;
                            }
                        }
                    }
                    acv.g();
                    break;
                case -24:
                    byte b59 = absVar.b().readByte();
                    String utf6 = absVar.b().readUTF();
                    if (b59 == 0) {
                        bs.e().a(utf6);
                    } else if (b59 == 1) {
                    }
                    break;
                case -26:
                    acv.s.g(absVar.b().readUTF());
                    break;
                case -22:
                    hw hwVar3 = new hw();
                    if (absVar.b().readByte() == 0) {
                        hwVar3.an = absVar.b().readUTF();
                        hwVar3.aK = absVar.b().readByte();
                        hwVar3.D = (short) 0;
                        hwVar3.N = absVar.b().readByte();
                        hwVar3.ay = (short) 0;
                        byte b60 = absVar.b().readByte();
                        Vector vector2 = new Vector();
                        for (byte b61 = 0; b61 < b60; b61++) {
                            ql qlVar = new ql();
                            byte b62 = absVar.b().readByte();
                            qlVar.m = b62;
                            qlVar.D = b62;
                            hwVar3.aP = b62;
                            qlVar.r = absVar.b().readShort();
                            qlVar.y = absVar.b().readByte();
                            qlVar.s = absVar.b().readByte();
                            qlVar.i = absVar.b().readShort();
                            qlVar.K = absVar.b().readByte();
                            qlVar.E = new short[5];
                            for (int i30 = 0; i30 < 5; i30++) {
                                qlVar.E[i30] = absVar.b().readShort();
                            }
                            qlVar.n = absVar.b().readByte();
                            qlVar.o = absVar.b().readByte();
                            qlVar.p = absVar.b().readByte();
                            qlVar.q = absVar.b().readByte();
                            qlVar.C = absVar.b().readByte();
                            qlVar.d = absVar.b().readUTF();
                            for (int i31 = 0; i31 < qlVar.a.length; i31++) {
                                qlVar.a[i31] = absVar.b().readByte();
                            }
                            for (int i32 = 0; i32 < qlVar.c.length; i32++) {
                                qlVar.c[i32] = absVar.b().readByte();
                            }
                            for (int i33 = 0; i33 < qlVar.b.length; i33++) {
                                qlVar.b[i33] = absVar.b().readByte();
                            }
                            vector2.addElement(qlVar);
                            yc ycVarB = yi.b((int) qlVar.r);
                            if (ycVarB.c >= 3 && ycVarB.c < 8) {
                                go.a().a(2, (int) ycVarB.c, (int) ycVarB.d, yi.b((int) qlVar.r).o);
                                acv.h();
                            }
                        }
                        hwVar3.cI = absVar.b().readShort();
                        hwVar3.aQ = absVar.b().readByte();
                        for (int i34 = 0; i34 < hwVar3.bX.length; i34++) {
                            hwVar3.bX[i34] = absVar.b().readShort();
                        }
                        hwVar3.al = absVar.b().readByte();
                        if (hwVar3.al != -1) {
                            hwVar3.ao = absVar.b().readUTF();
                        }
                        hwVar3.a(vector2);
                        if (acv.s.u != null) {
                            hwVar3.cH = acv.s.u.cH;
                        }
                        abj.b(hwVar3);
                        break;
                    } else {
                        Vector vector3 = new Vector();
                        byte b63 = absVar.b().readByte();
                        if (b63 > -1) {
                            for (byte b64 = 0; b64 < b63; b64++) {
                                ql qlVar2 = new ql();
                                byte b65 = absVar.b().readByte();
                                qlVar2.D = b65;
                                qlVar2.m = b65;
                                qlVar2.i = absVar.b().readShort();
                                qlVar2.r = absVar.b().readShort();
                                qlVar2.s = absVar.b().readByte();
                                qlVar2.y = absVar.b().readByte();
                                qlVar2.v = absVar.b().readShort();
                                qlVar2.u = absVar.b().readShort();
                                qlVar2.K = absVar.b().readByte();
                                qlVar2.E = new short[5];
                                for (int i35 = 0; i35 < 5; i35++) {
                                    qlVar2.E[i35] = absVar.b().readShort();
                                }
                                qlVar2.n = absVar.b().readByte();
                                qlVar2.o = absVar.b().readByte();
                                qlVar2.p = absVar.b().readByte();
                                qlVar2.q = absVar.b().readByte();
                                qlVar2.C = absVar.b().readByte();
                                qlVar2.d = absVar.b().readUTF();
                                for (int i36 = 0; i36 < qlVar2.a.length; i36++) {
                                    qlVar2.a[i36] = absVar.b().readByte();
                                }
                                for (int i37 = 0; i37 < qlVar2.c.length; i37++) {
                                    qlVar2.c[i37] = absVar.b().readByte();
                                }
                                for (int i38 = 0; i38 < qlVar2.b.length; i38++) {
                                    qlVar2.b[i38] = absVar.b().readByte();
                                }
                                vector3.addElement(qlVar2);
                            }
                            Image imageB = null;
                            byte b66 = absVar.b().readByte();
                            int width = 0;
                            int height = 0;
                            byte b67 = 0;
                            byte[] bArr12 = new byte[absVar.b().available()];
                            while (absVar.b().available() > 0) {
                                absVar.b().read(bArr12, 0, bArr12.length);
                            }
                            if (bArr12.length > 0) {
                                imageB = yi.b(bArr12);
                                b67 = (byte) (b66 == 3 ? 3 : 6);
                                if (imageB != null) {
                                    width = imageB.getWidth();
                                    height = imageB.getHeight() / b66;
                                }
                            }
                            acv.s.a(acv.s.H, vector3, imageB, b66, width, height, b67);
                            break;
                        } else {
                            acv.a("Chưa có thông tin linh thú");
                            break;
                        }
                    }
                    break;
                case -20:
                    int i39 = absVar.b().readInt();
                    acv.a(new StringBuffer("Bạn nhận được ").append(i39).append("xu từ bang hội.").toString(), new el(this, i39));
                    break;
                case -19:
                    byte b68 = absVar.b().readByte();
                    String utf7 = absVar.b().readUTF();
                    Vector vector4 = new Vector();
                    if (b68 == 5) {
                        short s33 = absVar.b().readShort();
                        for (short s34 = 0; s34 < s33; s34++) {
                            zy zyVar = new zy();
                            zyVar.a = absVar.b().readShort();
                            zyVar.b = absVar.b().readUTF();
                            zyVar.c = absVar.b().readUTF();
                            zyVar.g = absVar.b().readByte();
                            zyVar.h = absVar.b().readShort();
                            zyVar.i = absVar.b().readLong();
                            zyVar.m = absVar.b().readByte();
                            vector4.addElement(zyVar);
                        }
                        na.e().a(vector4, b68, "TOP BANG HỘI");
                        na.e().a();
                        acv.g();
                        break;
                    } else if (b68 != 7 && b68 != 8) {
                        if (b68 == 4) {
                            abj.a(absVar, b68, "TOP CAO THỦ");
                            break;
                        } else {
                            abj.a(absVar, b68, "TOP ĐẠI GIA");
                            break;
                        }
                    } else {
                        abj.a(absVar, b68, utf7);
                        break;
                    }
                    break;
                case -18:
                    act.e().a(absVar.b().readUTF(), "Bang hội");
                    break;
                case -17:
                    Vector vector5 = new Vector();
                    short s35 = absVar.b().readShort();
                    for (short s36 = 0; s36 < s35; s36++) {
                        kk kkVar = new kk();
                        kkVar.b = absVar.b().readInt();
                        kkVar.a = absVar.b().readUTF();
                        kkVar.c = absVar.b().readUTF();
                        vector5.addElement(kkVar);
                    }
                    na.e().a(vector5, 2, "THÔNG BÁO");
                    na.e().a();
                    acv.g();
                    break;
                case -13:
                    acv.s.t.cI = (short) -1;
                    acv.a("Bạn bị mời khỏi bang hội.");
                    break;
                case -12:
                    zy zyVar2 = new zy();
                    zyVar2.a = absVar.b().readShort();
                    zyVar2.b = absVar.b().readUTF();
                    zyVar2.c = absVar.b().readUTF();
                    zyVar2.g = absVar.b().readByte();
                    zyVar2.h = absVar.b().readShort();
                    zyVar2.i = absVar.b().readLong();
                    zyVar2.l = absVar.b().readLong();
                    zyVar2.j = absVar.b().readLong();
                    zyVar2.d = absVar.b().readUTF();
                    zyVar2.e = absVar.b().readUTF();
                    zyVar2.k = absVar.b().readBoolean();
                    zyVar2.m = absVar.b().readByte();
                    if (zyVar2.k) {
                        zyVar2.f = absVar.b().readUTF();
                    }
                    abj.a(zyVar2);
                    break;
                case -11:
                    if (absVar.b().readByte() == 0) {
                        short s37 = absVar.b().readShort();
                        acv.a(absVar.b().readUTF(), new eq(this, s37), new ej(this, s37));
                        break;
                    } else {
                        String utf8 = absVar.b().readUTF();
                        if (absVar.b().readBoolean()) {
                            short s38 = absVar.b().readShort();
                            short s39 = absVar.b().readShort();
                            if (s38 == acv.s.t.cH) {
                                acv.s.t.cI = s38;
                                wc.e().f();
                            } else {
                                ((hw) acv.s.b(s38)).cI = s39;
                            }
                        }
                        acv.a(utf8);
                        break;
                    }
                case -10:
                    short s40 = absVar.b().readShort();
                    String utf9 = absVar.b().readUTF();
                    acv.s.t.cI = s40;
                    acv.s.t.af = (byte) 0;
                    wc.e().f();
                    acv.a(utf9);
                    break;
                case -9:
                    int i40 = absVar.b().readShort();
                    short[] sArr = new short[i40];
                    for (int i41 = 0; i41 < i40; i41++) {
                        sArr[i41] = absVar.b().readShort();
                    }
                    String utf10 = absVar.b().readUTF();
                    if (utf10.equals("")) {
                        acv.s.a(sArr);
                        break;
                    } else {
                        acv.b(utf10, new en(this, sArr));
                        break;
                    }
                case -8:
                    byte b69 = absVar.b().readByte();
                    byte b70 = absVar.b().readByte();
                    byte[] bArr13 = new byte[absVar.b().readShort()];
                    absVar.b().read(bArr13);
                    switch (b69) {
                        case 1:
                            ko.a(bArr13);
                            break;
                        case 2:
                            absVar.b().read(new byte[absVar.b().readShort()]);
                            int i42 = absVar.b().readByte();
                            Object r0 = new byte[i42];
                            Object r02 = new byte[i42][];
                            for (int i43 = 0; i43 < i42; i43++) {
                                r0[i43] = new byte[absVar.b().readShort()];
                                absVar.b().read(r0[i43]);
                                int i44 = absVar.b().readByte();
                                r02[i43] = new byte[i44];
                                for (int i45 = 0; i45 < i44; i45++) {
                                    r02[i43][i45] = new byte[absVar.b().readShort()];
                                    absVar.b().read(r02[i43][i45]);
                                }
                            }
                            ko.a(b70, bArr13, (byte[][]) r0, (byte[][][]) r02);
                            break;
                        case 3:
                            ko.a(b70, bArr13);
                            break;
                        case 4:
                            Image.createImage(bArr13, 0, bArr13.length);
                            break;
                    }
                case -7:
                    abj.a(absVar, 1, absVar.b().readUTF().toUpperCase());
                    break;
                case -5:
                    byte b71 = absVar.b().readByte();
                    for (byte b72 = 0; b72 < b71; b72++) {
                        String utf11 = absVar.b().readUTF();
                        act.e().a(new StringBuffer(String.valueOf(utf11)).append(": ").append(absVar.b().readUTF()).toString(), utf11);
                    }
                    break;
                case 1:
                    byte b73 = absVar.b().readByte();
                    hw.cc = b73;
                    if (b73 < 3) {
                        hw.cc = (byte) 3;
                    }
                    abj.aU = absVar.b().readShort();
                    int unsignedByte3 = (short) absVar.b().readUnsignedByte();
                    hw.Z = unsignedByte3;
                    sc.l = new ub[unsignedByte3];
                    acv.s.t.bt = new long[hw.Z];
                    for (int i46 = 0; i46 < hw.Z; i46++) {
                        sc.l[i46] = new ub();
                        sc.l[i46].e = (short) absVar.b().readUnsignedByte();
                        sc.l[i46].g = absVar.b().readUTF();
                        sc.l[i46].h = absVar.b().readUTF();
                        sc.l[i46].c = absVar.b().readShort();
                        sc.l[i46].d = (short) i46;
                        sc.l[i46].f = absVar.b().readBoolean();
                    }
                    for (int i47 = 0; i47 < hw.bu.length; i47++) {
                        hw.bu[i47] = absVar.b().readByte();
                    }
                    abj.A.removeAllElements();
                    for (int i48 = 0; i48 < 5; i48++) {
                        byte b74 = absVar.b().readByte();
                        Vector vector6 = new Vector();
                        for (byte b75 = 0; b75 < b74; b75++) {
                            bt btVar = new bt();
                            btVar.c = absVar.b().readByte();
                            btVar.a = absVar.b().readUTF();
                            btVar.b = absVar.b().readUTF();
                            btVar.d = absVar.b().readInt();
                            vector6.addElement(btVar);
                        }
                        abj.A.addElement(vector6);
                    }
                    if (absVar.b().available() > 0) {
                        abj.Z = absVar.b().readShort();
                        int unsignedByte4 = absVar.b().readUnsignedByte();
                        for (int i49 = 0; i49 < unsignedByte4; i49++) {
                            nu.e().al.addElement(new StringBuffer(String.valueOf(absVar.b().readUnsignedByte())).toString());
                        }
                        for (int i50 = 0; i50 < 5; i50++) {
                            for (int i51 = 0; i51 < 5; i51++) {
                                hw.cv[i50][i51] = absVar.b().readByte();
                                hw.cw[i50][i51] = absVar.b().readByte();
                                hw.cx[i50][i51] = absVar.b().readByte();
                                hw.cy[i50][i51] = absVar.b().readByte();
                            }
                        }
                    }
                    abj.ac = absVar.b().readByte();
                    abj.ad = absVar.b().readByte();
                    abj.ae = absVar.b().readByte();
                    abj.af = absVar.b().readByte();
                    int i52 = absVar.b().readByte();
                    yi.ac = new String[i52];
                    yi.ad = new byte[i52];
                    for (int i53 = 0; i53 < i52; i53++) {
                        yi.ac[i53] = absVar.b().readUTF();
                        yi.ad[i53] = absVar.b().readByte();
                    }
                    String utf12 = absVar.b().readUTF();
                    if (!xw.d.equals(utf12)) {
                        xw.d = utf12;
                        aai.a("numbersupport", utf12);
                    }
                    int i54 = absVar.b().readByte();
                    abj.bd[0] = new byte[i54];
                    abj.bd[1] = new byte[i54];
                    abj.be[1] = new int[i54];
                    abj.be[0] = new int[i54];
                    for (int i55 = 0; i55 < i54; i55++) {
                        abj.bd[0][i55] = absVar.b().readByte();
                        abj.be[0][i55] = absVar.b().readInt();
                        abj.bd[1][i55] = absVar.b().readByte();
                        abj.be[1][i55] = absVar.b().readInt();
                    }
                    int i56 = absVar.b().readByte();
                    aq.a = new String[i56];
                    aq.b = new byte[i56];
                    for (int i57 = 0; i57 < i56; i57++) {
                        aq.b[i57] = absVar.b().readByte();
                        aq.a[i57] = absVar.b().readUTF();
                    }
                    GameMidlet.f = absVar.b().readUTF();
                    byte b76 = absVar.b().readByte();
                    new StringBuffer(String.valueOf((int) b76)).append("tong so tile").toString();
                    byte b77 = 0;
                    while (b77 < b76) {
                        int i58 = absVar.b().readShort();
                        byte[] bArr14 = new byte[i58];
                        for (int i59 = 0; i59 < i58; i59++) {
                            bArr14[i59] = absVar.b().readByte();
                        }
                        aai.a(acv.M[b77 == true ? 1 : 0], bArr14);
                        b77++;
                    }
                    absVar.b().readByte();
                    try {
                        acq.a.clear();
                        byte b78 = absVar.b().readByte();
                        for (byte b79 = 0; b79 < b78; b79++) {
                            byte[] bArr15 = new byte[absVar.b().readShort()];
                            absVar.b().read(bArr15);
                            acq.a(b79, bArr15);
                        }
                        break;
                    } catch (Exception e5) {
                        return;
                    }
                case 2:
                    String utf13 = absVar.b().readUTF();
                    if (utf13.startsWith("2")) {
                        String[] strArr3 = new String[absVar.b().readByte()];
                        short[] sArr2 = new short[strArr3.length];
                        String[] strArr4 = new String[strArr3.length];
                        for (int i60 = 0; i60 < strArr3.length; i60++) {
                            strArr3[i60] = absVar.b().readUTF();
                            sArr2[i60] = absVar.b().readShort();
                            strArr4[i60] = absVar.b().readUTF();
                        }
                        acv.s.a(utf13.substring(1), strArr3, sArr2, strArr4);
                        break;
                    } else if (utf13.startsWith("3")) {
                        String utf14 = absVar.b().readUTF();
                        String utf15 = absVar.b().readUTF();
                        GameMidlet.d = utf14;
                        GameMidlet.e = utf15;
                        aai.a("provider", utf14);
                        aai.a("agent", utf15);
                        break;
                    } else {
                        acv.s.c(utf13);
                        break;
                    }
                case 3:
                    sc scVar = acv.s.t;
                    try {
                        scVar.cH = absVar.b().readShort();
                        scVar.an = absVar.b().readUTF();
                        scVar.az = (short) d.g.a(scVar.an);
                        int i61 = absVar.b().readInt();
                        scVar.t = i61;
                        scVar.v = i61;
                        scVar.w = absVar.b().readInt();
                        scVar.bA = absVar.b().readInt();
                        scVar.bz = absVar.b().readInt();
                        scVar.aK = absVar.b().readByte();
                        scVar.aP = absVar.b().readByte();
                        scVar.K = absVar.b().readInt();
                        scVar.L = absVar.b().readInt();
                        scVar.M = absVar.b().readInt();
                        scVar.E = absVar.b().readShort();
                        scVar.F = absVar.b().readShort();
                        scVar.G = absVar.b().readShort();
                        scVar.P = absVar.b().readByte();
                        scVar.N = absVar.b().readByte();
                        scVar.aS = absVar.b().readShort();
                        scVar.aC = absVar.b().readShort();
                        scVar.aE = absVar.b().readShort();
                        scVar.aD = absVar.b().readShort();
                        scVar.aF = absVar.b().readShort();
                        scVar.aG = absVar.b().readShort();
                        scVar.aA = absVar.b().readShort();
                        scVar.aB = absVar.b().readShort();
                        scVar.cB = absVar.b().readInt();
                        scVar.bY = absVar.b().readShort();
                        hw.aT = new byte[absVar.b().readByte()];
                        for (int i62 = 0; i62 < hw.aT.length; i62++) {
                            hw.aT[i62] = absVar.b().readByte();
                        }
                        scVar.cR = absVar.b().readShort();
                        if (scVar.cR > 0) {
                            scVar.cZ = true;
                        }
                        scVar.aq = absVar.b().readByte();
                        byte b80 = absVar.b().readByte();
                        if (b80 >= 0) {
                            scVar.cl = (byte) (b80 - 1);
                        }
                        scVar.cm = absVar.b().readByte();
                        scVar.ck = absVar.b().readByte();
                        scVar.I = absVar.b().readByte();
                        scVar.cI = absVar.b().readShort();
                        if (scVar.cI != -1) {
                            acv.s.t.af = absVar.b().readByte();
                        }
                        if (acv.s.t.af == 0) {
                            hw.ae = absVar.b().readBoolean();
                        }
                        scVar.bK = absVar.b().readBoolean();
                        scVar.e = absVar.b().readByte();
                        scVar.cT = absVar.b().readByte();
                        scVar.cU = absVar.b().readByte();
                        scVar.ca = absVar.b().readShort();
                        scVar.bZ = absVar.b().readInt();
                        scVar.cb = absVar.b().readShort();
                        scVar.cC = absVar.b().readInt();
                        scVar.cD = absVar.b().readUTF();
                        scVar.ak = absVar.b().readBoolean();
                        try {
                            s15 = absVar.b().readShort();
                            b19 = absVar.b().readByte();
                        } catch (Exception e6) {
                            s15 = -1;
                            b19 = -1;
                        }
                        acv.s.t.b((int) s15, (int) b19);
                        try {
                            s16 = absVar.b().readShort();
                            b20 = absVar.b().readByte();
                            s17 = absVar.b().readShort();
                        } catch (Exception e7) {
                            s16 = -1;
                            b20 = -1;
                            s17 = -1;
                        }
                        acv.s.t.a((int) s16, (int) b20, (int) s17);
                        try {
                            s18 = absVar.b().readShort();
                            s19 = absVar.b().readShort();
                            s20 = absVar.b().readShort();
                        } catch (Exception e8) {
                            s18 = -1;
                            s19 = -1;
                            s20 = -1;
                        }
                        acv.s.t.a(s18, s19, s20);
                        try {
                            int i63 = absVar.b().readByte();
                            short[] sArr3 = new short[i63];
                            byte[] bArr16 = new byte[i63];
                            for (int i64 = 0; i64 < i63; i64++) {
                                sArr3[i64] = absVar.b().readShort();
                                bArr16[i64] = absVar.b().readByte();
                            }
                            acv.s.t.a(sArr3, bArr16);
                            String utf16 = absVar.b().readUTF();
                            if (utf16.equals("")) {
                                nu.i = null;
                            } else {
                                nu.i = yg.a(utf16, "@");
                            }
                        } catch (Exception e9) {
                        }
                        try {
                            s21 = absVar.b().readShort();
                        } catch (Exception e10) {
                            s21 = -1;
                        }
                        acv.s.t.bd = s21;
                    } catch (Exception e11) {
                    }
                    try {
                        b14 = absVar.b().readByte();
                        s13 = absVar.b().readShort();
                        b15 = absVar.b().readByte();
                        b16 = absVar.b().readByte();
                    } catch (Exception e12) {
                        b14 = -1;
                        s13 = -1;
                        b15 = 0;
                        b16 = 0;
                    }
                    acv.s.t.bg = b14;
                    acv.s.t.bl = s13;
                    acv.s.t.bh = b15;
                    acv.s.t.bi = b16;
                    try {
                        b17 = absVar.b().readByte();
                        s14 = absVar.b().readShort();
                        b18 = absVar.b().readByte();
                    } catch (Exception e13) {
                        b17 = -1;
                        s14 = -1;
                        b18 = 0;
                    }
                    acv.s.t.bk = b17;
                    acv.s.t.bm = s14;
                    acv.s.t.bj = b18;
                    acv.s.j();
                    break;
                case 4:
                    while (absVar.b().available() > 0) {
                        byte b81 = absVar.b().readByte();
                        short unsignedByte5 = (short) absVar.b().readUnsignedByte();
                        short s41 = absVar.b().readShort();
                        short s42 = absVar.b().readShort();
                        short s43 = absVar.b().readShort();
                        byte b82 = absVar.b().readByte();
                        byte b83 = 0;
                        int i65 = -1;
                        try {
                            i65 = absVar.b().readInt();
                        } catch (Exception e14) {
                        }
                        if (b81 == 1) {
                            try {
                                b83 = absVar.b().readByte();
                            } catch (Exception e15) {
                            }
                        }
                        byte b84 = -1;
                        try {
                            b84 = absVar.b().readByte();
                        } catch (Exception e16) {
                        }
                        boolean z2 = true;
                        try {
                            z2 = absVar.b().readBoolean();
                        } catch (Exception e17) {
                        }
                        acv.s.a(b81, unsignedByte5, s41, s42, s43, b82, i65, b83, b84, z2);
                    }
                    break;
                case 5:
                    if (acv.s.v) {
                        short s44 = absVar.b().readShort();
                        hw hwVar4 = (hw) acv.s.b(s44);
                        if (hwVar4 != null) {
                            hwVar4.cH = s44;
                            if (hwVar4.Q != -1) {
                                hwVar4.D = (short) 0;
                            }
                            hwVar4.an = absVar.b().readUTF();
                            hwVar4.cL = absVar.b().readShort();
                            hwVar4.cM = absVar.b().readShort();
                            hwVar4.v = absVar.b().readInt();
                            hwVar4.w = absVar.b().readInt();
                            hwVar4.bA = absVar.b().readInt();
                            hwVar4.bz = absVar.b().readInt();
                            hwVar4.aK = absVar.b().readByte();
                            hwVar4.aP = absVar.b().readByte();
                            absVar.b().read(hwVar4.bD, 0, hwVar4.bD.length);
                            for (int i66 = 0; i66 < hwVar4.bD.length; i66++) {
                                hwVar4.bF[i66] = absVar.b().readShort();
                            }
                            hwVar4.cR = absVar.b().readShort();
                            hwVar4.cS = absVar.b().readByte();
                            hwVar4.L = absVar.b().readShort();
                            hwVar4.M = absVar.b().readShort();
                            hwVar4.N = absVar.b().readByte();
                            hwVar4.P = absVar.b().readByte();
                            byte b85 = absVar.b().readByte();
                            if (b85 >= 0) {
                                hwVar4.cl = (byte) (b85 - 1);
                            }
                            hwVar4.cm = absVar.b().readByte();
                            hwVar4.ck = absVar.b().readByte();
                            hwVar4.I = absVar.b().readByte();
                            hwVar4.cI = absVar.b().readShort();
                            hwVar4.Q = absVar.b().readByte();
                            if (hwVar4.cI != -1) {
                                hwVar4.af = absVar.b().readByte();
                            }
                            hwVar4.aQ = absVar.b().readByte();
                            for (int i67 = 0; i67 < hwVar4.bX.length; i67++) {
                                hwVar4.bX[i67] = absVar.b().readShort();
                            }
                            hwVar4.bK = absVar.b().readBoolean();
                            hwVar4.I();
                            abj.a(hwVar4);
                            if (absVar.b().readBoolean()) {
                                acv.s.G.u(hwVar4.cH);
                            }
                            hwVar4.cT = absVar.b().readByte();
                            hwVar4.cU = absVar.b().readByte();
                            hwVar4.ak = absVar.b().readBoolean();
                            try {
                                s4 = absVar.b().readShort();
                                b7 = absVar.b().readByte();
                            } catch (Exception e18) {
                                s4 = -1;
                                b7 = -1;
                            }
                            hwVar4.b((int) s4, (int) b7);
                            try {
                                s5 = absVar.b().readShort();
                                b8 = absVar.b().readByte();
                                s6 = absVar.b().readShort();
                            } catch (Exception e19) {
                                s5 = -1;
                                b8 = -1;
                                s6 = -1;
                            }
                            hwVar4.a((int) s5, (int) b8, (int) s6);
                            try {
                                s7 = absVar.b().readShort();
                                s8 = absVar.b().readShort();
                                s9 = absVar.b().readShort();
                            } catch (Exception e20) {
                                s7 = -1;
                                s8 = -1;
                                s9 = -1;
                            }
                            hwVar4.a(s7, s8, s9);
                            try {
                                int i68 = absVar.b().readByte();
                                short[] sArr4 = new short[i68];
                                byte[] bArr17 = new byte[i68];
                                for (int i69 = 0; i69 < i68; i69++) {
                                    sArr4[i69] = absVar.b().readShort();
                                    bArr17[i69] = absVar.b().readByte();
                                }
                                hwVar4.a(sArr4, bArr17);
                            } catch (Exception e21) {
                            }
                            try {
                                s10 = absVar.b().readShort();
                            } catch (Exception e22) {
                                s10 = -1;
                            }
                            hwVar4.bd = s10;
                            try {
                                b9 = absVar.b().readByte();
                                s11 = absVar.b().readShort();
                                b10 = absVar.b().readByte();
                                b11 = absVar.b().readByte();
                            } catch (Exception e23) {
                                b9 = -1;
                                s11 = -1;
                                b10 = 0;
                                b11 = 0;
                            }
                            hwVar4.bg = b9;
                            hwVar4.bl = s11;
                            hwVar4.bh = b10;
                            hwVar4.bi = b11;
                            try {
                                b12 = absVar.b().readByte();
                                s12 = absVar.b().readShort();
                                b13 = absVar.b().readByte();
                            } catch (Exception e24) {
                                b12 = -1;
                                s12 = -1;
                                b13 = 0;
                            }
                            hwVar4.bk = b12;
                            hwVar4.bm = s12;
                            hwVar4.bj = b13;
                            break;
                        }
                    }
                    break;
                case 6:
                    acv.s.a(absVar.b().readShort(), absVar.b().readShort(), absVar.b().readByte(), absVar.b().readInt(), absVar.b().readInt(), absVar.b().readByte(), absVar.b().readByte(), absVar.b().readByte(), absVar.b().readByte());
                    break;
                case 7:
                    by byVar = new by();
                    byVar.a = absVar.b().readShort();
                    byVar.h = (short) absVar.b().readUnsignedByte();
                    byVar.b = absVar.b().readShort();
                    byVar.c = absVar.b().readShort();
                    byVar.e = absVar.b().readInt();
                    byVar.d = absVar.b().readByte();
                    byVar.i = absVar.b().readByte();
                    byVar.f = absVar.b().readInt();
                    byVar.g = absVar.b().readInt();
                    acv.s.a(byVar);
                    break;
                case 8:
                    while (absVar.b().available() > 0) {
                        acv.s.d(absVar.b().readShort());
                    }
                    break;
                case 9:
                    acv.s.b(absVar.b().readShort(), absVar.b().readShort(), absVar.b().readByte(), absVar.b().readInt(), absVar.b().readInt(), absVar.b().readByte(), absVar.b().readByte(), absVar.b().readByte(), absVar.b().readByte());
                    break;
                case 10:
                    acv.s.a(absVar.b().readShort(), absVar.b().readShort(), absVar.b().readInt(), absVar.b().readInt());
                    break;
                case 11:
                    acv.s.k();
                    break;
                case 12:
                    short s45 = absVar.b().readShort();
                    short s46 = absVar.b().readShort();
                    short s47 = absVar.b().readShort();
                    Put = -1;
                    Put = -1;
                    byte b86 = -1;
                    try {
                        Put = absVar.b().readByte();
                        b86 = Put;
                    } catch (Exception e25) {
                        Put.printStackTrace();
                    }
                    short s48 = absVar.b().readShort();
                    String utf17 = absVar.b().readUTF();
                    byte[] bArr18 = null;
                    try {
                        if (absVar.b().readBoolean()) {
                            int i70 = 0;
                            int i71 = 0;
                            bArr18 = new byte[absVar.b().available()];
                            while (i70 != -1) {
                                if (i71 < bArr18.length) {
                                    i70 = absVar.b().read(bArr18, 0, bArr18.length - i71);
                                    i71 += i70;
                                }
                            }
                        }
                    } catch (Exception e26) {
                    }
                    acv.s.a(s45, s46, s47, s48, utf17, bArr18);
                    ls.k = b86;
                    break;
                case 13:
                    int i72 = absVar.b().readByte();
                    if (i72 == -1) {
                        acv.a(absVar.b().readUTF());
                        break;
                    } else {
                        sc[] scVarArr = new sc[i72];
                        for (int i73 = 0; i73 < i72; i73++) {
                            scVarArr[i73] = new sc();
                            scVarArr[i73].ad = absVar.b().readInt();
                            scVarArr[i73].an = absVar.b().readUTF();
                            scVarArr[i73].aK = absVar.b().readByte();
                            byte b87 = absVar.b().readByte();
                            for (byte b88 = 0; b88 < b87; b88++) {
                                byte b89 = absVar.b().readByte();
                                byte b90 = absVar.b().readByte();
                                if (b89 == 0) {
                                    scVarArr[i73].aH = b90;
                                } else if (b89 == 1) {
                                    scVarArr[i73].aI = b90;
                                } else if (b89 == 2) {
                                    scVarArr[i73].aJ = b90;
                                } else if (b89 == 3 || b89 == 4 || b89 == 5 || b89 == 6 || b89 == 7) {
                                    scVarArr[i73].bo = b89;
                                    scVarArr[i73].bn = b90;
                                } else if (b89 == 19) {
                                    scVarArr[i73].aL = b90;
                                }
                            }
                            scVarArr[i73].o = absVar.b().readShort();
                            scVarArr[i73].ac = absVar.b().readByte();
                            scVarArr[i73].cT = absVar.b().readByte();
                            scVarArr[i73].Y = absVar.b().readShort();
                            if (absVar.b().readByte() != -1) {
                                int i74 = absVar.b().readShort();
                                byte[] bArr19 = new byte[i74];
                                for (int i75 = 0; i75 < i74; i75++) {
                                    bArr19[i75] = absVar.b().readByte();
                                }
                                int i76 = absVar.b().readShort();
                                byte[] bArr20 = new byte[i76];
                                for (int i77 = 0; i77 < i76; i77++) {
                                    bArr20[i77] = absVar.b().readByte();
                                }
                                scVarArr[i73].aY = yi.a(bArr19, bArr20);
                                scVarArr[i73].ba = absVar.b().readByte();
                                scVarArr[i73].bb = absVar.b().readByte();
                            }
                        }
                        for (int i78 = 0; i78 < i72; i78++) {
                            try {
                                i3 = absVar.b().readInt();
                            } catch (Exception e27) {
                                i3 = -1;
                            }
                            if (i3 != -1 && scVarArr[i78].ad == i3) {
                                try {
                                    s = absVar.b().readShort();
                                    b = absVar.b().readByte();
                                    b2 = absVar.b().readByte();
                                    s2 = absVar.b().readShort();
                                    b3 = absVar.b().readByte();
                                    b4 = absVar.b().readByte();
                                    s3 = absVar.b().readShort();
                                    b5 = absVar.b().readByte();
                                    b6 = absVar.b().readByte();
                                } catch (Exception e28) {
                                    s = -1;
                                    b = -1;
                                    b2 = -1;
                                    s2 = -1;
                                    b3 = -1;
                                    b4 = -1;
                                    s3 = -1;
                                    b5 = -1;
                                    b6 = -1;
                                }
                                scVarArr[i78].bm = s;
                                scVarArr[i78].bk = b;
                                scVarArr[i78].bj = b2;
                                scVarArr[i78].bl = s2;
                                scVarArr[i78].bg = b3;
                                scVarArr[i78].bi = b4;
                                scVarArr[i78].bf = s3;
                                scVarArr[i78].be = b5;
                                scVarArr[i78].bh = b6;
                            }
                        }
                        bq.e().a(scVarArr);
                        bq.e().a();
                        break;
                    }
                    break;
                case 14:
                    acv.a("Xin chọn tên nhân vật khác");
                    break;
                case 15:
                    if (absVar.b().readByte() == 0) {
                        Vector vector7 = new Vector();
                        short s49 = absVar.b().readShort();
                        byte b91 = absVar.b().readByte();
                        for (byte b92 = 0; b92 < b91; b92++) {
                            ql qlVar3 = new ql();
                            byte b93 = absVar.b().readByte();
                            qlVar3.D = b93;
                            qlVar3.m = b93;
                            qlVar3.i = absVar.b().readShort();
                            qlVar3.r = absVar.b().readShort();
                            qlVar3.s = absVar.b().readByte();
                            qlVar3.y = absVar.b().readByte();
                            qlVar3.v = absVar.b().readShort();
                            qlVar3.u = absVar.b().readShort();
                            qlVar3.K = absVar.b().readByte();
                            qlVar3.L = absVar.b().readByte();
                            qlVar3.n = absVar.b().readByte();
                            qlVar3.o = absVar.b().readByte();
                            qlVar3.p = absVar.b().readByte();
                            qlVar3.q = absVar.b().readByte();
                            qlVar3.C = absVar.b().readByte();
                            qlVar3.d = absVar.b().readUTF();
                            qlVar3.H.removeAllElements();
                            qlVar3.x = System.currentTimeMillis();
                            qlVar3.w = absVar.b().readUnsignedShort();
                            byte b94 = absVar.b().readByte();
                            for (byte b95 = 0; b95 < b94; b95 = (byte) (b95 + 1)) {
                                qlVar3.H.addElement(new zu((short) absVar.b().readUnsignedByte(), absVar.b().readShort()));
                            }
                            qlVar3.F = true;
                            vector7.addElement(qlVar3);
                        }
                        byte b96 = absVar.b().readByte();
                        short[] sArr5 = new short[5];
                        sArr5[0] = -1;
                        sArr5[1] = -1;
                        sArr5[2] = -1;
                        sArr5[3] = -1;
                        sArr5[4] = -1;
                        for (int i79 = 0; i79 < sArr5.length; i79++) {
                            sArr5[i79] = absVar.b().readShort();
                        }
                        byte b97 = absVar.b().readByte();
                        byte b98 = 0;
                        String utf18 = "";
                        if (b97 != -1) {
                            utf18 = absVar.b().readUTF();
                            b98 = absVar.b().readByte();
                        }
                        af afVar = null;
                        if (absVar.b().readByte() != -1) {
                            af afVar2 = new af();
                            afVar = afVar2;
                            afVar2.l = absVar.b().readByte();
                            afVar.m = absVar.b().readShort();
                            afVar.g = absVar.b().readByte();
                            afVar.s = absVar.b().readUTF();
                            afVar.p = absVar.b().readInt();
                            afVar.r = System.currentTimeMillis();
                            afVar.o = (short) 0;
                            afVar.n = (short) 0;
                            afVar.cG = (byte) 12;
                        }
                        acv.s.a(s49, vector7, b96, b97, utf18, afVar, sArr5, b98);
                        break;
                    } else {
                        Vector vector8 = new Vector();
                        short s50 = absVar.b().readShort();
                        byte b99 = absVar.b().readByte();
                        if (b99 > -1) {
                            for (byte b100 = 0; b100 < b99; b100++) {
                                ql qlVar4 = new ql();
                                byte b101 = absVar.b().readByte();
                                qlVar4.D = b101;
                                qlVar4.m = b101;
                                qlVar4.i = absVar.b().readShort();
                                qlVar4.r = absVar.b().readShort();
                                qlVar4.s = absVar.b().readByte();
                                qlVar4.y = absVar.b().readByte();
                                qlVar4.v = absVar.b().readShort();
                                qlVar4.u = absVar.b().readShort();
                                qlVar4.K = absVar.b().readByte();
                                qlVar4.L = absVar.b().readByte();
                                qlVar4.n = absVar.b().readByte();
                                qlVar4.o = absVar.b().readByte();
                                qlVar4.p = absVar.b().readByte();
                                qlVar4.q = absVar.b().readByte();
                                qlVar4.C = absVar.b().readByte();
                                qlVar4.d = absVar.b().readUTF();
                                qlVar4.H.removeAllElements();
                                byte b102 = absVar.b().readByte();
                                for (byte b103 = 0; b103 < b102; b103 = (byte) (b103 + 1)) {
                                    qlVar4.H.addElement(new zu((short) absVar.b().readUnsignedByte(), absVar.b().readShort()));
                                }
                                qlVar4.F = true;
                                vector8.addElement(qlVar4);
                            }
                            byte b104 = absVar.b().readByte();
                            Image imageB2 = null;
                            int width2 = 0;
                            int height2 = 0;
                            byte b105 = 1;
                            byte[] bArr21 = new byte[absVar.b().available()];
                            while (absVar.b().available() > 0) {
                                absVar.b().read(bArr21, 0, bArr21.length);
                            }
                            if (bArr21.length > 0) {
                                imageB2 = yi.b(bArr21);
                                b105 = (byte) (b104 == 3 ? 3 : 6);
                                if (imageB2 != null) {
                                    width2 = imageB2.getWidth();
                                    height2 = imageB2.getHeight() / b104;
                                }
                            }
                            nu.e().o = 0;
                            acv.s.a(s50, vector8, imageB2, b104, width2, height2, b105);
                            break;
                        }
                    }
                    break;
                case 16:
                    byte b106 = absVar.b().readByte();
                    int[] iArr = new int[hw.Z];
                    long j = 0;
                    Put = b106;
                    if (Put == 0) {
                        try {
                            j = absVar.b().readLong();
                            iArr[0] = 0;
                            int unsignedByte6 = absVar.b().readUnsignedByte();
                            for (int i80 = 0; i80 < unsignedByte6; i80++) {
                                int unsignedByte7 = absVar.b().readUnsignedByte();
                                int i81 = absVar.b().readInt();
                                sc.l[unsignedByte7].a = i81;
                                iArr[unsignedByte7] = i81;
                            }
                        } catch (Exception e29) {
                            new StringBuffer("LOI CHARINVENTORY ").append((int) b106).append(e29.toString()).toString();
                            return;
                        }
                    }
                    Vector vector9 = new Vector();
                    if (b106 == 1) {
                        short s51 = absVar.b().readShort();
                        for (short s52 = 0; s52 < s51; s52++) {
                            ql qlVar5 = new ql();
                            qlVar5.m = absVar.b().readByte();
                            qlVar5.i = absVar.b().readShort();
                            qlVar5.r = absVar.b().readShort();
                            qlVar5.s = absVar.b().readByte();
                            qlVar5.y = absVar.b().readByte();
                            qlVar5.v = absVar.b().readShort();
                            qlVar5.u = absVar.b().readShort();
                            qlVar5.D = absVar.b().readByte();
                            qlVar5.I = absVar.b().readByte();
                            qlVar5.J = absVar.b().readByte();
                            qlVar5.K = absVar.b().readByte();
                            qlVar5.n = absVar.b().readByte();
                            qlVar5.o = absVar.b().readByte();
                            qlVar5.p = absVar.b().readByte();
                            qlVar5.q = absVar.b().readByte();
                            qlVar5.C = absVar.b().readByte();
                            qlVar5.d = absVar.b().readUTF();
                            qlVar5.H.removeAllElements();
                            qlVar5.x = System.currentTimeMillis();
                            qlVar5.w = absVar.b().readUnsignedShort();
                            byte b107 = absVar.b().readByte();
                            for (byte b108 = 0; b108 < b107; b108 = (byte) (b108 + 1)) {
                                qlVar5.H.addElement(new zu((short) absVar.b().readUnsignedByte(), absVar.b().readShort()));
                            }
                            qlVar5.h = absVar.b().readByte();
                            qlVar5.F = true;
                            vector9.addElement(qlVar5);
                        }
                    }
                    acv.s.t.aW = absVar.b().readInt();
                    Vector vector10 = new Vector();
                    if (b106 == 2) {
                        byte b109 = absVar.b().readByte();
                        for (byte b110 = 0; b110 < b109; b110++) {
                            abz abzVar = new abz();
                            abzVar.e = absVar.b().readShort();
                            absVar.b().readByte();
                            abzVar.h = absVar.b().readByte();
                            abzVar.c = absVar.b().readByte();
                            abzVar.b = absVar.b().readUTF();
                            abzVar.a = absVar.b().readUTF();
                            abzVar.d = absVar.b().readByte();
                            vector10.addElement(abzVar);
                        }
                        byte b111 = absVar.b().readByte();
                        for (byte b112 = 0; b112 < b111; b112++) {
                            abz abzVar2 = new abz();
                            abzVar2.e = absVar.b().readShort();
                            absVar.b().readByte();
                            abzVar2.h = absVar.b().readByte();
                            abzVar2.b = absVar.b().readUTF();
                            absVar.b().readByte();
                            abzVar2.a = absVar.b().readUTF();
                            abzVar2.g = absVar.b().readInt();
                            abzVar2.f = System.currentTimeMillis();
                            abzVar2.d = absVar.b().readByte();
                            vector10.addElement(abzVar2);
                        }
                    }
                    if (b106 == 3) {
                        sc.m = new short[absVar.b().readByte()];
                        for (int i82 = 0; i82 < sc.m.length; i82++) {
                            sc.m[i82] = absVar.b().readShort();
                        }
                    }
                    acv.s.t.aX = absVar.b().readInt();
                    Put = acv.s;
                    Put.a(j, iArr, vector9, vector10, b106);
                    break;
                case 17:
                    try {
                        a aVar = new a();
                        aVar.a = absVar.b().readShort();
                        aVar.b = absVar.b().readShort();
                        aVar.c = absVar.b().readByte();
                        aVar.e = absVar.b().readInt();
                        aVar.f = absVar.b().readByte();
                        aVar.d = new du[absVar.b().readByte()];
                        for (int i83 = 0; i83 < aVar.d.length; i83++) {
                            aVar.d[i83] = new du();
                            aVar.d[i83].a = absVar.b().readByte();
                            String string2 = new StringBuffer(String.valueOf((int) aVar.d[i83].a)).append("_").toString();
                            aVar.d[i83].b = absVar.b().readShort();
                            String string3 = new StringBuffer(String.valueOf(string2)).append((int) aVar.d[i83].b).append("_").toString();
                            aVar.d[i83].c = absVar.b().readShort();
                            String string4 = new StringBuffer(String.valueOf(string3)).append((int) aVar.d[i83].c).append("_").toString();
                            aVar.d[i83].d = absVar.b().readShort();
                            String string5 = new StringBuffer(String.valueOf(string4)).append((int) aVar.d[i83].d).append("_").toString();
                            aVar.d[i83].e = absVar.b().readShort();
                            new StringBuffer(String.valueOf(string5)).append((int) aVar.d[i83].e).append("_").toString();
                        }
                        if (absVar.b().available() > 0) {
                            aVar.g = absVar.b().readByte();
                        }
                        if (absVar.b().available() > 0) {
                            absVar.b().readByte();
                        }
                        if (absVar.b().available() > 0) {
                            aVar.h = absVar.b().readByte();
                        }
                        Put = acv.s;
                        Put.a(aVar);
                        break;
                    } catch (Exception e30) {
                        new StringBuffer("LOI TRONG HAM NHAN DATA ").append(e30.toString()).toString();
                        return;
                    }
                case 18:
                    short s53 = absVar.b().readShort();
                    ql qlVar6 = new ql();
                    byte b113 = absVar.b().readByte();
                    qlVar6.m = b113;
                    qlVar6.D = b113;
                    qlVar6.k = absVar.b().readShort();
                    qlVar6.i = absVar.b().readShort();
                    qlVar6.r = absVar.b().readShort();
                    qlVar6.s = absVar.b().readByte();
                    qlVar6.y = absVar.b().readByte();
                    qlVar6.u = absVar.b().readShort();
                    qlVar6.v = absVar.b().readShort();
                    acv.s.a(s53, qlVar6);
                    break;
                case 19:
                    acv.s.a(absVar.b().readShort(), absVar.b().readShort(), (short) absVar.b().readUnsignedByte(), absVar.b().readShort());
                    break;
                case 20:
                    acv.s.a(absVar.b().readShort(), absVar.b().readByte());
                    break;
                case 21:
                    ql qlVar7 = new ql();
                    qlVar7.i = absVar.b().readShort();
                    qlVar7.u = absVar.b().readShort();
                    qlVar7.D = absVar.b().readByte();
                    qlVar7.w = absVar.b().readUnsignedShort();
                    qlVar7.H.removeAllElements();
                    byte b114 = absVar.b().readByte();
                    for (byte b115 = 0; b115 < b114; b115 = (byte) (b115 + 1)) {
                        qlVar7.H.addElement(new zu((short) absVar.b().readUnsignedByte(), absVar.b().readShort()));
                    }
                    qlVar7.s = absVar.b().readByte();
                    try {
                        qlVar7.C = absVar.b().readByte();
                    } catch (Exception e31) {
                    }
                    acv.s.a(qlVar7);
                    break;
                case 22:
                    short s54 = absVar.b().readShort();
                    byte b116 = absVar.b().readByte();
                    short s55 = absVar.b().readShort();
                    int i84 = absVar.b().readInt();
                    byte b117 = 0;
                    try {
                        b117 = absVar.b().readByte();
                    } catch (Exception e32) {
                    }
                    acv.s.a(s54, b116, s55, i84, b117);
                    break;
                case 23:
                    byte b118 = absVar.b().readByte();
                    if (b118 == 0) {
                        int i85 = absVar.b().readByte();
                        byte[] bArr22 = new byte[i85];
                        for (int i86 = 0; i86 < i85; i86++) {
                            bArr22[i86] = absVar.b().readByte();
                        }
                        acv.s.a(bArr22);
                    }
                    if (b118 == 1) {
                        byte b119 = absVar.b().readByte();
                        nu.e().B = b119;
                        Vector vector11 = new Vector();
                        short s56 = absVar.b().readShort();
                        for (short s57 = 0; s57 < s56; s57++) {
                            ql qlVar8 = new ql();
                            qlVar8.F = true;
                            qlVar8.A = true;
                            short s58 = absVar.b().readShort();
                            if (b119 == -1) {
                                qlVar8.m = (byte) a(s58);
                            } else {
                                qlVar8.m = b119;
                            }
                            qlVar8.r = s58;
                            qlVar8.D = (byte) (b119 == -1 ? a(s58) : b119);
                            yc ycVarB2 = yi.b((int) s58);
                            qlVar8.y = ycVarB2.f;
                            qlVar8.u = ycVarB2.g;
                            vector11.addElement(qlVar8);
                        }
                        try {
                            ql.M = (byte) 2;
                            ql.M = absVar.b().readByte();
                        } catch (Exception e33) {
                        }
                        acv.s.b(vector11);
                    }
                    Put = b118;
                    if (Put == 2) {
                        try {
                            Vector vector12 = new Vector();
                            byte b120 = absVar.b().readByte();
                            for (byte b121 = 0; b121 < b120; b121++) {
                                ql qlVar9 = new ql();
                                byte b122 = absVar.b().readByte();
                                qlVar9.i = absVar.b().readShort();
                                short s59 = absVar.b().readShort();
                                short s60 = s59;
                                if (s59 < 0) {
                                    s60 = (short) (s60 + 256);
                                }
                                qlVar9.m = b122;
                                qlVar9.r = s60;
                                qlVar9.s = absVar.b().readByte();
                                qlVar9.y = absVar.b().readByte();
                                qlVar9.v = absVar.b().readShort();
                                qlVar9.u = absVar.b().readShort();
                                qlVar9.D = b122;
                                vector12.addElement(qlVar9);
                            }
                            Put = acv.s;
                            Put.a(vector12);
                        } catch (Exception e34) {
                            Put.printStackTrace();
                        }
                    }
                    if (b118 == 3) {
                        acv.s.p();
                    }
                    if (b118 == 4) {
                        byte b123 = absVar.b().readByte();
                        byte[] bArr23 = new byte[b123 + 2];
                        for (int i87 = 0; i87 < b123; i87++) {
                            bArr23[i87] = absVar.b().readByte();
                        }
                        bArr23[b123] = absVar.b().readByte();
                        bArr23[b123 + 1] = absVar.b().readByte();
                        acv.s.b(bArr23);
                        break;
                    }
                    break;
                case 24:
                    acv.g();
                    break;
                case 25:
                    int unsignedByte8 = absVar.b().readUnsignedByte();
                    yc.p.clear();
                    for (int i88 = 0; i88 < unsignedByte8; i88++) {
                        yc.p.put(new StringBuffer(String.valueOf(i88)).toString(), new it((short) absVar.b().readUnsignedByte(), absVar.b().readUTF(), absVar.b().readByte(), absVar.b().readByte()));
                    }
                    byte b124 = absVar.b().readByte();
                    byte b125 = 0;
                    while (b125 < b124) {
                        yi.V[b125 == true ? 1 : 0] = new aw(absVar.b().readShort(), absVar.b().readShort());
                        b125++;
                    }
                    for (int i89 = 0; i89 < 5; i89++) {
                        yi.R[i89] = absVar.b().readByte();
                    }
                    short s61 = absVar.b().readShort();
                    yc[] ycVarArr = new yc[s61 + 1];
                    for (int i90 = 0; i90 < s61; i90++) {
                        Put = absVar.b().readShort();
                        try {
                            ycVarArr[Put] = new yc();
                            ycVarArr[Put].m = (short) Put;
                            ycVarArr[Put].a = absVar.b().readUTF();
                            ycVarArr[Put].c = absVar.b().readByte();
                            ycVarArr[Put].d = absVar.b().readByte();
                            absVar.b().readByte();
                            ycVarArr[Put].e = absVar.b().readByte();
                            ycVarArr[Put].f = absVar.b().readByte();
                            ycVarArr[Put].g = absVar.b().readShort();
                            Put = 0;
                            Put = 0;
                            for (int i91 = 0; i91 < 10; i91++) {
                                ycVarArr[Put].k[i91] = absVar.b().readShort();
                            }
                            ycVarArr[Put].j = absVar.b().readInt();
                            ycVarArr[Put].l = absVar.b().readByte();
                            ycVarArr[Put].o = absVar.b().readByte();
                            ycVarArr[Put].h = absVar.b().readShort();
                            ycVarArr[Put].i = absVar.b().readShort();
                        } catch (Exception e35) {
                            Put.printStackTrace();
                        }
                    }
                    yi.d.addElement(ycVarArr);
                    short s62 = absVar.b().readShort();
                    yi.e.removeAllElements();
                    for (short s63 = 0; s63 < s62; s63++) {
                        xv xvVar = new xv();
                        xvVar.o = absVar.b().readShort();
                        xvVar.l = absVar.b().readByte();
                        xvVar.r = absVar.b().readInt();
                        xvVar.j = absVar.b().readUTF();
                        String strSubstring = xvVar.j.substring(xvVar.j.length() - 1);
                        xvVar.k = absVar.b().readUTF();
                        xvVar.h = absVar.b().readByte();
                        try {
                            int i92 = Integer.parseInt(strSubstring);
                            if (i92 >= 4 && xvVar.h != 4) {
                                xvVar.s = (byte) (i92 - 4);
                            }
                        } catch (Exception e36) {
                        }
                        xvVar.q = absVar.b().readBoolean();
                        xvVar.i = absVar.b().readByte();
                        xvVar.p = absVar.b().readByte();
                        yi.e.addElement(xvVar);
                    }
                    int unsignedByte9 = absVar.b().readUnsignedByte();
                    yi.f.removeAllElements();
                    for (int i93 = 0; i93 < unsignedByte9; i93++) {
                        xv xvVar2 = new xv();
                        xvVar2.o = (short) absVar.b().readUnsignedByte();
                        xvVar2.l = (short) absVar.b().readUnsignedByte();
                        xvVar2.r = absVar.b().readInt();
                        xvVar2.j = absVar.b().readUTF();
                        xvVar2.k = absVar.b().readUTF();
                        xvVar2.p = absVar.b().readByte();
                        xvVar2.g = absVar.b().readByte();
                        xvVar2.q = absVar.b().readBoolean();
                        xvVar2.m = absVar.b().readShort();
                        yi.f.addElement(xvVar2);
                    }
                    break;
                case 26:
                    yi.T = new ace[absVar.b().readUnsignedByte()];
                    byte[] bArr24 = new byte[absVar.b().readShort()];
                    absVar.b().read(bArr24);
                    Put = bArr24;
                    yi.a((byte[]) Put);
                    try {
                        int unsignedByte10 = (short) absVar.b().readUnsignedByte();
                        Object r03 = new byte[unsignedByte10];
                        for (int i94 = 0; i94 < unsignedByte10; i94++) {
                            r03[i94] = new byte[absVar.b().readShort()];
                            absVar.b().read(r03[i94]);
                        }
                        Put = r03;
                        acc.a((byte[][]) Put);
                        Put = Put;
                    } catch (Exception e37) {
                        Put.printStackTrace();
                        Put = Put;
                    }
                    try {
                        unsignedByte2 = (short) absVar.b().readUnsignedByte();
                        i2 = 0;
                    } catch (Exception e38) {
                    }
                    while (true) {
                        Put = i2;
                        if (Put >= unsignedByte2) {
                            try {
                                unsignedByte = absVar.b().readUnsignedByte();
                                i = 0;
                            } catch (Exception e39) {
                            }
                            while (true) {
                                Put = i;
                                if (Put >= unsignedByte) {
                                    try {
                                        int i95 = absVar.b().readByte();
                                        hw.cq = new byte[i95];
                                        hw.cr = new byte[i95];
                                        for (int i96 = 0; i96 < i95; i96++) {
                                            hw.cq[i96] = new byte[4];
                                            hw.cr[i96] = new byte[4];
                                            Put = 0;
                                            for (int i97 = 0; i97 < 4; i97++) {
                                                hw.cq[i96][i97] = absVar.b().readByte();
                                            }
                                            for (int i98 = 0; i98 < 4; i98++) {
                                                hw.cr[i96][i98] = absVar.b().readByte();
                                            }
                                        }
                                    } catch (Exception e40) {
                                        hw.cq = new byte[]{new byte[]{0, 0, 7, -7}};
                                        hw.cr = new byte[]{new byte[]{-20, -15, -15, -15}};
                                    }
                                    int i99 = 0;
                                    while (true) {
                                        Put = i99;
                                        if (Put < 2) {
                                            try {
                                                int i100 = absVar.b().readByte();
                                                hw.cs[i99] = new byte[i100];
                                                Put = 0;
                                                for (int i101 = 0; i101 < i100; i101++) {
                                                    hw.cs[i99][i101] = absVar.b().readByte();
                                                }
                                                i99++;
                                            } catch (Exception e41) {
                                                hw.cs = new byte[]{new byte[1], new byte[1]};
                                            }
                                        }
                                        int i102 = 0;
                                        while (true) {
                                            Put = i102;
                                            if (Put < 2) {
                                                try {
                                                    int i103 = absVar.b().readByte();
                                                    hw.ct[i102] = new byte[i103];
                                                    Put = 0;
                                                    for (int i104 = 0; i104 < i103; i104++) {
                                                        hw.ct[i102][i104] = absVar.b().readByte();
                                                    }
                                                    i102++;
                                                } catch (Exception e42) {
                                                    hw.ct = new byte[]{new byte[1], new byte[1]};
                                                }
                                            }
                                            int i105 = 0;
                                            while (true) {
                                                Put = i105;
                                                if (Put >= 2) {
                                                    break;
                                                } else {
                                                    try {
                                                        int i106 = absVar.b().readByte();
                                                        hw.cu[i105] = new byte[i106];
                                                        Put = 0;
                                                        for (int i107 = 0; i107 < i106; i107++) {
                                                            hw.cu[i105][i107] = absVar.b().readByte();
                                                        }
                                                        i105++;
                                                    } catch (Exception e43) {
                                                        hw.cu = new byte[]{new byte[1], new byte[1]};
                                                        return;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    short s64 = absVar.b().readShort();
                                    byte[] bArr25 = new byte[absVar.b().readShort()];
                                    absVar.b().read(bArr25);
                                    Put = gw.f.put(new StringBuffer(String.valueOf((int) s64)).toString(), new hm(s64, bArr25));
                                    i++;
                                }
                            }
                        } else {
                            short s65 = absVar.b().readShort();
                            byte[] bArr26 = new byte[absVar.b().readShort()];
                            absVar.b().read(bArr26);
                            Put = az.Y.put(new StringBuffer().append((int) s65).toString(), new bk(bArr26, s65));
                            i2++;
                        }
                    }
                case 27:
                    acv.s.a(absVar.b().readShort(), absVar.b().readUTF());
                    break;
                case 28:
                    acv.s.g(absVar.b().readShort());
                    break;
                case 30:
                    acv.s.a(absVar.b().readShort(), absVar.b().readShort(), absVar.b().readInt());
                    break;
                case 32:
                    short s66 = absVar.b().readShort();
                    int i108 = absVar.b().readByte();
                    zs[] zsVarArr = new zs[i108];
                    for (int i109 = 0; i109 < i108; i109++) {
                        zsVarArr[i109] = new zs();
                        zsVarArr[i109].b = absVar.b().readUTF();
                        zsVarArr[i109].a = absVar.b().readInt();
                    }
                    if (s66 == acv.s.t.cH) {
                        acv.s.t.N = absVar.b().readByte();
                        acv.s.t.aS = absVar.b().readShort();
                    }
                    acv.s.a(s66, zsVarArr);
                    break;
                case 33:
                    acv.s.a(absVar.b().readShort(), absVar.b().readByte(), absVar.b().readInt(), absVar.b().readInt());
                    break;
                case 34:
                    acv.g();
                    break;
                case 35:
                    qz.f = new short[1][15][11];
                    for (int i110 = 0; i110 < 15; i110++) {
                        for (int i111 = 0; i111 < 11; i111++) {
                            qz.f[0][i110][i111] = absVar.b().readShort();
                        }
                    }
                    qz.h = new int[1][15][11];
                    for (int i112 = 0; i112 < 15; i112++) {
                        for (int i113 = 0; i113 < 11; i113++) {
                            qz.h[0][i112][i113] = absVar.b().readShort() * 100;
                        }
                    }
                    qz.j = new short[1][15];
                    for (int i114 = 0; i114 < 15; i114++) {
                        qz.j[0][i114] = absVar.b().readShort();
                    }
                    qz.i = new short[1][15][11];
                    for (int i115 = 0; i115 < 15; i115++) {
                        for (int i116 = 0; i116 < 11; i116++) {
                            qz.i[0][i115][i116] = (short) absVar.b().readUnsignedByte();
                        }
                    }
                    qz.g = new short[15][11];
                    for (int i117 = 0; i117 < 15; i117++) {
                        for (int i118 = 0; i118 < 11; i118++) {
                            qz.g[i117][i118] = absVar.b().readShort();
                        }
                    }
                    qz.b = new byte[15][11];
                    for (int i119 = 0; i119 < 15; i119++) {
                        for (int i120 = 0; i120 < 11; i120++) {
                            qz.b[i119][i120] = absVar.b().readByte();
                        }
                    }
                    qz.e = new byte[5];
                    for (int i121 = 0; i121 < 5; i121++) {
                        qz.e[i121] = new byte[absVar.b().readByte()];
                        for (int i122 = 0; i122 < qz.e[i121].length; i122++) {
                            qz.e[i121][i122] = absVar.b().readByte();
                        }
                    }
                    break;
                case 36:
                    acv.g();
                    break;
                case 37:
                    String utf19 = absVar.b().readUTF();
                    String utf20 = absVar.b().readUTF();
                    if (utf20.equals("")) {
                        acv.a(utf19);
                        break;
                    } else {
                        acv.s.aM = true;
                        fb fbVar = new fb(this, utf20);
                        acv.x.a = false;
                        acv.x.a(utf19, new s("OK", fbVar), new s("", fbVar), new s("Đóng", new fd(this)));
                        acv.w = acv.x;
                        break;
                    }
                case 38:
                    abj.F.addElement(absVar.b().readUTF());
                    break;
                case 39:
                    String utf21 = absVar.b().readUTF();
                    new StringBuffer("UNAME ").append(utf21).toString();
                    boolean z3 = absVar.b().readBoolean();
                    System.out.println(new StringBuffer("UNAME1 ").append(z3).toString());
                    String utf22 = absVar.b().readUTF();
                    String utf23 = absVar.b().readUTF();
                    System.out.println(new StringBuffer(String.valueOf(utf23)).append(" NOI DUNG").toString());
                    if (z3) {
                        GameMidlet.a(new StringBuffer(String.valueOf(utf22)).append(utf21).toString(), new StringBuffer("sms://").append(utf23).toString(), new et(this, utf21), new ex(this));
                        break;
                    } else {
                        acv.a("Xin chọn nick khác");
                        break;
                    }
                case 48:
                    acv.s.i(absVar.b().readShort());
                    break;
                case 49:
                    acv.s.c(absVar);
                    break;
                case 50:
                    acv.s.d(absVar);
                    break;
                case 51:
                    acv.s.e(absVar);
                    break;
                case 52:
                    abj.q();
                    break;
                case 58:
                    int i123 = absVar.b().readByte();
                    int[] iArr2 = new int[i123];
                    for (int i124 = 0; i124 < i123; i124++) {
                        iArr2[i124] = absVar.b().readShort();
                    }
                    break;
                case 59:
                    acv.s.d(absVar.b().readUTF());
                    break;
                case 60:
                    acv.s.f(absVar);
                    break;
                case 61:
                    short s67 = absVar.b().readShort();
                    short s68 = absVar.b().readShort();
                    du duVar = new du();
                    duVar.a = absVar.b().readByte();
                    duVar.b = absVar.b().readByte();
                    duVar.c = absVar.b().readShort();
                    duVar.d = absVar.b().readShort();
                    duVar.e = absVar.b().readShort();
                    acv.s.a(s67, s68, duVar);
                    break;
                case 62:
                    abj.y(absVar);
                    break;
                case 64:
                    du[] duVarArr = new du[absVar.b().readByte()];
                    for (int i125 = 0; i125 < duVarArr.length; i125++) {
                        duVarArr[i125] = new du();
                        duVarArr[i125].a = absVar.b().readByte();
                        duVarArr[i125].b = absVar.b().readByte();
                        duVarArr[i125].c = absVar.b().readShort();
                        duVarArr[i125].d = absVar.b().readShort();
                        duVarArr[i125].e = absVar.b().readShort();
                    }
                    break;
                case 65:
                    acv.s.a(absVar.b().readShort(), (int) absVar.b().readByte(), (int) absVar.b().readByte());
                    break;
                case 66:
                    byte b126 = absVar.b().readByte();
                    if (b126 == 0) {
                        acv.s.j(absVar.b().readShort());
                        break;
                    } else if (b126 == -2) {
                        acv.a("Người bạn mời đang trao đổi với người khác");
                        break;
                    } else if (b126 == 1) {
                        acv.s.k(absVar.b().readShort());
                        break;
                    } else if (b126 == -1) {
                        acv.s.l(absVar.b().readShort());
                        break;
                    } else if (b126 == 2) {
                        acv.s.a(absVar.b().readShort(), absVar, absVar.b().readByte());
                        break;
                    } else if (b126 == 3) {
                        acv.s.t();
                        break;
                    } else if (b126 == 4) {
                        acv.s.s();
                        break;
                    } else if (b126 == 5) {
                        acv.s.r();
                        break;
                    }
                    break;
                case 67:
                    acv.s.a((int) absVar.b().readShort(), (int) absVar.b().readByte(), absVar.b().readShort());
                    break;
                case 68:
                    acv.s.e(absVar.b().readShort());
                    acv.g();
                    break;
                case 69:
                    acv.s.f(absVar.b().readShort());
                    acv.g();
                    break;
                case 71:
                    absVar.b().readByte();
                    short s69 = absVar.b().readShort();
                    byte b127 = 0;
                    try {
                        b127 = absVar.b().readByte();
                    } catch (Exception e44) {
                    }
                    acv.s.b(s69, b127);
                    break;
                case 72:
                    acv.a("Đã sửa xong.");
                    break;
                case 73:
                    abj.h(absVar);
                    break;
                case 76:
                    abj.g(absVar);
                    break;
                case 77:
                    abj.e(absVar.b().readUTF());
                    break;
                case 78:
                    acv.s.h(absVar.b().readShort());
                    break;
                case 80:
                    yi.g = new aaq[absVar.b().readByte()];
                    for (int i126 = 0; i126 < yi.g.length; i126++) {
                        yi.g[i126] = new aaq();
                        int i127 = absVar.b().readByte();
                        yi.g[i126].a = new int[i127];
                        for (int i128 = 0; i128 < yi.g[i126].a.length; i128++) {
                            yi.g[i126].a[i128] = absVar.b().readByte();
                        }
                        yi.g[i126].b = new int[i127];
                        for (int i129 = 0; i129 < yi.g[i126].b.length; i129++) {
                            yi.g[i126].b[i129] = absVar.b().readShort();
                        }
                        yi.g[i126].c = new int[i127];
                        for (int i130 = 0; i130 < yi.g[i126].c.length; i130++) {
                            yi.g[i126].c[i130] = absVar.b().readShort();
                        }
                        yi.g[i126].d = new int[i127];
                        for (int i131 = 0; i131 < yi.g[i126].d.length; i131++) {
                            yi.g[i126].d[i131] = absVar.b().readShort();
                        }
                    }
                    break;
                case 81:
                    acv.a("Đã mua được vé");
                    break;
                case 82:
                    acv.w = null;
                    if (acv.s.t.bQ <= 0) {
                        acv.s.t.bQ = absVar.b().readByte();
                        acv.s.t.cg = acv.s.t.bQ;
                        acv.s.t.bN = System.currentTimeMillis();
                        break;
                    }
                    break;
                case 83:
                    acv.s.b(absVar);
                    break;
                case 85:
                    acv.a("Đã mua, món đồ đang ở trong hành trang.");
                    break;
                case 86:
                    byte b128 = absVar.b().readByte();
                    if (b128 == 1) {
                        acv.s.t.bO = System.currentTimeMillis();
                        absVar.b().readByte();
                        hw.bP = 1440;
                        hw.bR = absVar.b().readUTF();
                        break;
                    } else if (b128 == 0) {
                        acv.s.t.bO = 0L;
                        hw.bP = 0;
                        hw.bR = "";
                        break;
                    } else if (b128 == 2) {
                        absVar.b().readByte();
                        acv.s.t.bO = System.currentTimeMillis();
                        hw.bP = absVar.b().readInt();
                        hw.bR = absVar.b().readUTF();
                        break;
                    }
                    break;
                case 87:
                    acv.s.p(absVar);
                    break;
                case 89:
                    acv.s.j(absVar);
                    break;
                case 90:
                    acv.s.i(absVar);
                    break;
                case 92:
                    acv.s.l(absVar);
                    break;
                case 94:
                    acv.s.k(absVar);
                    break;
                case 95:
                    acv.s.c(absVar.b().readShort(), absVar.b().readShort(), absVar.b().readByte());
                    break;
                case 100:
                    abj.z(absVar);
                    break;
                case 101:
                    acv.s.m(absVar);
                    break;
                case 102:
                    abj.a(absVar, 0, "BẠN BÈ");
                    break;
                case 103:
                    acv.s.n(absVar);
                    break;
                case 104:
                    try {
                        abj.d((int) absVar.b().readByte());
                        absVar.b().readByte();
                        Put = 0;
                        break;
                    } catch (Exception e45) {
                        new StringBuffer("LOI CHO NAY NE ").append(e45.toString()).toString();
                        return;
                    }
                case 105:
                    int i132 = absVar.b().readByte();
                    int i133 = absVar.b().readByte();
                    yi.ab = new short[i133][];
                    yi.aa = new String[i133][];
                    for (int i134 = 0; i134 < i133; i134++) {
                        int i135 = absVar.b().readByte();
                        yi.ab[i134] = new short[i135];
                        yi.aa[i134] = new String[i135];
                        for (int i136 = 0; i136 < i135; i136++) {
                            yi.ab[i134][i136] = new short[i132 * 3];
                            yi.aa[i134][i136] = new String[i132];
                            for (int i137 = 0; i137 < i132 * 3; i137++) {
                                yi.ab[i134][i136][i137] = absVar.b().readShort();
                                if (i137 % 3 == 0) {
                                    yi.aa[i134][i136][i137 / 3] = absVar.b().readUTF();
                                }
                            }
                        }
                    }
                    int i138 = absVar.b().readByte();
                    abj.aO = new short[i138];
                    abj.aN = new short[i138];
                    for (int i139 = 0; i139 < i138; i139++) {
                        abj.aO[i139] = new short[i132];
                        for (int i140 = 0; i140 < i132; i140++) {
                            abj.aO[i139][i140] = absVar.b().readShort();
                        }
                        abj.aN[i139] = absVar.b().readShort();
                    }
                    int i141 = absVar.b().readByte();
                    yi.Y = new short[i141][i132 * 3];
                    yi.Z = new String[i141][i132];
                    for (int i142 = 0; i142 < i141; i142++) {
                        for (int i143 = 0; i143 < i132 * 3; i143++) {
                            yi.Y[i142][i143] = absVar.b().readShort();
                            if (i143 % 3 == 0) {
                                yi.Z[i142][i143 / 3] = absVar.b().readUTF();
                            }
                        }
                    }
                    break;
                case 106:
                    acv.s.a(absVar);
                    break;
            }
        } catch (Exception e46) {
            Put.printStackTrace();
            new StringBuffer(String.valueOf((int) absVar.a)).append(" tai cmd nay").toString();
            new StringBuffer(String.valueOf((int) absVar.a)).append(" tai cmd nay").toString();
        }
    }

    private static int a(Vector vector, byte b, int i) {
        for (int i2 = 0; i2 < vector.size(); i2++) {
            vh vhVar = (vh) vector.elementAt(i2);
            if (vhVar.cG == 10) {
                vo voVar = (vo) vhVar;
                switch (b) {
                    case 0:
                        if (i > voVar.cL) {
                            i = voVar.cL;
                            break;
                        } else {
                            break;
                        }
                    case 1:
                        if (i > voVar.cM) {
                            i = voVar.cM;
                            break;
                        } else {
                            break;
                        }
                    case 2:
                        if (i < voVar.cL) {
                            i = voVar.cL;
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        if (i < voVar.cM) {
                            i = voVar.cM;
                            break;
                        } else {
                            break;
                        }
                }
            }
        }
        return i;
    }

    private static int a(int i) {
        if (i >= 79 && i <= 113) {
            return (i - 79) / 7;
        }
        if (i >= 174 && i <= 213) {
            return (i - 174) / 8;
        }
        if (i < 214 || i > 263) {
            return 0;
        }
        return (i - 214) / 10;
    }
}
