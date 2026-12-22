package com.crystalcpvp.core.util;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

/**
 * Tien ich doc inventory o muc co ban (tim slot hotbar co san item).
 * KHONG bao gom "silent swap" qua packet gia hay thao tac ngoai luong
 * hotbar binh thuong - dong bo UI/server la trach nhiem cua module goi ham nay.
 *
 * TODO 1.21.x: xac nhan lai ten truy cap inventory cua ClientPlayerEntity
 * (co the la method getInventory() hoac field inventory tuy Yarn build hien tai).
 */
public final class InventoryHelper {

    private InventoryHelper() {}

    public static int findHotbarSlot(Item item) {
        MinecraftClient client = MinecraftClient.getInstance();
        ClientPlayerEntity player = client.player;
        if (player == null) return -1;

        for (int slot = 0; slot < 9; slot++) {
            ItemStack stack = player.getInventory().getStack(slot);
            if (!stack.isEmpty() && stack.getItem() == item) {
                return slot;
            }
        }
        return -1;
    }

    public static boolean hasItem(Item item) {
        return findHotbarSlot(item) != -1;
    }
}
