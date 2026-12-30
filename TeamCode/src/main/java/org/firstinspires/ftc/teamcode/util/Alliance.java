package org.firstinspires.ftc.teamcode.util;

public enum Alliance {
    RED, BLUE;

    private static Alliance alliance = Alliance.RED;

    public static void set(Alliance a) {
        alliance = a;
    }

    public static Alliance get() {
        return alliance;
    }

    public static boolean isRed() {
        return alliance == Alliance.RED;
    }

    public static boolean isBlue() {
        return alliance == Alliance.BLUE;
    }

    public static <T> T select(T redValue, T blueValue) {
        return alliance == RED ? redValue : blueValue;
    }
}
