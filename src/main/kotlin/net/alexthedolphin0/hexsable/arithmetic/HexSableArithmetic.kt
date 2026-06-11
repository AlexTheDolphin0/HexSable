package net.alexthedolphin0.hexsable.arithmetic

import at.petrak.hexcasting.common.lib.hex.HexArithmetics
import net.alexthedolphin0.hexsable.HexSable
import net.alexthedolphin0.hexsable.arithmetic.quaternion.QuaternionArithmetic
import net.minecraft.core.Registry
import net.minecraft.resources.ResourceLocation

object HexSableArithmetic {
    fun registerArithmetic() {

        Registry.register(
            HexArithmetics.REGISTRY,
            ResourceLocation.fromNamespaceAndPath(HexSable.ID,"quaternion"),
            QuaternionArithmetic()
        )
    }
}