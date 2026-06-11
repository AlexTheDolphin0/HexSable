package net.alexthedolphin0.hexsable.iota

import at.petrak.hexcasting.common.lib.hex.HexIotaTypes
import net.alexthedolphin0.hexsable.HexSable
import net.minecraft.core.Registry
import net.minecraft.resources.ResourceLocation

object HexSableIotas {
    fun registerIotas() {
        Registry.register(
            HexIotaTypes.REGISTRY,
            ResourceLocation.fromNamespaceAndPath(HexSable.ID, "quaternion"),
            QuaternionIota.TYPE
        )
        Registry.register(
            HexIotaTypes.REGISTRY,
            ResourceLocation.fromNamespaceAndPath(HexSable.ID, "sublevel"),
            SubLevelIota.TYPE
        )
    }
}