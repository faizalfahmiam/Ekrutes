package m0.a.a.e;

import n0.z.c.i;

public final class e {
    public static final String a(String str) {
        if (str != null) {
            int hashCode = str.hashCode();
            if (hashCode != 1567) {
                if (hashCode != 1568) {
                    switch (hashCode) {
                        case 1537:
                            if (str.equals("01")) {
                                return "Jan";
                            }
                            break;
                        case 1538:
                            if (str.equals("02")) {
                                return "Feb";
                            }
                            break;
                        case 1539:
                            if (str.equals("03")) {
                                return "Mar";
                            }
                            break;
                        case 1540:
                            if (str.equals("04")) {
                                return "Apr";
                            }
                            break;
                        case 1541:
                            if (str.equals("05")) {
                                return "Mei";
                            }
                            break;
                        case 1542:
                            if (str.equals("06")) {
                                return "Jun";
                            }
                            break;
                        case 1543:
                            if (str.equals("07")) {
                                return "Jul";
                            }
                            break;
                        case 1544:
                            if (str.equals("08")) {
                                return "Aug";
                            }
                            break;
                        case 1545:
                            if (str.equals("09")) {
                                return "Sep";
                            }
                            break;
                    }
                } else if (str.equals("11")) {
                    return "Nov";
                }
            } else if (str.equals("10")) {
                return "Okt";
            }
            return "Des";
        }
        i.f("kodeBulan");
        throw null;
    }
}
