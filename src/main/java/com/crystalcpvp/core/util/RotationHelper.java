package com.crystalcpvp.core.util;

import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;

/**
 * Tinh goc yaw/pitch huong toi mot vi tri/entity. Day chi la ham toan hoc
 * thuan tuy (vd dung cho chi dan huong, waypoint...) - KHONG tu dong ghi de
 * goc nhin that cua client. Module muon ap dung ket qua nay vao camera/packet
 * phai tu trien khai rieng va chiu trach nhiem ve cach ap dung.
 */
public final class RotationHelper {

    private RotationHelper() {}

    public static float[] calculateYawPitch(Vec3d from, Vec3d to) {
        double dx = to.x - from.x;
        double dy = to.y - from.y;
        double dz = to.z - from.z;

        double distanceXZ = Math.sqrt(dx * dx + dz * dz);
        float yaw = (float) (Math.toDegrees(Math.atan2(dz, dx)) - 90.0);
        float pitch = (float) -Math.toDegrees(Math.atan2(dy, distanceXZ));

        return new float[] { normalizeAngle(yaw), pitch };
    }

    public static float[] calculateYawPitch(Vec3d from, Entity target) {
        return calculateYawPitch(from, target.getPos().add(0, target.getStandingEyeHeight() / 2.0, 0));
    }

    public static float normalizeAngle(float angle) {
        angle %= 360f;
        if (angle < -180f) angle += 360f;
        if (angle >= 180f) angle -= 360f;
        return angle;
    }
}
