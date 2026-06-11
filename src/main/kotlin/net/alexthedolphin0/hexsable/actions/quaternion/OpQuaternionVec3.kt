package net.alexthedolphin0.hexsable.actions.quaternion

import at.petrak.hexcasting.api.casting.castables.ConstMediaAction
import at.petrak.hexcasting.api.casting.eval.CastingEnvironment
import at.petrak.hexcasting.api.casting.iota.Iota
import at.petrak.hexcasting.api.casting.iota.Vec3Iota
import net.alexthedolphin0.hexsable.actions.getQuaternion
import net.minecraft.world.phys.Vec3
import org.joml.AxisAngle4d
import thedarkcolour.kotlinforforge.neoforge.forge.vectorutil.v3d.times

class OpQuaternionVec3 : ConstMediaAction {
    override val argc = 1
    override fun execute(
        args: List<Iota>,
        env: CastingEnvironment
    ): List<Iota> {
        val quaternion = args.getQuaternion(0, argc)
        val axisAngle = AxisAngle4d(quaternion)
        return listOf(
            Vec3Iota(Vec3(axisAngle.x, axisAngle.y, axisAngle.z) * axisAngle.angle))
    }
}