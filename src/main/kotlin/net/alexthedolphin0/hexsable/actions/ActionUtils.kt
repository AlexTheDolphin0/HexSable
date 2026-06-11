package net.alexthedolphin0.hexsable.actions

import at.petrak.hexcasting.api.casting.iota.Iota
import at.petrak.hexcasting.api.casting.mishaps.MishapInvalidIota
import at.petrak.hexcasting.api.casting.mishaps.MishapNotEnoughArgs
import dev.ryanhcode.sable.sublevel.ClientSubLevel
import dev.ryanhcode.sable.sublevel.SubLevel
import net.alexthedolphin0.hexsable.iota.QuaternionIota
import net.alexthedolphin0.hexsable.iota.SubLevelIota
import net.minecraft.network.chat.Component
import net.minecraft.server.level.ServerLevel
import org.joml.Quaterniondc

fun List<Iota>.getQuaternion(idx: Int, argc: Int = 0): Quaterniondc {
    val x = this.getOrElse(idx) { throw MishapNotEnoughArgs(idx + 1, this.size) }
    if (x is QuaternionIota) {
        return x.quaternion
    } else {
        throw MishapInvalidIota.ofType(x, if (argc == 0) idx else argc - (idx + 1), "quaternion")
    }
}

fun List<Iota>.getSubLevel(level: ServerLevel, idx: Int, argc: Int = 0): SubLevel? {
    val x = this.getOrElse(idx) { throw MishapNotEnoughArgs(idx + 1, this.size) }
    if (x is SubLevelIota) {
        return x.getSubLevel(level)
    } else {
        throw MishapInvalidIota.ofType(x, if (argc == 0) idx else argc - (idx + 1), "sublevel")
    }
}
