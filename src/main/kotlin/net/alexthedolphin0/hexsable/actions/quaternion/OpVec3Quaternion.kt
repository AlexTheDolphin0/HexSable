package net.alexthedolphin0.hexsable.actions.quaternion

import at.petrak.hexcasting.api.casting.castables.ConstMediaAction
import at.petrak.hexcasting.api.casting.eval.CastingEnvironment
import at.petrak.hexcasting.api.casting.getVec3
import at.petrak.hexcasting.api.casting.iota.Iota
import dev.ryanhcode.sable.companion.math.JOMLConversion
import net.alexthedolphin0.hexsable.iota.QuaternionIota
import org.joml.AxisAngle4d
import org.joml.Quaterniond

class OpVec3Quaternion : ConstMediaAction {
    override val argc = 1
    override fun execute(
        args: List<Iota>,
        env: CastingEnvironment
    ): List<Iota> {
        val vec = args.getVec3(0, argc)
        val axisAngle = AxisAngle4d(vec.length(), JOMLConversion.toJOML(vec.normalize()))
        return listOf(
            QuaternionIota(Quaterniond(axisAngle)))
    }
}